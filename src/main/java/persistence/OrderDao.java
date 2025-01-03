package persistence;

import entities.Customer;
import entities.Stock;
import entities.PaymentMethod;
import entities.OrderItem;
import entities.Order;
import entities.Product;

import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrderDao implements OrderDaoInterface {

    private PreparedStatement listPendingStatement;
    private PreparedStatement insertStatement;
    private PreparedStatement insertItemStatement;
    private PreparedStatement updateCompletedStatement;
    private PreparedStatement listCompletedStatement;
    private PreparedStatement searchStatement;
    private PreparedStatement searchItems;
    private PreparedStatement updateStatement;
    private PreparedStatement deleteItems;
    private PreparedStatement updateStock;

    public OrderDao(ConnectionInterface connection) {
        try {
            String sql;
            sql = "insert into \"ORDER\" (customer_id) values (?)";
            insertStatement = connection.getConnection().prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            sql = "update \"ORDER\" set customer_id = ? where order_id = ?";
            updateStatement = connection.getConnection().prepareStatement(sql);
            sql = "delete from order_item where order_id = ?";
            deleteItems = connection.getConnection().prepareStatement(sql);
            sql = "insert into order_item values (?,?,?)";
            insertItemStatement = connection.getConnection().prepareStatement(sql);
            sql = "select a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id, SUM(quantity * price) as total from \"ORDER\" a join customer b on a.customer_id = b.customer_id join order_item c on a.order_id = c.order_id join product d on c.product_id = d.product_id where pickup_date is null group by a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id";
            listPendingStatement = connection.getConnection().prepareStatement(sql);
            sql = "select a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id, SUM(quantity * price) as total from \"ORDER\" a join customer b on a.customer_id = b.customer_id join order_item c on a.order_id = c.order_id join product d on c.product_id = d.product_id where pickup_date is not null group by a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id";
            listCompletedStatement = connection.getConnection().prepareStatement(sql);
            sql = "select a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id, SUM(quantity * price) as total from \"ORDER\" a join customer b on a.customer_id = b.customer_id join order_item c on a.order_id = c.order_id join product d on c.product_id = d.product_id where a.order_id = ? group by a.order_id, order_date, pickup_date, a.customer_id, b.name, phone, email, tax_id";
            searchStatement = connection.getConnection().prepareStatement(sql);
            sql = "select a.product_id, b.name, a.quantity, b.price from order_item a join product b on a.product_id = b.product_id where a.order_id = ?";
            searchItems = connection.getConnection().prepareStatement(sql);
            sql = "update \"ORDER\" set payment_method_id = ?, pickup_date = current_timestamp where order_id = ?";
            updateCompletedStatement = connection.getConnection().prepareStatement(sql);
            sql = "update stock set quantity = quantity - (select quantity from order_item where product_id = stock.product_id and order_id = ?) where product_id in(select product_id from order_item where order_id = ?)";
            updateStock = connection.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void insert(Order order) {
        try {
            insertStatement.setLong(1, order.getCustomer().getCustomerId());
            insertStatement.executeUpdate();
            ResultSet rs = insertStatement.getGeneratedKeys();
            rs.next();
            long orderId = rs.getLong(1);
            for (OrderItem item : order.getItems()) {
                insertItemStatement.setLong(1, orderId);
                insertItemStatement.setLong(2, item.getProduct().getProductId());
                insertItemStatement.setInt(3, item.getQuantity());
                insertItemStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Order> listPending() {
        List<Order> orders = new ArrayList<>();
        try {
            ResultSet result = listPendingStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("order_id");
                Date orderDate = result.getTimestamp("order_date");
                Date pickupDate = result.getTimestamp("pickup_date");
                Double total = result.getDouble("total");
                Customer customer = new Customer(result.getLong("customer_id"), result.getString("name"), result.getString("phone"), result.getString("email"), result.getString("tax_id"));
                Order order = new Order(id, null, orderDate, pickupDate, customer, null, total, null);
                orders.add(order);
            }
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return orders;
    }

    @Override
    public void updateCompleted(Order order) {
        try {
            updateCompletedStatement.setLong(1, order.getPaymentMethod().getPaymentMethodId());
            updateCompletedStatement.setLong(2, order.getOrderId());
            updateCompletedStatement.executeUpdate();
            updateStock.setLong(1, order.getOrderId());
            updateStock.setLong(2, order.getOrderId());
            updateStock.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Order> listCompleted() {
        List<Order> orders = new ArrayList<>();
        try {
            ResultSet result = listCompletedStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("order_id");
                Date orderDate = result.getTimestamp("order_date");
                Date pickupDate = result.getTimestamp("pickup_date");
                Double total = result.getDouble("total");
                Customer customer = new Customer(result.getLong("customer_id"), result.getString("name"), result.getString("phone"), result.getString("email"), result.getString("tax_id"));
                Order order = new Order(id, null, orderDate, pickupDate, customer, null, total, null);
                orders.add(order);
            }
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return orders;
    }

    @Override
    public Order search(Long id) {
        List<OrderItem> items = new ArrayList<>();
        Order order = null;
        try {
            searchStatement.setLong(1, id);
            ResultSet result = searchStatement.executeQuery();
            result.next();
            Date orderDate = result.getTimestamp("order_date");
            Date pickupDate = result.getTimestamp("pickup_date");
            Double total = result.getDouble("total");
            Customer customer = new Customer(result.getLong("customer_id"), result.getString("name"), result.getString("phone"), result.getString("email"), result.getString("tax_id"));
            searchItems.setLong(1, id);
            result = searchItems.executeQuery();
            while (result.next()) {
                Long productId = result.getLong("product_id");
                String name = result.getString("name");
                Integer quantity = result.getInt("quantity");
                BigDecimal price = result.getBigDecimal("price");
                OrderItem item = new OrderItem(quantity, new Product(productId, name, null, price, new Stock(null, null)));
                items.add(item);
            }
            order = new Order(id, items, orderDate, pickupDate, customer, new PaymentMethod(null, null), total, null);
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return order;
    }

    @Override
    public void update(Order order) {
        try {
            updateStatement.setLong(1, order.getCustomer().getCustomerId());
            updateStatement.setLong(2, order.getOrderId());
            updateStatement.executeUpdate();
            deleteItems.setLong(1, order.getOrderId());
            deleteItems.executeUpdate();
            for (OrderItem item : order.getItems()) {
                insertItemStatement.setLong(1, order.getOrderId());
                insertItemStatement.setLong(2, item.getProduct().getProductId());
                insertItemStatement.setInt(3, item.getQuantity());
                insertItemStatement.executeUpdate();
            }
        } catch (SQLException ex) {
            Logger.getLogger(OrderDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
