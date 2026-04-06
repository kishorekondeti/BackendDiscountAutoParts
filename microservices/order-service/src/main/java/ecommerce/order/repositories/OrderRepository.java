package ecommerce.order.repositories;

import ecommerce.order.models.CustomerModel;
import ecommerce.order.models.MerchantModel;
import ecommerce.order.models.OrderModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderModel, Long> {
    List<OrderModel> findByMerchantModelAndCustomerModelAndStatus(MerchantModel merchantModel, CustomerModel customerModel, String string);
    List<OrderModel> findByCustomerModelAndStatus(CustomerModel customerModel, String string);
    List<OrderModel> findByMerchantModelAndStatus(MerchantModel merchantModel, String string);
    List<OrderModel> findByCustomerModelAndStatusIn(CustomerModel customerModel, List<String> statusList);
    long countByCustomerModelEmailAndStatus(String email, String status);
}
