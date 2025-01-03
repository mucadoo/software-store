package controller;

import entities.Customer;
import entities.PaymentMethod;
import entities.Order;
import entities.Product;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.CustomerDao;
import persistence.ConnectionInterface;
import persistence.PaymentMethodDao;
import persistence.OrderDao;
import persistence.ProductDao;
import utils.SessionUtils;

public class ListOrdersController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        page = "pages/loader.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            CustomerDao customerDao = SessionUtils.getCustomerDao(connection, session);
            ProductDao productDao = SessionUtils.getProductDao(connection, session);
            PaymentMethodDao paymentMethodDao = SessionUtils.getPaymentMethodDao(connection, session);
            OrderDao orderDao = SessionUtils.getOrderDao(connection, session);
            List<Customer> customerList = customerDao.list();
            List<Product> productList = productDao.list();
            List<Order> pendingOrders = orderDao.listPending();
            List<Order> completedOrders = orderDao.listCompleted();
            List<PaymentMethod> paymentMethodList = paymentMethodDao.list();
            request.setAttribute("page", "orders");
            request.setAttribute("context", "admin");
            request.setAttribute("customerList", customerList);
            request.setAttribute("productList", productList);
            request.setAttribute("paymentMethodList", paymentMethodList);
            request.setAttribute("pendingOrders", pendingOrders);
            request.setAttribute("completedOrders", completedOrders);
        } catch (Exception ex) {
            Logger.getLogger(ListOrdersController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public String getReturnPage() {
        return page;
    }

    @Override
    public ReturnType getReturnType() {
        return ReturnType.FORWARD;
    }

}
