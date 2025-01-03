package persistence;

import entities.Order;
import java.util.List;

public interface OrderDaoInterface {

    List<Order> listPending();

    List<Order> listCompleted();

    void insert(Order order);

    public void update(Order order);

    public void updateCompleted(Order order);

    public Order search(Long id);

}
