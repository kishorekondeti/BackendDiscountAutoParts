package ecommerce.discount.repositories;

import ecommerce.discount.models.CustomerModel;
import ecommerce.discount.models.MerchantModel;
import ecommerce.discount.models.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {
    List<OrderModel> findByMerchantModelAndStatus(MerchantModel merchantModel, String status);
    long countByCustomerModelEmailAndStatus(String email, String status);
}
