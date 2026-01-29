package amazon_lite.com.dto;

import java.math.BigDecimal;

public class ProductResponse {


    private Integer id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stock;
    private String categoryName;

    public ProductResponse(Integer id,
                           String name,
                           String description,
                           BigDecimal price,
                           Integer stock,
                           String categoryName) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
        this.categoryName = categoryName;
    }

    public Integer getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getDescription() {
            return description;
    }
    public BigDecimal getPrice() {
        return price;
    }
    public Integer getStock() {
        return stock;
    }
    public String getCategoryName() {
        return categoryName;
    }

}
