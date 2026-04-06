package ecommerce.product.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "subCategories")
public class SubCategoryModel {
    @Id @GeneratedValue private long subCategoryId;
    private String subCategoryName;
    @Transient private long categoryId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "categoryId")
    private CategoryModel categoryModel;
    public long getSubCategoryId() { return subCategoryId; }
    public void setSubCategoryId(long subCategoryId) { this.subCategoryId = subCategoryId; }
    public String getSubCategoryName() { return subCategoryName; }
    public void setSubCategoryName(String subCategoryName) { this.subCategoryName = subCategoryName; }
    public long getCategoryId() { return categoryId; }
    public void setCategoryId(long categoryId) { this.categoryId = categoryId; }
    public CategoryModel getCategoryModel() { return categoryModel; }
    public void setCategoryModel(CategoryModel categoryModel) { this.categoryModel = categoryModel; }
}
