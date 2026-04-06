package ecommerce.user.controllers;

import ecommerce.user.models.CustomerModel;
import ecommerce.user.services.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.security.Principal;

@RestController
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @Value("${order.service.url}")
    private String orderServiceUrl;

    @PostMapping("CustomerRegistration")
    public String customerRegistration(@RequestBody CustomerModel customerModel, Principal principal) {
        return customerService.CustomerRegistration(customerModel, principal);
    }

    @GetMapping("getCustomerOrderCount")
    public Long countByCustomerModelEmailAndStatus(
            @RequestParam("email") String email,
            @RequestParam("status") String status) {
        // Delegate to order-service
        RestTemplate restTemplate = new RestTemplate();
        String url = orderServiceUrl + "/getCustomerOrderCount?email=" + email + "&status=" + status;
        return restTemplate.getForObject(url, Long.class);
    }
}
