package ecommerce.discount.services;

import ecommerce.discount.models.DiscountModel;
import ecommerce.discount.models.MerchantModel;
import ecommerce.discount.models.OrderModel;
import ecommerce.discount.repositories.DiscountRepository;
import ecommerce.discount.repositories.MerchantRepository;
import ecommerce.discount.repositories.OrderRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class DiscountService {

    @Autowired private DiscountRepository discountRepository;
    @Autowired private MerchantRepository merchantRepository;
    @Autowired private OrderRepository orderRepository;

    public String addDiscount(String name, DiscountModel discountModel) {
        MerchantModel merchantModel = merchantRepository.findByEmail(name);
        discountModel.setMerchantModel(merchantModel);
        discountRepository.save(discountModel);
        return "Discount Added";
    }

    public List<DiscountModel> viewDiscounts(String name) {
        MerchantModel merchantModel = merchantRepository.findByEmail(name);
        return discountRepository.findByMerchantModel(merchantModel);
    }

    public List<DiscountModel> discountValidation(String enteredCoupon, long orderId) {
        OrderModel orderModel = orderRepository.findById(orderId).get();
        MerchantModel merchantModel = orderModel.getMerchantModel();
        List<DiscountModel> discountModelsList = discountRepository
                .findByMerchantModelAndCouponCodeAndExpiryDateAfterOrExpiryDate(
                        merchantModel, enteredCoupon, new Date(), new Date());
        return discountModelsList;
    }
}
