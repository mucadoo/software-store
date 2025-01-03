package persistence;

import entities.Product;
import java.util.List;

public interface ProductDaoInterface {

    List<Product> list();

    void insert(Product product);

    public Product search(long id);

    public void update(Product product);

    public void delete(long id);
}
