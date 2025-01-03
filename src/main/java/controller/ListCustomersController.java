package controller;

import entities.Customer;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.CustomerDao;
import persistence.ConnectionInterface;
import utils.SessionUtils;

public class ListCustomersController implements ControllerInterface {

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
            CustomerDao dao = SessionUtils.getCustomerDao(connection, session);
            List<Customer> customerList = dao.list();
            request.setAttribute("page", "customers");
            request.setAttribute("context", "admin");
            request.setAttribute("customerList", customerList);
        } catch (Exception ex) {
            Logger.getLogger(ListCustomersController.class.getName()).log(Level.SEVERE, null, ex);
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
