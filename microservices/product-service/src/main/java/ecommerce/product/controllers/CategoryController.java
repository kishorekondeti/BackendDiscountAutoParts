package ecommerce.product.controllers;

import ecommerce.product.models.CategoryModel;
import ecommerce.product.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {
    @Autowired private CategoryService categoryService;

    @PostMapping("AddCategory")
    public String addCategory(@RequestBody CategoryModel categoryModel) {
        return categoryService.addCategory(categoryModel);
    }

    @GetMapping("ViewCategories")
    public List<CategoryModel> viewCategories() {
        return categoryService.viewCategories();
    }
}
