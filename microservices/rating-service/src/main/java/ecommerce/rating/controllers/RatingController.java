package ecommerce.rating.controllers;

import ecommerce.rating.models.RatingModel;
import ecommerce.rating.services.RatingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
public class RatingController {

    @Autowired private RatingService ratingService;

    @GetMapping("RatingForProduct")
    public String ratingForProduct(
            @RequestParam("productId") long productId,
            @RequestParam("review") String review,
            @RequestParam("rating") String rating,
            Principal principal,
            @RequestParam("orderItemId") long orderItemId) {
        return ratingService.ratingForProduct(rating, productId, review, principal.getName(), orderItemId);
    }

    @GetMapping("GetRatings")
    public List<RatingModel> getRatings(@RequestParam("productId") long productId) {
        return ratingService.getRatings(productId);
    }

    // Called internally by product-service to get average rating
    @GetMapping("GetAverageRating")
    public String getAverageRating(@RequestParam("productId") long productId) {
        return ratingService.getAverageRating(productId);
    }
}
