package amazon_lite.com.service;

import amazon_lite.com.dto.OrderItemResponse;
import amazon_lite.com.dto.OrderResponse;
import amazon_lite.com.model.*;
import amazon_lite.com.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final UserRepository userRepo;
    private final CartRepository cartRepo;
    private final ProductRepository productRepo;
    private final OrderRepository orderRepo;

    public OrderService(UserRepository userRepo, CartRepository cartRepo,
                        ProductRepository productRepo, OrderRepository orderRepo) {
        this.userRepo = userRepo;
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.orderRepo = orderRepo;
    }

    @Transactional
    public OrderResponse placeOrder(String username) {

        User user = userRepo.findByUsername(username).orElseThrow();

        Cart cart = cartRepo.findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Cart is empty"));

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CREATED);
        order.setCreatedAt(LocalDateTime.now());

        List<OrderItem> orderItems = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (CartItem cartItem : cart.getItems()) {
            Product product = cartItem.getProduct();

            if (product.getStock() < cartItem.getQuantity()) {
                throw new RuntimeException("Not enough stock for " + product.getName());
            }

            product.setStock(product.getStock() - cartItem.getQuantity());
            productRepo.save(product);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProduct(product);
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPriceAtPurchase(product.getPrice());

            total = total.add(product.getPrice()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity())));

            orderItems.add(orderItem);
        }

        order.setItems(orderItems);
        order.setTotalAmount(total);

        cart.getItems().clear(); // Empty cart

        Order savedOrder = orderRepo.save(order);


        List<OrderItemResponse> itemResponses = savedOrder.getItems().stream()
                .map(i -> new OrderItemResponse(
                        i.getProduct().getName(),
                        i.getQuantity(),
                        i.getPriceAtPurchase().doubleValue()
                ))
                .toList();
        return new OrderResponse(
                savedOrder.getId(),
                savedOrder.getCreatedAt(),
                savedOrder.getStatus(),
                savedOrder.getTotalAmount(),
                itemResponses
        );

    }

    public List<OrderResponse> getUserOrders(String username) {

        List<Order> orders = orderRepo.findByUserUsernameOrderByCreatedAtDesc(username);

        return orders.stream().map(order -> {

            List<OrderItemResponse> items = order.getItems().stream()
                    .map(item -> new OrderItemResponse(
                            item.getProduct().getName(),
                            item.getQuantity(),
                            item.getPriceAtPurchase().doubleValue()
                    ))
                    .collect(Collectors.toList());

            return new OrderResponse(
                    order.getId(),
                    order.getCreatedAt(),
                    order.getStatus(),
                    order.getTotalAmount(),
                    items
            );

        }).toList();

    }
}
