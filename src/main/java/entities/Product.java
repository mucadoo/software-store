package entities;

import java.math.BigDecimal;

public class Product {

    private Long productId;
    private String name;
    private String description;
    private BigDecimal price;
    private Stock stock;

    public Product(Long productId, String name, String description, BigDecimal price, Stock stock) {
        this.productId = productId;
        this.name = name;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Stock getStock() {
        return stock;
    }

    public void setStock(Stock stock) {
        this.stock = stock;
    }

    public String toJson() {
        return "{"
                + "\"id\": \"" + this.productId + "\","
                + "\"name\": \"" + this.name + "\","
                + "\"description\": \"" + this.description + "\","
                + "\"price\": \"" + this.price + "\","
                + "\"stock\": " + this.stock.toJson()
                + "}";
    }

}
