package persistence;

import entities.Stock;
import entities.Product;
import java.math.BigDecimal;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ProductDao implements ProductDaoInterface {

    private ConnectionInterface connection;
    private PreparedStatement listStatement;
    private PreparedStatement insertStatement;
    private PreparedStatement searchStatement;
    private PreparedStatement updateStatement;
    private PreparedStatement deleteStatement;
    private PreparedStatement insertStockStatement;
    private PreparedStatement updateStockStatement;
    private PreparedStatement deleteStockStatement;

    public ProductDao(ConnectionInterface connection)  {
        try {
            this.connection = connection;
            String sql;
            sql = "select a.product_id, name, description, price, b.quantity, b.quantity - CASE WHEN (select sum(quantity) from order_item c join \"ORDER\" d on c.order_id = d.order_id where d.active = true and d.pickup_date is null and c.product_id = a.product_id group by c.product_id) is null THEN 0 ELSE (select sum(quantity) from order_item c join \"ORDER\" d on c.order_id = d.order_id where d.active = true and d.pickup_date is null and c.product_id = a.product_id group by c.product_id) END as available_quantity from product a join stock b on a.product_id = b.product_id";
            listStatement = connection.getConnection().prepareStatement(sql);
            sql = "select a.product_id, name, description, price, quantity from product a join stock b on a.product_id = b.product_id where a.product_id=?";
            searchStatement = connection.getConnection().prepareStatement(sql);
            sql = "insert into product (name, description, price) values (?,?,?)";
            insertStatement = connection.getConnection().prepareStatement(sql);
            sql = "insert into stock (product_id, quantity) values ((select max(product_id) from product),?)";
            insertStockStatement = connection.getConnection().prepareStatement(sql);
            sql = "update product set name=?, description=?, price=? where product_id=?";
            updateStatement = connection.getConnection().prepareStatement(sql);
            sql = "update stock set quantity=? where product_id=?";
            updateStockStatement = connection.getConnection().prepareStatement(sql);
            sql = "delete from product where product_id=?";
            deleteStatement = connection.getConnection().prepareStatement(sql);
            sql = "delete from stock where product_id=?";
            deleteStockStatement = connection.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Product> list()  {
        List<Product> products = new ArrayList<>();
        try {
            ResultSet result = listStatement.executeQuery();
            while (result.next()) {
                Long id = result.getLong("product_id");
                String name = result.getString("name");
                String description = result.getString("description");
                BigDecimal price = result.getBigDecimal("price");
                Integer quantity = result.getInt("quantity");
                Integer availableQuantity = result.getInt("available_quantity");
                Product product = new Product(id, name, description, price, new Stock(quantity, availableQuantity));
                products.add(product);
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return products;
    }

    @Override
    public void insert(Product product)  {
        try {
            insertStatement.setString(1, product.getName());
            insertStatement.setString(2, product.getDescription());
            insertStatement.setBigDecimal(3, product.getPrice());
            insertStatement.executeUpdate();
            insertStockStatement.setInt(1, product.getStock().getQuantity());
            insertStockStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Product search(long id)  {
        Product product = null;
        try {
            searchStatement.setLong(1, id);
            ResultSet result = searchStatement.executeQuery();
            while (result.next()) {
                String name = result.getString("name");
                String description = result.getString("description");
                BigDecimal price = result.getBigDecimal("price");
                Integer quantity = result.getInt("quantity");
                product = new Product(id, name, description, price, new Stock(quantity, null));
            }
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return product;
    }

    @Override
    public void update(Product product)  {
        try {
            updateStatement.setString(1, product.getName());
            updateStatement.setString(2, product.getDescription());
            updateStatement.setBigDecimal(3, product.getPrice());
            updateStatement.setLong(4, product.getProductId());
            updateStatement.executeUpdate();
            updateStockStatement.setInt(1, product.getStock().getQuantity());
            updateStockStatement.setLong(2, product.getProductId());
            updateStockStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(long id)  {
        try {
            deleteStockStatement.setLong(1, id);
            deleteStockStatement.executeUpdate();
            deleteStatement.setLong(1, id);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(ProductDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
