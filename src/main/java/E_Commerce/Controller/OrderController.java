package E_Commerce.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import E_Commerce.Dto.CreateOrderRequest;
import E_Commerce.Dto.OrderCreated;
import E_Commerce.Order.Order;
import E_Commerce.Service.OrderService;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @PostMapping
    public ResponseEntity<?>createOrder(@RequestBody CreateOrderRequest orderRequest){
    OrderCreated order =    orderService.createOrder(orderRequest);
    return  ResponseEntity.ok().body(order);  
    }
    @GetMapping("/{referenceId}")
    public ResponseEntity<?>getOrder(@PathVariable String referenceId){
     Order order =    orderService.getOrder(referenceId);
     return  ResponseEntity.ok().body(order);  
    }
}
