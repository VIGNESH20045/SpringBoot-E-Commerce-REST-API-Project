package E_Commerce.Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import E_Commerce.Dto.ProductDto;
import E_Commerce.Dto.ProductImageDto;
import E_Commerce.Dto.ProductReviewDto;
import E_Commerce.Dto.ProductReviewRepository;
import E_Commerce.Product;
import E_Commerce.ProductReview;
import E_Commerce.Repository.ProductRepository;
import E_Commerce.Spec.ProductSpecification;


@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductReviewRepository productReviewRepository;

    public Map<String,Object> getAllProduct(int page,int size){
        PageRequest pageable =  PageRequest.of(page, size);
        Page<Product> products =  productRepository.findAll(pageable);
        List<ProductDto> productDtos = products.stream().map(this::convertToDto).collect(Collectors.toList());
        Map<String,Object> response = new HashMap();
        response.put("products",productDtos);
        response.put("totalproducts",products.getTotalElements());
        return response;
    }

    public ProductDto convertToDto(Product product){
        ProductDto  dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setRatings(product.getRatings());
        dto.setCategory(product.getCategory());
        dto.setSeller(product.getSeller());
        dto.setStock(product.getStock());
        dto.setNumOfReviews(product.getNumOfReviews());

       
       List<ProductReviewDto> reviewDtos = product.getReviews().stream().map(review -> {
            ProductReviewDto reviewDto = new ProductReviewDto();
            reviewDto.setProductId(review.getId());
            reviewDto.setComment(review.getComment());
            reviewDto.setRating(review.getRating());
            return reviewDto;
        }).collect(Collectors.toList());
        dto.setReviews(reviewDtos);

        List<ProductImageDto> imageDtos = product.getImages() .stream().map(Image -> {
            ProductImageDto imageDto = new ProductImageDto(Image.getPublicId());
            return imageDto;
        }).collect(Collectors.toList()); 

        dto.setImages(imageDtos);
        return dto;
    }

    public Product getproductById(Long id){
        return productRepository.findById(id).orElseThrow(()-> new RuntimeException("Product Not Found with This id "+id));
    }

    public List<Product> searchProducts(String category,Double minPrice,Double maxPrice,String Keyword,Double rating){
        Specification<Product>  spec = Specification.where(ProductSpecification.hasCategory(category))
        .and(ProductSpecification.priceBetween(minPrice, maxPrice))
        .and(ProductSpecification.hasNameOrDspecificationLike(Keyword))
        .and(ProductSpecification.ratingGreaterThan(rating));

      return  productRepository.findAll(spec);
    }

    public void addReview(ProductReviewDto reviewDto) {
     Product product =   productRepository.findById(reviewDto.getProductId()).orElseThrow(()-> new RuntimeException("Product Not Found"));

     ProductReview review = new ProductReview();
     review.setComment(reviewDto.getComment());
     review.setRating(reviewDto.getRating());
     review.setProduct(product);
     productReviewRepository.save(review);
    }
} 
   