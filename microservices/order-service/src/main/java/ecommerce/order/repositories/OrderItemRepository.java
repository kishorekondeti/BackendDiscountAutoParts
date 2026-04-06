package ecommerce.order.repositories;

import ecommerce.order.models.OrderItemModel;
import ecommerce.order.models.OrderModel;
import ecommerce.order.models.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItemModel, Long> {
    OrderItemModel findByOrderModelAndProductModel(OrderModel orderModel, ProductModel productModel);
    List<OrderItemModel> findByOrderModel(OrderModel orderModel);
}
