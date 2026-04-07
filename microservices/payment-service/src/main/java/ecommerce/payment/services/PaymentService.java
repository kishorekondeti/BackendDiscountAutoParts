package ecommerce.payment.services;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import ecommerce.payment.models.OrderModel;
import ecommerce.payment.models.PaymentModel;
import ecommerce.payment.repositories.OrderRepository;
import ecommerce.payment.repositories.PaymentRepository;
import jakarta.transaction.Transactional;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
@Transactional
public class PaymentService {

    @Autowired private PaymentRepository paymentRepository;
    @Autowired private OrderRepository orderRepository;

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    public Map<String, Object> createPayment(long orderId) {
        OrderModel orderModel = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));

        // Check if a pending payment already exists for this order
        Optional<PaymentModel> existingPayment = paymentRepository.findByOrderId(orderId);
        if (existingPayment.isPresent() && "SUCCESS".equals(existingPayment.get().getStatus())) {
            throw new RuntimeException("Payment already completed for order: " + orderId);
        }

        // Amount in paise (1 INR = 100 paise)
        double amountInPaise = orderModel.getTotalPrice() * 100;

        try {
            RazorpayClient razorpayClient = new RazorpayClient(keyId, keySecret);
            JSONObject orderRequest = new JSONObject();
            orderRequest.put("amount", (int) amountInPaise);
            orderRequest.put("currency", "INR");
            orderRequest.put("receipt", "order_" + orderId);

            Order razorpayOrder = razorpayClient.orders.create(orderRequest);

            PaymentModel paymentModel = new PaymentModel();
            paymentModel.setOrderId(orderId);
            paymentModel.setRazorpayOrderId(razorpayOrder.get("id"));
            paymentModel.setAmount(orderModel.getTotalPrice());
            paymentModel.setCurrency("INR");
            paymentModel.setStatus("CREATED");
            paymentModel.setCreatedAt(new Date());
            paymentRepository.save(paymentModel);

            Map<String, Object> response = new HashMap<>();
            response.put("razorpayOrderId", razorpayOrder.get("id").toString());
            response.put("amount", orderModel.getTotalPrice());
            response.put("currency", "INR");
            response.put("keyId", keyId);
            response.put("orderId", orderId);
            return response;

        } catch (Exception e) {
            throw new RuntimeException("Failed to create Razorpay order: " + e.getMessage(), e);
        }
    }

    public Map<String, String> verifyPayment(String razorpayOrderId, String razorpayPaymentId,
                                              String razorpaySignature) {
        PaymentModel paymentModel = paymentRepository.findByRazorpayOrderId(razorpayOrderId)
                .orElseThrow(() -> new RuntimeException("Payment not found for Razorpay order: " + razorpayOrderId));

        boolean isValid = verifySignature(razorpayOrderId, razorpayPaymentId, razorpaySignature);

        Map<String, String> response = new HashMap<>();
        if (isValid) {
            paymentModel.setRazorpayPaymentId(razorpayPaymentId);
            paymentModel.setRazorpaySignature(razorpaySignature);
            paymentModel.setStatus("SUCCESS");
            paymentRepository.saveAndFlush(paymentModel);

            // Confirm the order in order-service
            confirmOrder(paymentModel.getOrderId());

            response.put("status", "SUCCESS");
            response.put("message", "Payment verified and order placed successfully");
        } else {
            paymentModel.setRazorpayPaymentId(razorpayPaymentId);
            paymentModel.setRazorpaySignature(razorpaySignature);
            paymentModel.setStatus("FAILED");
            paymentRepository.saveAndFlush(paymentModel);

            response.put("status", "FAILED");
            response.put("message", "Payment signature verification failed");
        }
        return response;
    }

    public Map<String, Object> getPaymentStatus(long orderId) {
        Optional<PaymentModel> paymentModelOpt = paymentRepository.findByOrderId(orderId);
        Map<String, Object> response = new HashMap<>();
        if (paymentModelOpt.isPresent()) {
            PaymentModel p = paymentModelOpt.get();
            response.put("orderId", orderId);
            response.put("status", p.getStatus());
            response.put("razorpayOrderId", p.getRazorpayOrderId());
            response.put("razorpayPaymentId", p.getRazorpayPaymentId());
            response.put("amount", p.getAmount());
            response.put("currency", p.getCurrency());
        } else {
            response.put("orderId", orderId);
            response.put("status", "NOT_INITIATED");
        }
        return response;
    }

    private boolean verifySignature(String razorpayOrderId, String razorpayPaymentId, String signature) {
        try {
            String data = razorpayOrderId + "|" + razorpayPaymentId;
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(keySecret.getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            byte[] hmacData = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : hmacData) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            return hexString.toString().equals(signature);
        } catch (Exception e) {
            return false;
        }
    }

    private void confirmOrder(long orderId) {
        // Directly update order in shared DB — avoids cross-service HTTP call
        OrderModel orderModel = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found: " + orderId));
        orderModel.setStatus("ordered");
        orderRepository.saveAndFlush(orderModel);
    }
}
