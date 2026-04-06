package ecommerce.product.models;

import jakarta.persistence.*;

@Entity
@Table(name = "brands")
public class BrandModel {
    @Id @GeneratedValue private long brandId;
    private String brandName;
    public long getBrandId() { return brandId; }
    public void setBrandId(long brandId) { this.brandId = brandId; }
    public String getBrandName() { return brandName; }
    public void setBrandName(String brandName) { this.brandName = brandName; }
}
