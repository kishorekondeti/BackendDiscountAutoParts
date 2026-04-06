package ecommerce.product.services;

import ecommerce.product.models.CategoryModel;
import ecommerce.product.repositories.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class CategoryService {
    @Autowired CategoryRepository categoryRepository;

    public String addCategory(CategoryModel categoryModel) {
        List<CategoryModel> categoryModelsList = categoryRepository.findByCategoryName(categoryModel.getCategoryName());
        if (categoryModelsList.size() > 0) return "Category Exists";
        categoryRepository.save(categoryModel);
        return "Category Added";
    }

    public List<CategoryModel> viewCategories() {
        return categoryRepository.findAll();
    }
}
