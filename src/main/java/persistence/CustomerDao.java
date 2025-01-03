package persistence;

import entities.Customer;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class CustomerDao implements CustomerDaoInterface {

    private ConnectionInterface connection;
    private PreparedStatement listStatement;
    private PreparedStatement insertStatement;
    private PreparedStatement searchStatement;
    private PreparedStatement updateStatement;
    private PreparedStatement deleteStatement;

    public CustomerDao(ConnectionInterface connection)  {
        try {
            this.connection = connection;
            String sql;
            sql = "select customer_id, name, phone, email, tax_id from customer";
            listStatement = connection.getConnection().prepareStatement(sql);
            sql = "select name, phone, email, tax_id from customer where customer_id=?";
            searchStatement = connection.getConnection().prepareStatement(sql);
            sql = "insert into customer (name, phone, email, tax_id) values (?,?,?,?)";
            insertStatement = connection.getConnection().prepareStatement(sql);
            sql = "update customer set name=?, phone=?, email=?, tax_id=? where customer_id=?";
            updateStatement = connection.getConnection().prepareStatement(sql);
            sql = "delete from customer where customer_id=?";
            deleteStatement = connection.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<Customer> list()  {
        List<Customer> customers = new ArrayList<>();
        try {
            ResultSet result = listStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("customer_id");
                String name = result.getString("name");
                String phone = result.getString("phone");
                String email = result.getString("email");
                String taxId = result.getString("tax_id");
                Customer customer = new Customer(id, name, phone, email, taxId);
                customers.add(customer);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return customers;
    }

    @Override
    public void insert(Customer customer)  {
        try {
            insertStatement.setString(1, customer.getName());
            insertStatement.setString(2, customer.getPhone());
            insertStatement.setString(3, customer.getEmail());
            insertStatement.setString(4, customer.getTaxId());
            insertStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Customer search(long id)  {
        Customer customer = null;
        try {
            searchStatement.setLong(1, id);
            ResultSet result = searchStatement.executeQuery();
            while (result.next()) {
                String name = result.getString("name");
                String phone = result.getString("phone");
                String email = result.getString("email");
                String taxId = result.getString("tax_id");
                customer = new Customer(id, name, phone, email, taxId);
            }
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return customer;
    }

    @Override
    public void update(Customer customer)  {
        try {
            updateStatement.setString(1, customer.getName());
            updateStatement.setString(2, customer.getPhone());
            updateStatement.setString(3, customer.getEmail());
            updateStatement.setString(4, customer.getTaxId());
            updateStatement.setLong(5, customer.getCustomerId());
            updateStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void delete(long id)  {
        try {
            deleteStatement.setLong(1, id);
            deleteStatement.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
