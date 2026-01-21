package E_Commerce.Service;

import java.util.ArrayList;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import E_Commerce.Dto.CreateOrderRequest;
import E_Commerce.Dto.OrderCreated;
import E_Commerce.Dto.OrderItemDto;
import E_Commerce.Order.Order;
import E_Commerce.Order.OrderItem;
import E_Commerce.Product;
import E_Commerce.Repository.OrderRepository;
import E_Commerce.Repository.ProductRepository;

@Service
public class OrderService {

    @Autowired
    private ProductRepository prodRep;

    @Autowired
    private OrderRepository orderRepo;

    public OrderCreated createOrder(CreateOrderRequest orderRequest) {

        Order order = new Order();
        order.setStatus("PENDING");
        order.setOrderItems(new ArrayList<>()); // ✅ FIX 1

        double totalItemsAmount = 0;

        for (OrderItemDto item : orderRequest.getOrderItems()) {

            // ✅ FIX 2: Validate productId
            if (item.getProductId() == null) {
                throw new RuntimeException("Product ID must not be null");
            }

            Product product = prodRep.findById(item.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product Not Found"));

            OrderItem orderItem = new OrderItem();
            orderItem.setName(item.getName());
            orderItem.setPrice(item.getPrice());
            orderItem.setImage(item.getImage());
            orderItem.setQuantity(item.getQuantity());
            orderItem.setProduct(product);

            totalItemsAmount += item.getPrice() * item.getQuantity();

            order.getOrderItems().add(orderItem);
        }

        order.setTotalItemsAmount(totalItemsAmount);

        double taxAmount = 10;
        double totalAmount = totalItemsAmount + taxAmount; // ✅ FIX 3

        order.setTaxAmount(taxAmount);
        order.setTotalAmount(totalAmount);
        String refId = UUID.randomUUID().toString();
        order.setReferenceId(refId);
        orderRepo.save(order);
        return new OrderCreated(refId);
    }

    public Order getOrder(String referenceId) {
    return orderRepo.findByReferenceId(referenceId).orElseThrow(()-> new RuntimeException("No order found with referenceId"));
       
    }
}

