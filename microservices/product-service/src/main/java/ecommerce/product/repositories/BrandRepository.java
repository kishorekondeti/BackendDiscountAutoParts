package ecommerce.product.repositories;

import ecommerce.product.models.BrandModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrandRepository extends JpaRepository<BrandModel, Long> {
    List<BrandModel> findByBrandName(String brandName);
}
