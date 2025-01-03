package controller;

import entities.Order;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.OrderDao;
import utils.SessionUtils;

public class SearchOrderController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;
    private long id;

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
            OrderDao dao = SessionUtils.getOrderDao(connection, session);
            Order order = dao.search(id);
            request.setAttribute("response", order.toJson());
        } catch (Exception ex) {
            Logger.getLogger(SearchOrderController.class.getName()).log(Level.SEVERE, null, ex);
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
