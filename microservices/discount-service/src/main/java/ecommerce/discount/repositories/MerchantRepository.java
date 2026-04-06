package ecommerce.discount.repositories;

import ecommerce.discount.models.MerchantModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MerchantRepository extends JpaRepository<MerchantModel, Long> {
    List<MerchantModel> findByEmailOrPhone(String email, String phone);
    MerchantModel findByEmail(String email);
}
