package E_Commerce.Dto;

import org.springframework.data.jpa.repository.JpaRepository;

import E_Commerce.ProductReview;

public interface  ProductReviewRepository extends JpaRepository<ProductReview, Long> {
    
}
