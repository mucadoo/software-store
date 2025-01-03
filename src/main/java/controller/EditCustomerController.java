package controller;

import entities.Customer;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.CustomerDaoInterface;
import utils.SessionUtils;

public class EditCustomerController implements ControllerInterface {

    private String page;
    private Customer customer;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String tax_id = request.getParameter("tax_id");
        customer = new Customer(id, name, phone, email, tax_id);
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            CustomerDaoInterface dao = SessionUtils.getCustomerDao(connection, session);
            dao.update(customer);
        } catch (Exception ex) {
            Logger.getLogger(EditCustomerController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public String getReturnPage() {
        return page;
    }

    @Override
    public ReturnType getReturnType() {
        return ReturnType.REDIRECT;
    }

}
