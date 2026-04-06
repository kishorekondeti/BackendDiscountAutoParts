package ecommerce.product.controllers;

import ecommerce.product.models.BrandModel;
import ecommerce.product.services.BrandService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BrandController {
    @Autowired private BrandService brandService;

    @PostMapping("AddBrand")
    public String addBrand(@RequestBody BrandModel brandModel) {
        return brandService.addBrand(brandModel);
    }

    @GetMapping("ViewBrands")
    public List<BrandModel> viewBrands() {
        return brandService.viewBrands();
    }
}
