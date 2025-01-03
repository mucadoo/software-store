package entities;

import java.util.Date;
import java.util.List;

public class Order {

    private Long orderId;
    private List<OrderItem> items;
    private Date orderDate;
    private Date pickupDate;
    private Customer customer;
    private PaymentMethod paymentMethod;
    private Double totalValue;
    private Boolean active;

    public Order(Long orderId, List<OrderItem> items, Date orderDate, Date pickupDate, Customer customer, PaymentMethod paymentMethod, Double totalValue, Boolean active) {
        this.orderId = orderId;
        this.items = items;
        this.orderDate = orderDate;
        this.pickupDate = pickupDate;
        this.customer = customer;
        this.paymentMethod = paymentMethod;
        this.totalValue = totalValue;
        this.active = active;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    public Date getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Date orderDate) {
        this.orderDate = orderDate;
    }

    public Date getPickupDate() {
        return pickupDate;
    }

    public void setPickupDate(Date pickupDate) {
        this.pickupDate = pickupDate;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public String toJson() {
        return "{"
                + "\"orderId\": \"" + this.orderId + "\","
                + "\"items\": [" + this.itemsToJson() + "],"
                + "\"orderDate\": \"" + this.orderDate + "\","
                + "\"pickupDate\": \"" + this.pickupDate + "\","
                + "\"customer\": " + this.customer.toJson() + " ,"
                + "\"paymentMethod\": " + this.paymentMethod.toJson() + " ,"
                + "\"totalValue\": \"" + this.totalValue + "\","
                + "\"active\": \"" + this.active + "\""
                + "}";
    }

    private String itemsToJson() {
        String json = "";
        for (OrderItem item : this.items) {
            json += item.toJson() + ",";
        }
        return json.substring(0, json.length() - 1);
    }

}
