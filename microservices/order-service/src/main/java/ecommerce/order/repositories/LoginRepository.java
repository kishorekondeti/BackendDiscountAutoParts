package ecommerce.order.repositories;

import ecommerce.order.models.UsersModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginRepository extends JpaRepository<UsersModel, Long> {
    UsersModel findByEmail(String email);
}
