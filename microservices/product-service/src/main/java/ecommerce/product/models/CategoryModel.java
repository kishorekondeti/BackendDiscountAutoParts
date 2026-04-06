package ecommerce.product.models;

import jakarta.persistence.*;

@Entity
@Table(name = "categories")
public class CategoryModel {
    @GeneratedValue @Id private long categoryId;
    private String categoryName;
    public long getCategoryId() { return categoryId; }
    public void setCategoryId(long categoryId) { this.categoryId = categoryId; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
}
