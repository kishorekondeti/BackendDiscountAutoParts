package ecommerce.payment.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "orders")
public class OrderModel {
    @GeneratedValue @Id private long orderId;
    private String status;
    private LocalDate orderedDate;
    private float totalPrice;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "customerId")
    private CustomerModel customerModel;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "merchantId")
    private MerchantModel merchantModel;
    public long getOrderId() { return orderId; }
    public void setOrderId(long orderId) { this.orderId = orderId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDate getOrderedDate() { return orderedDate; }
    public void setOrderedDate(LocalDate orderedDate) { this.orderedDate = orderedDate; }
    public float getTotalPrice() { return totalPrice; }
    public void setTotalPrice(float totalPrice) { this.totalPrice = totalPrice; }
    public CustomerModel getCustomerModel() { return customerModel; }
    public void setCustomerModel(CustomerModel customerModel) { this.customerModel = customerModel; }
    public MerchantModel getMerchantModel() { return merchantModel; }
    public void setMerchantModel(MerchantModel merchantModel) { this.merchantModel = merchantModel; }
}
