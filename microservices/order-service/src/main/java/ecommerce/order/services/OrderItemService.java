package ecommerce.order.services;

import ecommerce.order.models.OrderItemModel;
import ecommerce.order.models.OrderModel;
import ecommerce.order.repositories.OrderItemRepository;
import ecommerce.order.repositories.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class OrderItemService {
    @Autowired private OrderItemRepository orderItemRepository;
    @Autowired private OrderRepository orderRepository;

    public String removeProduct(long orderItemId, long orderId) {
        OrderItemModel orderItemModel = orderItemRepository.findById(orderItemId).get();
        OrderModel orderModel = orderItemModel.getOrderModel();
        orderItemRepository.delete(orderItemModel);
        List<OrderItemModel> orderItemModelsList = orderItemRepository.findByOrderModel(orderModel);
        if (orderItemModelsList.size() == 0) {
            orderRepository.delete(orderModel);
        }
        return "Product Removed";
    }
}
