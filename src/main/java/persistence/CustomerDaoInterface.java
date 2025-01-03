package persistence;

import entities.Customer;
import java.util.List;

public interface CustomerDaoInterface {

    List<Customer> list();

    void insert(Customer customer);

    public Customer search(long id);

    public void update(Customer customer);

    public void delete(long id);
}
