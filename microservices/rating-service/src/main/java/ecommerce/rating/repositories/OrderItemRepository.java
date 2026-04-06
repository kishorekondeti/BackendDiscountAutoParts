package ecommerce.rating.repositories;

import ecommerce.rating.models.OrderItemModel;
import ecommerce.rating.models.OrderModel;
import ecommerce.rating.models.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItemModel, Long> {
    OrderItemModel findByOrderModelAndProductModel(OrderModel orderModel, ProductModel productModel);
    List<OrderItemModel> findByOrderModel(OrderModel orderModel);
}
