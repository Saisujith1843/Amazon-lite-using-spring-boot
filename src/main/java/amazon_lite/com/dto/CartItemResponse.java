package amazon_lite.com.dto;

public class CartItemResponse {

    private String productName;
    private Integer quantity;
    private double price;

    public CartItemResponse(String productName, Integer quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }
    public String getProduct() {
        return productName;
    }
    public void setProduct(String product) {
        this.productName = product;
    }
    public Integer getQuantity() {
        return quantity;
    }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}
