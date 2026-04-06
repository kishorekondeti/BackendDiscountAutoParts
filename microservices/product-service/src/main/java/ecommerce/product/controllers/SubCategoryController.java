package ecommerce.product.controllers;

import ecommerce.product.models.SubCategoryModel;
import ecommerce.product.services.SubCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class SubCategoryController {
    @Autowired private SubCategoryService subCategoryService;

    @PostMapping("AddSubCategory")
    public String addSubCategory(@RequestBody SubCategoryModel subCategoryModel, @RequestParam("categoryId") long categoryId) {
        return subCategoryService.addSubCategory(categoryId, subCategoryModel);
    }

    @GetMapping("ViewSubCategories")
    public List<SubCategoryModel> viewSubCategories(@RequestParam("categoryId") String categoryId) {
        return subCategoryService.viewSubCategories(categoryId);
    }

    @GetMapping("GetSubCategories")
    public List<SubCategoryModel> getSubCategories() {
        return subCategoryService.getSubCategories();
    }
}
