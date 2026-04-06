package ecommerce.rating.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "reviews")
public class RatingModel {
    @Id @GeneratedValue private long reviewId;
    private String rating;
    private String review;
    private Date date;
    @Transient private long customerId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "customerId")
    private CustomerModel customerModel;
    @Transient private long orderItemId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "orderItemId")
    private OrderItemModel orderItemModel;
    public long getReviewId() { return reviewId; }
    public void setReviewId(long reviewId) { this.reviewId = reviewId; }
    public String getRating() { return rating; }
    public void setRating(String rating) { this.rating = rating; }
    public String getReview() { return review; }
    public void setReview(String review) { this.review = review; }
    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }
    public long getOrderItemId() { return orderItemId; }
    public void setOrderItemId(long orderItemId) { this.orderItemId = orderItemId; }
    public OrderItemModel getOrderItemModel() { return orderItemModel; }
    public void setOrderItemModel(OrderItemModel orderItemModel) { this.orderItemModel = orderItemModel; }
    public long getCustomerId() { return customerId; }
    public void setCustomerId(long customerId) { this.customerId = customerId; }
    public CustomerModel getCustomerModel() { return customerModel; }
    public void setCustomerModel(CustomerModel customerModel) { this.customerModel = customerModel; }
}
