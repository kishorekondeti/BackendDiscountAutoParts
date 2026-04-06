package ecommerce.discount.repositories;

import ecommerce.discount.models.DiscountModel;
import ecommerce.discount.models.MerchantModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Date;
import java.util.List;

public interface DiscountRepository extends JpaRepository<DiscountModel, Long> {
    List<DiscountModel> findByMerchantModel(MerchantModel merchantModel);
    List<DiscountModel> findByMerchantModelAndCouponCode(MerchantModel merchantModel, String enteredCoupon);
    List<DiscountModel> findByMerchantModelAndCouponCodeAndExpiryDateAfterOrExpiryDate(
            MerchantModel merchantModel, String enteredCoupon, Date date, Date date2);
}
