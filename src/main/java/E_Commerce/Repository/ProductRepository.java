package E_Commerce.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import E_Commerce.Product;


public interface ProductRepository extends JpaRepository<Product,Long> , JpaSpecificationExecutor<Product> {

    
}
