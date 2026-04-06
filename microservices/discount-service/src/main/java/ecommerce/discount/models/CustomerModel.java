package ecommerce.discount.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class CustomerModel {
    @GeneratedValue @Id private long customerId;
    private String name;
    private String email;
    private String phone;
    @Transient private String password;
    private String address;
    @Transient private long credentialId;
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    @ManyToOne(fetch = FetchType.LAZY, cascade = {CascadeType.DETACH, CascadeType.PERSIST, CascadeType.REFRESH, CascadeType.MERGE})
    @JoinColumn(name = "credentialId")
    private UsersModel usersModel;
    public long getCustomerId() { return customerId; }
    public void setCustomerId(long customerId) { this.customerId = customerId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public UsersModel getLoginCredentialsModel() { return usersModel; }
    public void setLoginCredentialsModel(UsersModel usersModel) { this.usersModel = usersModel; }
}
