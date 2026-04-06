package ecommerce.rating.services;

import ecommerce.rating.models.CustomerModel;
import ecommerce.rating.models.OrderItemModel;
import ecommerce.rating.models.RatingModel;
import ecommerce.rating.repositories.CustomerRepository;
import ecommerce.rating.repositories.OrderItemRepository;
import ecommerce.rating.repositories.ProductRepository;
import ecommerce.rating.repositories.RatingRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
@Transactional
public class RatingService {

    @Autowired private RatingRepository ratingRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private CustomerRepository customerRepository;
    @Autowired private OrderItemRepository orderItemRepository;

    public String ratingForProduct(String rating, long productId, String review, String name, long orderItemId) {
        CustomerModel customerModel = customerRepository.findByEmail(name);
        OrderItemModel orderItemModel = orderItemRepository.findById(orderItemId).get();
        orderItemModel.setStatus("Rating Given");
        RatingModel ratingModel = new RatingModel();
        ratingModel.setDate(new Date());
        ratingModel.setRating(rating);
        ratingModel.setReview(review);
        ratingModel.setCustomerModel(customerModel);
        ratingModel.setOrderItemModel(orderItemModel);
        ratingRepository.save(ratingModel);
        return "Your Response Submitted";
    }

    public List<RatingModel> getRatings(long productId) {
        return ratingRepository.getRatings(productId);
    }

    public String getAverageRating(long productId) {
        return ratingRepository.getRating(productId);
    }
}
