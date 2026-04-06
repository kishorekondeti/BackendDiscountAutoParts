package ecommerce.discount.controllers;

import ecommerce.discount.models.DiscountModel;
import ecommerce.discount.services.DiscountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class DiscountController {

    @Autowired private DiscountService discountService;

    @PostMapping("addDiscount")
    public String addDiscount(Principal principal, @RequestBody DiscountModel discountModel) {
        return discountService.addDiscount(principal.getName(), discountModel);
    }

    @GetMapping("viewDiscounts")
    public List<DiscountModel> viewDiscounts(Principal principal) {
        return discountService.viewDiscounts(principal.getName());
    }

    @GetMapping("discountValidation")
    public List<DiscountModel> discountValidation(
            @RequestParam("orderId") long orderId,
            @RequestParam("enteredCoupon") String enteredCoupon) {
        return discountService.discountValidation(enteredCoupon, orderId);
    }
}
