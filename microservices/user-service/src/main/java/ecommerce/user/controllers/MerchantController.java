package ecommerce.user.controllers;

import ecommerce.user.models.MerchantModel;
import ecommerce.user.services.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class MerchantController {

    @Autowired
    private MerchantService merchantService;

    @PostMapping("AddMerchant")
    public String addMerchant(@RequestBody MerchantModel merchantModel) {
        return merchantService.addMerchant(merchantModel);
    }

    @GetMapping("ViewMerchants")
    public List<MerchantModel> viewMerchants() {
        return merchantService.viewMerchants();
    }
}
