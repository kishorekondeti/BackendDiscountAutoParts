package ecommerce.payment.controllers;

import ecommerce.payment.services.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class PaymentController {

    @Autowired private PaymentService paymentService;

    /**
     * Step 1: Customer calls this to initiate payment for a cart order.
     * Returns the Razorpay order ID, amount, currency, and key ID needed
     * by the frontend to open the Razorpay checkout widget.
     */
    @PostMapping("createPayment")
    public ResponseEntity<Map<String, Object>> createPayment(@RequestParam("orderId") long orderId) {
        return ResponseEntity.ok(paymentService.createPayment(orderId));
    }

    /**
     * Step 2: Frontend calls this after the customer completes payment in
     * the Razorpay checkout. Verifies the HMAC-SHA256 signature and, on
     * success, calls order-service to flip the order status to "ordered".
     */
    @PostMapping("verifyPayment")
    public ResponseEntity<Map<String, String>> verifyPayment(
            @RequestParam("razorpayOrderId") String razorpayOrderId,
            @RequestParam("razorpayPaymentId") String razorpayPaymentId,
            @RequestParam("razorpaySignature") String razorpaySignature) {
        return ResponseEntity.ok(paymentService.verifyPayment(razorpayOrderId, razorpayPaymentId, razorpaySignature));
    }

    /**
     * Optional: Check the current payment status for a given order.
     */
    @GetMapping("getPaymentStatus")
    public ResponseEntity<Map<String, Object>> getPaymentStatus(@RequestParam("orderId") long orderId) {
        return ResponseEntity.ok(paymentService.getPaymentStatus(orderId));
    }
}
