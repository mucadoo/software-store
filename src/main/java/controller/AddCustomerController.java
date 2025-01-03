package controller;

import entities.Customer;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.CustomerDaoInterface;
import persistence.ConnectionInterface;
import utils.SessionUtils;

public class AddCustomerController implements ControllerInterface {

    private String page;
    private Customer customer;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String email = request.getParameter("email");
        String tax_id = request.getParameter("tax_id");
        customer = new Customer(new Long(0), name, phone, email, tax_id);
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        HttpSession session = request.getSession();
        ConnectionInterface connection = SessionUtils.getConnection(session);
        CustomerDaoInterface dao = SessionUtils.getCustomerDao(connection, session);
        dao.insert(customer);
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
