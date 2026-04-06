package ecommerce.product.services;

import ecommerce.product.models.*;
import ecommerce.product.repositories.*;
import jakarta.transaction.Transactional;
import org.apache.commons.io.IOUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Iterator;
import java.util.List;

@Service
@Transactional
public class ProductService {

    @Autowired private ProductRepository productRepository;
    @Autowired private BrandRepository brandRepository;
    @Autowired private SubCategoryRepository subCategoryRepository;
    @Autowired private MerchantRepository merchantRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private LoginRepository loginRepository;

    @Value("${productPicture}")
    String productPicture;

    @Value("${rating.service.url}")
    String ratingServiceUrl;

    public String addProduct(ProductModel productModel, long brandId, long subCategoryId, String email) {
        MerchantModel merchantModel = merchantRepository.findByEmail(email);
        BrandModel brandModel = brandRepository.findById(brandId).get();
        SubCategoryModel subCategoryModel = subCategoryRepository.findById(subCategoryId).get();
        productModel.setSubCategoryModel(subCategoryModel);
        productModel.setBrandModel(brandModel);
        productModel.setMerchantModel(merchantModel);
        productRepository.save(productModel);
        return "Product Added Successfully";
    }

    public List<ProductModel> viewProducts(String name, String brandId, String searchKeyword,
                                           String categoryId, String subCategoryId) {
        UsersModel usersModel = loginRepository.findByEmail(name);
        List<ProductModel> productModelsList = new ArrayList<>();

        if (usersModel.getRole().equalsIgnoreCase("ROLE_MERCHANT")) {
            MerchantModel merchantModel = merchantRepository.findByEmail(name);
            if (brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                productModelsList = productRepository.findByMerchantModelAndProductNameLike(merchantModel, "%" + searchKeyword + "%");
            } else if (brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndSubCategoryModel(merchantModel, "%" + searchKeyword + "%", subCategoryModel);
            } else if (brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                CategoryModel categoryModel = categoryRepository.findById(Long.parseLong(categoryId)).get();
                List<SubCategoryModel> subCategoryModelList = subCategoryRepository.findByCategoryModel(categoryModel);
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndSubCategoryModelIn(merchantModel, "%" + searchKeyword + "%", subCategoryModelList);
            } else if (brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndSubCategoryModel(merchantModel, "%" + searchKeyword + "%", subCategoryModel);
            } else if (!brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndBrandModel(merchantModel, "%" + searchKeyword + "%", brandModel);
            } else if (!brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndBrandModelAndSubCategoryModel(merchantModel, "%" + searchKeyword + "%", brandModel, subCategoryModel);
            } else if (!brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                CategoryModel categoryModel = categoryRepository.findById(Long.parseLong(categoryId)).get();
                List<SubCategoryModel> subCategoryModelList = subCategoryRepository.findByCategoryModel(categoryModel);
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndBrandModelAndSubCategoryModelIn(merchantModel, "%" + searchKeyword + "%", brandModel, subCategoryModelList);
            } else if (!brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByMerchantModelAndProductNameLikeAndBrandModelAndSubCategoryModel(merchantModel, "%" + searchKeyword + "%", brandModel, subCategoryModel);
            }
        } else if (usersModel.getRole().equalsIgnoreCase("ROLE_CUSTOMER")) {
            if (brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                productModelsList = productRepository.findByProductNameLike("%" + searchKeyword + "%");
            } else if (brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByProductNameLikeAndSubCategoryModel("%" + searchKeyword + "%", subCategoryModel);
            } else if (brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                CategoryModel categoryModel = categoryRepository.findById(Long.parseLong(categoryId)).get();
                List<SubCategoryModel> subCategoryModelList = subCategoryRepository.findByCategoryModel(categoryModel);
                productModelsList = productRepository.findByProductNameLikeAndSubCategoryModelIn("%" + searchKeyword + "%", subCategoryModelList);
            } else if (brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByProductNameLikeAndSubCategoryModel("%" + searchKeyword + "%", subCategoryModel);
            } else if (!brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                productModelsList = productRepository.findByProductNameLikeAndBrandModel("%" + searchKeyword + "%", brandModel);
            } else if (!brandId.equalsIgnoreCase("") && categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByProductNameLikeAndBrandModelAndSubCategoryModel("%" + searchKeyword + "%", brandModel, subCategoryModel);
            } else if (!brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                CategoryModel categoryModel = categoryRepository.findById(Long.parseLong(categoryId)).get();
                List<SubCategoryModel> subCategoryModelList = subCategoryRepository.findByCategoryModel(categoryModel);
                productModelsList = productRepository.findByProductNameLikeAndBrandModelAndSubCategoryModelIn("%" + searchKeyword + "%", brandModel, subCategoryModelList);
            } else if (!brandId.equalsIgnoreCase("") && !categoryId.equalsIgnoreCase("") && !subCategoryId.equalsIgnoreCase("")) {
                BrandModel brandModel = brandRepository.findById(Long.parseLong(brandId)).get();
                SubCategoryModel subCategoryModel = subCategoryRepository.findById(Long.parseLong(subCategoryId)).get();
                productModelsList = productRepository.findByProductNameLikeAndBrandModelAndSubCategoryModel("%" + searchKeyword + "%", brandModel, subCategoryModel);
            }
        }

        RestTemplate restTemplate = new RestTemplate();
        Iterator<ProductModel> iterator = productModelsList.iterator();
        while (iterator.hasNext()) {
            ProductModel productModel = iterator.next();
            // Fetch average rating from rating-service
            try {
                String ratingUrl = ratingServiceUrl + "/GetAverageRating?productId=" + productModel.getProductId();
                String rating = restTemplate.getForObject(ratingUrl, String.class);
                productModel.setRating(rating == null ? 0 : Double.parseDouble(rating));
            } catch (Exception e) {
                productModel.setRating(0);
            }
            // Encode product picture to Base64
            try {
                File file = new File(productPicture + "/" + productModel.getPicture());
                InputStream in = new FileInputStream(file);
                productModel.setPicture2(Base64.getEncoder().encodeToString(IOUtils.toByteArray(in)));
            } catch (Exception e) {
                System.out.println(e);
            }
        }
        return productModelsList;
    }
}
