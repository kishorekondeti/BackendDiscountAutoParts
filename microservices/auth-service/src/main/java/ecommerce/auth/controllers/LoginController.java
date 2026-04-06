package ecommerce.auth.controllers;

import ecommerce.auth.models.UsersModel;
import ecommerce.auth.services.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {

    @Autowired
    private UsersService loginService;

    @PostMapping("AdminLogin")
    public ResponseEntity<String> adminLogin(@RequestBody UsersModel loginCredentialsModel) {
        return loginService.loginAction(loginCredentialsModel);
    }

    @PostMapping("MerchantLogin")
    public ResponseEntity<String> merchantLogin(@RequestBody UsersModel loginCredentialsModel) {
        return loginService.loginAction(loginCredentialsModel);
    }

    @PostMapping("CustomerLogin")
    public ResponseEntity<String> customerLogin(@RequestBody UsersModel loginCredentialsModel) {
        return loginService.loginAction(loginCredentialsModel);
    }
}
