package controller;

import entities.PaymentMethod;
import entities.Order;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.OrderDao;
import utils.SessionUtils;

public class FinalOrderController implements ControllerInterface {

    private String page;
    private Order order;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        Long orderId = Long.parseLong(request.getParameter("id"));
        Long paymentMethodId = Long.parseLong(request.getParameter("cmbPayment"));
        order = new Order(orderId, null, null, null, null, new PaymentMethod(paymentMethodId, null), null, null);
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            OrderDao dao = SessionUtils.getOrderDao(connection, session);
            dao.updateCompleted(order);
        } catch (Exception ex) {
            Logger.getLogger(FinalOrderController.class.getName()).log(Level.SEVERE, null, ex);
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
