package app;

import entities.Stock;
import entities.Product;
import java.math.BigDecimal;
import persistence.Connection;
import persistence.ProductDao;

public class Tests {

    private static final Connection CONNECTION = new Connection("localhost", 1527, "SW_STORE", "admin", "admin");

    public static void main(String[] args) {
        insertProduct();
    }

    public static void insertProduct() {
        Product p = new Product(null, "Samucão", "My little god", new BigDecimal("50"), new Stock(5, null));
        ProductDao pDao = new ProductDao(CONNECTION);
        pDao.insert(p);
        for (Product prod : pDao.list()) {
            System.out.println(prod.toJson());
        }
    }
}
