package ecommerce.order.repositories;

import ecommerce.order.models.CustomerModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerRepository extends JpaRepository<CustomerModel, Long> {
    List<CustomerModel> findByEmailOrPhone(String email, String phone);
    CustomerModel findByEmail(String email);
}
