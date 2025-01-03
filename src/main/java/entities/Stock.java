package entities;

public class Stock {

    private Integer quantity;
    private Integer availableQuantity;

    public Stock(Integer quantity, Integer availableQuantity) {
        this.quantity = quantity;
        this.availableQuantity = availableQuantity;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public Integer getAvailableQuantity() {
        return availableQuantity;
    }

    public void setAvailableQuantity(Integer availableQuantity) {
        this.availableQuantity = availableQuantity;
    }

    String toJson() {
        return "{"
                + "\"quantity\": \"" + this.quantity + "\","
                + "\"availableQuantity\": \"" + this.availableQuantity + "\""
                + "}";
    }

}
