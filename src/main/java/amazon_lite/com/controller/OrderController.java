package amazon_lite.com.controller;


import amazon_lite.com.dto.OrderResponse;
import amazon_lite.com.model.Order;
import amazon_lite.com.service.OrderService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user/order")
public class OrderController {

    private final OrderService orderService;


    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/checkout")
    public OrderResponse checkout(Authentication authentication) {
        String username = authentication.getName();
        return orderService.placeOrder(username);
    }

    @GetMapping
    public List<OrderResponse> getMyOrders(Authentication authentication) {
        String username = authentication.getName();
        return orderService.getUserOrders(username);
    }


}
