package amazon_lite.com.repository;

import amazon_lite.com.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarItemRepository extends JpaRepository<CartItem, Integer> {
}
