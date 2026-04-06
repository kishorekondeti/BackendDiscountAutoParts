package ecommerce.product.services;

import ecommerce.product.models.CategoryModel;
import ecommerce.product.models.SubCategoryModel;
import ecommerce.product.repositories.CategoryRepository;
import ecommerce.product.repositories.SubCategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@Transactional
public class SubCategoryService {
    @Autowired private SubCategoryRepository subCategoryRepository;
    @Autowired private CategoryRepository categoryRepository;

    public String addSubCategory(long categoryId, SubCategoryModel subCategoryModel) {
        List<SubCategoryModel> subCategoryModelsList = subCategoryRepository.findBySubCategoryName(subCategoryModel.getSubCategoryName());
        if (subCategoryModelsList.size() > 0) return subCategoryModel.getSubCategoryName() + " Exists";
        CategoryModel categoryModel = categoryRepository.findById(categoryId).get();
        subCategoryModel.setCategoryModel(categoryModel);
        subCategoryRepository.save(subCategoryModel);
        return "Sub Category Added";
    }

    public List<SubCategoryModel> viewSubCategories(String categoryId) {
        if (categoryId.equalsIgnoreCase("")) return subCategoryRepository.findAll();
        CategoryModel categoryModel = categoryRepository.findById(Long.parseLong(categoryId)).get();
        return subCategoryRepository.findByCategoryModel(categoryModel);
    }

    public List<SubCategoryModel> getSubCategories() {
        return subCategoryRepository.findAll();
    }
}
