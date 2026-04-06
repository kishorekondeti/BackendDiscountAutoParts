package ecommerce.product.services;

import ecommerce.product.models.BrandModel;
import ecommerce.product.repositories.BrandRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class BrandService {
    @Autowired private BrandRepository brandRepository;

    public String addBrand(BrandModel brandModel) {
        List<BrandModel> brandModelsList = brandRepository.findByBrandName(brandModel.getBrandName());
        if (brandModelsList.size() > 0) return brandModel.getBrandName() + " Exists";
        brandRepository.save(brandModel);
        return "Added Successfully";
    }

    public List<BrandModel> viewBrands() {
        return brandRepository.findAll();
    }
}
