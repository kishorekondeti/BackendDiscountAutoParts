package ecommerce.product.repositories;

import ecommerce.product.models.CategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<CategoryModel, Long> {
    List<CategoryModel> findByCategoryName(String categoryName);
}
