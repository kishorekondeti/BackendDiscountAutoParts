package ecommerce.payment.models;

import jakarta.persistence.*;

@Entity
@Table(name = "merchant")
public class MerchantModel {
    @GeneratedValue @Id private long merchantId;
    private String name;
    private String email;
    private String contact;
    private String address;
    public long getMerchantId() { return merchantId; }
    public void setMerchantId(long merchantId) { this.merchantId = merchantId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
