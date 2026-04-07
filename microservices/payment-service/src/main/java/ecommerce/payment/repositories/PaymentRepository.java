package ecommerce.payment.repositories;

import ecommerce.payment.models.PaymentModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentRepository extends JpaRepository<PaymentModel, Long> {
    Optional<PaymentModel> findByOrderId(long orderId);
    Optional<PaymentModel> findByRazorpayOrderId(String razorpayOrderId);
}
