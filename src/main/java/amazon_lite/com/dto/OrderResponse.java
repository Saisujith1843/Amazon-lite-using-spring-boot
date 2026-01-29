package amazon_lite.com.dto;

import amazon_lite.com.model.OrderStatus;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class OrderResponse {

    private Integer orderId;
    private LocalDateTime createdAt;
    private OrderStatus status;
    private BigDecimal totalAmount;
    private List<OrderItemResponse> items;

    public OrderResponse(Integer orderId,
                         LocalDateTime createdAt,
                         OrderStatus status,
                         BigDecimal totalAmount,
                         List<OrderItemResponse> items) {
        this.orderId = orderId;
        this.createdAt = createdAt;
        this.status = status;
        this.totalAmount = totalAmount;
        this.items = items;
    }

    public Integer getOrderId() { return orderId; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status; }
    public BigDecimal getTotalAmount() { return totalAmount; }
    public List<OrderItemResponse> getItems() { return items; }
}
