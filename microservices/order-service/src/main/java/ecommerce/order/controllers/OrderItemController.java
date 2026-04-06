package ecommerce.order.controllers;

import ecommerce.order.services.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderItemController {
    @Autowired private OrderItemService orderItemService;

    @GetMapping("RemoveProduct")
    public String removeProduct(@RequestParam("orderId") long orderId,
                                @RequestParam("orderItemId") long orderItemId) {
        return orderItemService.removeProduct(orderItemId, orderId);
    }
}
