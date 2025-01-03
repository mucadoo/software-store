package controller;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.CustomerDaoInterface;
import utils.SessionUtils;

public class DelCustomerController implements ControllerInterface {

    private long id;
    private String page;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        id = Long.parseLong(request.getParameter("id"));
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            CustomerDaoInterface dao = SessionUtils.getCustomerDao(connection, session);
            dao.delete(id);
        } catch (Exception ex) {
            Logger.getLogger(DelCustomerController.class.getName()).log(Level.SEVERE, null, ex);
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
