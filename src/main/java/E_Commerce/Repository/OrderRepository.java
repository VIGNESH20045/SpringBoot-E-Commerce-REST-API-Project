package E_Commerce.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import E_Commerce.Order.Order;

public interface  OrderRepository extends JpaRepository<Order, Long> {
 Optional<Order> findByReferenceId(String referenceId);
}
