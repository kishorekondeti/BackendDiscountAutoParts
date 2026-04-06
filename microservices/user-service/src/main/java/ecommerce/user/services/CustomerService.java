package ecommerce.user.services;

import ecommerce.user.models.CustomerModel;
import ecommerce.user.models.UsersModel;
import ecommerce.user.repositories.CustomerRepository;
import ecommerce.user.repositories.LoginRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.Principal;
import java.util.List;

@Service
@Transactional
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private LoginRepository loginRepository;

    public String CustomerRegistration(CustomerModel customerModel, Principal principal) {
        List<CustomerModel> customerModelsList =
                customerRepository.findByEmailOrPhone(customerModel.getEmail(), customerModel.getPhone());
        if (!customerModelsList.isEmpty()) {
            return "Duplicate Customer Details";
        }
        UsersModel credentialsModel = new UsersModel();
        credentialsModel.setEmail(customerModel.getEmail());
        credentialsModel.setPassword(new BCryptPasswordEncoder().encode(customerModel.getPassword()));
        credentialsModel.setRole("ROLE_CUSTOMER");
        loginRepository.save(credentialsModel);

        UsersModel userModel = loginRepository.findByEmail(customerModel.getEmail());
        customerModel.setLoginCredentialsModel(userModel);
        customerRepository.save(customerModel);
        return "Customer Registered Successfully";
    }
}
