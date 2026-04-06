package ecommerce.order.controllers;

import ecommerce.order.models.ViewOrdersModel;
import ecommerce.order.repositories.OrderRepository;
import ecommerce.order.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class OrderController {

    @Autowired private OrderService orderService;
    @Autowired private OrderRepository orderRepository;

    @GetMapping("AddToCart")
    public String addToCart(@RequestParam("quantity") String quantity,
                            @RequestParam("productId") long productId,
                            Principal principal) {
        return orderService.addToCart(principal.getName(), quantity, productId);
    }

    @GetMapping("ViewOrders")
    public List<ViewOrdersModel> viewOrders(Principal principal, @RequestParam("type") String type) {
        return orderService.viewOrders(principal.getName(), type);
    }

    @GetMapping("OrderNow")
    public String orderNow(@RequestParam("orderId") long orderId) {
        return orderService.orderNow(orderId);
    }

    @GetMapping("DispatchOrder")
    public String dispatchOrder(@RequestParam("orderId") long orderId) {
        return orderService.dispatchOrder(orderId);
    }

    @GetMapping("Delivered")
    public String delivered(@RequestParam("orderId") long orderId) {
        return orderService.delivered(orderId);
    }

    @GetMapping("getCustomerOrderCount")
    public Long countByCustomerModelEmailAndStatus(
            @RequestParam("email") String email,
            @RequestParam("status") String status) {
        return orderRepository.countByCustomerModelEmailAndStatus(email, status);
    }
}
