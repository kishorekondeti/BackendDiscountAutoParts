package ecommerce.rating.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class ProductModel {
    @Id @GeneratedValue private long productId;
    private String productName;
    private float price;
    private String picture;
    private String about;
    @Transient private long brandId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "brandId")
    private BrandModel brandModel;
    @Transient private long subCategoryId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "subCategoryId")
    private SubCategoryModel subCategoryModel;
    @Transient private long merchantId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "merchantId")
    private MerchantModel merchantModel;
    public long getProductId() { return productId; }
    public void setProductId(long productId) { this.productId = productId; }
    public String getProductName() { return productName; }
    public void setProductName(String productName) { this.productName = productName; }
    public float getPrice() { return price; }
    public void setPrice(float price) { this.price = price; }
    public String getPicture() { return picture; }
    public void setPicture(String picture) { this.picture = picture; }
    public String getAbout() { return about; }
    public void setAbout(String about) { this.about = about; }
    public long getProductId2() { return productId; }
    public MerchantModel getMerchantModel() { return merchantModel; }
    public void setMerchantModel(MerchantModel merchantModel) { this.merchantModel = merchantModel; }
}
