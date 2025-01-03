package entities;

public class Customer {

    private Long customerId;
    private String name;
    private String phone;
    private String email;
    private String taxId;

    public Customer(Long customerId, String name, String phone, String email, String taxId) {
        this.customerId = customerId;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.taxId = taxId;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTaxId() {
        return taxId;
    }

    public void setTaxId(String taxId) {
        this.taxId = taxId;
    }

    public String toJson() {
        return "{"
                + "\"id\": \"" + this.customerId + "\","
                + "\"name\": \"" + this.name + "\","
                + "\"phone\": \"" + this.phone + "\","
                + "\"email\": \"" + this.email + "\","
                + "\"taxId\": \"" + this.taxId + "\""
                + "}";
    }

}
