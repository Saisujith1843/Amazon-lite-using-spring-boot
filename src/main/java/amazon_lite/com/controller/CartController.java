package amazon_lite.com.controller;

import amazon_lite.com.dto.CartItemRequest;
import amazon_lite.com.dto.CartItemResponse;
import amazon_lite.com.service.CartService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    public String addToCart(@RequestBody CartItemRequest request,
                            Authentication authentication) {
        cartService.addToCart(authentication.getName(), request);
        return "Added to cart";
    }

    @GetMapping
    public List<CartItemResponse> getCart(Authentication authentication) {
        return cartService.getCart(authentication.getName());
    }
}
