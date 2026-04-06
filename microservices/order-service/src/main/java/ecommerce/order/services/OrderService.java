package ecommerce.order.services;

import ecommerce.order.models.*;
import ecommerce.order.repositories.*;
import jakarta.transaction.Transactional;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.time.LocalDate;
import java.util.*;

@Service
@Transactional
@Log4j2
public class OrderService {

    @Autowired private OrderRepository orderRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private CustomerRepository customerRepository;
    @Autowired private OrderItemRepository orderItemRepository;
    @Autowired private LoginRepository loginRepository;
    @Autowired private MerchantRepository merchantRepository;

    @Value("${productPicture}")
    String productPicture;

    public String addToCart(String name, String quantity, long productId) {
        ProductModel productModel = productRepository.findById(productId).get();
        MerchantModel merchantModel = productModel.getMerchantModel();
        CustomerModel customerModel = customerRepository.findByEmail(name);
        List<OrderModel> orderModelsList = orderRepository.findByMerchantModelAndCustomerModelAndStatus(merchantModel, customerModel, "cart");

        OrderModel orderModel = new OrderModel();
        if (orderModelsList.size() == 0) {
            orderModel.setStatus("cart");
            orderModel.setOrderedDate(LocalDate.now());
            orderModel.setCustomerModel(customerModel);
            orderModel.setMerchantModel(merchantModel);
            orderRepository.save(orderModel);
        } else {
            orderModel = orderModelsList.get(0);
        }
        OrderItemModel orderItemModel = orderItemRepository.findByOrderModelAndProductModel(orderModel, productModel);
        if (orderItemModel == null) {
            orderItemModel = new OrderItemModel();
            orderItemModel.setPrice(productModel.getPrice());
            orderItemModel.setOrderModel(orderModel);
            orderItemModel.setProductModel(productModel);
            orderItemModel.setQuantity(Integer.parseInt(quantity));
            orderItemRepository.save(orderItemModel);
            return "Added To Cart";
        } else {
            orderItemModel.setQuantity(orderItemModel.getQuantity() + Integer.parseInt(quantity));
            orderItemRepository.saveAndFlush(orderItemModel);
            return "Cart Updated";
        }
    }

    public List<ViewOrdersModel> viewOrders(String name, String type) {
        String customerStatus = "delivered";
        UsersModel usersModel = loginRepository.findByEmail(name);
        List<ViewOrdersModel> viewOrdersModelsList = new ArrayList<>();
        List<OrderModel> orderModelsList = new ArrayList<>();

        if (usersModel.getRole().equalsIgnoreCase("ROLE_CUSTOMER")) {
            CustomerModel customerModel = customerRepository.findByEmail(name);
            if (type.equalsIgnoreCase("cart")) {
                orderModelsList = orderRepository.findByCustomerModelAndStatus(customerModel, "cart");
            } else if (type.equalsIgnoreCase("ordered")) {
                List<String> statusList = new ArrayList<>();
                statusList.add("ordered");
                statusList.add("dispatched");
                orderModelsList = orderRepository.findByCustomerModelAndStatusIn(customerModel, statusList);
            } else if (type.equalsIgnoreCase("history")) {
                orderModelsList = orderRepository.findByCustomerModelAndStatus(customerModel, "delivered");
            }
        } else if (usersModel.getRole().equalsIgnoreCase("ROLE_MERCHANT")) {
            MerchantModel merchantModel = merchantRepository.findByEmail(name);
            if (type.equalsIgnoreCase("ordered")) {
                orderModelsList = orderRepository.findByMerchantModelAndStatus(merchantModel, "ordered");
            } else if (type.equalsIgnoreCase("dispatched")) {
                orderModelsList = orderRepository.findByMerchantModelAndStatus(merchantModel, "dispatched");
            } else if (type.equalsIgnoreCase("history")) {
                orderModelsList = orderRepository.findByMerchantModelAndStatus(merchantModel, "delivered");
            }
        }

        for (OrderModel orderModel : orderModelsList) {
            List<OrderItemModel> orderItemModelsList = orderItemRepository.findByOrderModel(orderModel);
            ViewOrdersModel viewOrdersModel = new ViewOrdersModel();
            viewOrdersModel.setOrderModel(orderModel);
            List<OrderItemModel> orderItemModelsList2 = new ArrayList<>();
            float totalPrice = 0;
            for (OrderItemModel orderItemModel : orderItemModelsList) {
                ProductModel productModel = orderItemModel.getProductModel();
                try {
                    File file = new File(productPicture + "/" + productModel.getPicture());
                    InputStream in = new FileInputStream(file);
                    productModel.setPicture2(Base64.getEncoder().encodeToString(IOUtils.toByteArray(in)));
                    float price = productModel.getPrice();
                    int quantity = orderItemModel.getQuantity();
                    if (orderRepository.countByCustomerModelEmailAndStatus(name, customerStatus) == 0) {
                        totalPrice = totalPrice + (quantity * price);
                        float firstTimeOrderDiscount = (float) (totalPrice * 0.05);
                        totalPrice = totalPrice - firstTimeOrderDiscount;
                    } else {
                        totalPrice = totalPrice + quantity * price;
                    }
                    orderModel.setTotalPrice(totalPrice);
                    orderItemModel.setProductModel(productModel);
                    orderItemModelsList2.add(orderItemModel);
                } catch (Exception e) {
                    System.out.println(e);
                }
            }
            viewOrdersModel.setOrderItemModels(orderItemModelsList2);
            viewOrdersModelsList.add(viewOrdersModel);
        }
        return viewOrdersModelsList;
    }

    public String orderNow(long orderId) {
        OrderModel orderModel = orderRepository.findById(orderId).get();
        List<OrderItemModel> orderItemModelsList = orderItemRepository.findByOrderModel(orderModel);
        for (OrderItemModel orderItemModel : orderItemModelsList) {
            orderItemModel.setStatus("Ordered");
            orderItemRepository.saveAndFlush(orderItemModel);
        }
        orderModel.setStatus("ordered");
        orderRepository.saveAndFlush(orderModel);
        return "Order Placed";
    }

    public String dispatchOrder(long orderId) {
        OrderModel orderModel = orderRepository.findById(orderId).get();
        orderModel.setStatus("dispatched");
        orderRepository.saveAndFlush(orderModel);
        return "Order Dispatched";
    }

    public String delivered(long orderId) {
        OrderModel orderModel = orderRepository.findById(orderId).get();
        orderModel.setStatus("delivered");
        orderRepository.saveAndFlush(orderModel);
        return "Order Received";
    }
}
