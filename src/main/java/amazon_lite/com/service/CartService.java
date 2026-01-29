package amazon_lite.com.service;

import amazon_lite.com.dto.CartItemRequest;
import amazon_lite.com.dto.CartItemResponse;
import amazon_lite.com.model.Cart;
import amazon_lite.com.model.CartItem;
import amazon_lite.com.model.Product;
import amazon_lite.com.repository.CartRepository;
import amazon_lite.com.repository.ProductRepository;
import amazon_lite.com.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepo;
    private final ProductRepository productRepo;
    private final UserRepository userRepo;

    public CartService(CartRepository cartRepo,
                       ProductRepository productRepo,
                       UserRepository userRepo) {
        this.cartRepo = cartRepo;
        this.productRepo = productRepo;
        this.userRepo = userRepo;
    }

    public void addToCart(String username, CartItemRequest request) {

        Cart cart = cartRepo.findByUserUsername(username)
                .orElseGet(() -> {
                    Cart newCart = new Cart();
                    newCart.setUser(userRepo.findByUsername(username)
                            .orElseThrow(()-> new RuntimeException("username not found!")));
                    return cartRepo.save(newCart);
                });

        Product product = productRepo.findById(request.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found"));

        CartItem item = cart.getItems().stream()
                .filter(ci -> ci.getProduct().getId().equals(product.getId()))
                .findFirst()
                .orElse(null);

        if (item != null) {
            item.setQuantity(item.getQuantity() + request.getQuantity());
        } else {
            CartItem newItem = new CartItem();
            newItem.setCart(cart);
            newItem.setProduct(product);
            newItem.setQuantity(request.getQuantity());
            cart.getItems().add(newItem);
        }
        cartRepo.save(cart);
    }

    public List<CartItemResponse> getCart(String username) {
        Cart cart = cartRepo.findByUserUsername(username)
                .orElseThrow(() -> new RuntimeException("Cart empty"));

        return cart.getItems().stream()
                .map(i -> new CartItemResponse(
                        i.getProduct().getName(),
                        i.getQuantity(),
                        i.getProduct().getPrice().doubleValue()
                ))
                .toList();
    }
}
