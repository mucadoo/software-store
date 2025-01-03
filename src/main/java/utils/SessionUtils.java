package utils;

import javax.servlet.http.HttpSession;
import entities.User;
import persistence.ConnectionInterface;
import persistence.Connection;
import persistence.CustomerDao;
import persistence.PaymentMethodDao;
import persistence.OrderDao;
import persistence.ProductDao;
import persistence.UserDao;

public class SessionUtils {

    public static ConnectionInterface getConnection(HttpSession session) {
        ConnectionInterface connection;
        connection = (ConnectionInterface) session.getAttribute("connection");
        if (connection == null) {
            connection = new Connection(System.getenv("DB_HOST"), Integer.parseInt(System.getenv("DB_PORT")), System.getenv("DB_NAME"), System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
            session.setAttribute("connectionSession", connection);
        }
        return connection;
    }

    public static UserDao getUserDao(ConnectionInterface connection, HttpSession session) {
        UserDao dao;
        dao = (UserDao) session.getAttribute("userDao");
        if (dao == null) {
            dao = new UserDao(connection);
            session.setAttribute("userDao", dao);
        }
        return dao;
    }

    public static ProductDao getProductDao(ConnectionInterface connection, HttpSession session) {
        ProductDao dao;
        dao = (ProductDao) session.getAttribute("productDao");
        if (dao == null) {
            dao = new ProductDao(connection);
            session.setAttribute("productDao", dao);
        }
        return dao;
    }

    public static CustomerDao getCustomerDao(ConnectionInterface connection, HttpSession session) {
        CustomerDao dao;
        dao = (CustomerDao) session.getAttribute("CustomerDao");
        if (dao == null) {
            dao = new CustomerDao(connection);
            session.setAttribute("CustomerDao", dao);
        }
        return dao;
    }

    public static void login(User user, HttpSession session) {
        session.setAttribute("user", user);
    }

    public static void logout(HttpSession session) {
        session.invalidate();
    }

    public static boolean logged(HttpSession session) {
        return session.getAttribute("user") != null;
    }

    public static OrderDao getOrderDao(ConnectionInterface connection, HttpSession session) {
        OrderDao dao;
        dao = (OrderDao) session.getAttribute("orderDao");
        if (dao == null) {
            dao = new OrderDao(connection);
            session.setAttribute("orderDao", dao);
        }
        return dao;
    }

    public static PaymentMethodDao getPaymentMethodDao(ConnectionInterface connection, HttpSession session) {
        PaymentMethodDao dao;
        dao = (PaymentMethodDao) session.getAttribute("paymentMethodDao");
        if (dao == null) {
            dao = new PaymentMethodDao(connection);
            session.setAttribute("paymentMethodDao", dao);
        }
        return dao;
    }

}
