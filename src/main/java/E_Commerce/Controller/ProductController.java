package E_Commerce.Controller;


import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import E_Commerce.Product;
import E_Commerce.Service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping
    public Map<String,Object> getAllProduct(@RequestParam(defaultValue ="0")int page, @RequestParam(defaultValue = "5")int size){
        return productService.getAllProduct(page,size);
    }
    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id){
        return productService.getproductById(id);
    }
    @GetMapping("/search")
    public List <Product> searchProducts(@RequestParam(required=false) String category, @RequestParam(required=false) Double minPrice,@RequestParam(required=false) Double maxPrice,String keyWord,@RequestParam(required=false) Double rating){
        return productService.searchProducts(category, minPrice, maxPrice, keyWord, rating);
    }
}
