package ecommerce.product.repositories;

import ecommerce.product.models.CategoryModel;
import ecommerce.product.models.SubCategoryModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubCategoryRepository extends JpaRepository<SubCategoryModel, Long> {
    List<SubCategoryModel> findBySubCategoryName(String subCategoryName);
    List<SubCategoryModel> findByCategoryModel(CategoryModel categoryModel);
}
