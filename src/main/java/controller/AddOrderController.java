package controller;

import entities.Customer;
import entities.Product;
import entities.OrderItem;
import entities.Order;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.OrderDao;
import utils.SessionUtils;

public class AddOrderController implements ControllerInterface {

    private String page;
    private Order order;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        List<OrderItem> itemList = new ArrayList<>();
        Long customerId = Long.parseLong(request.getParameter("cmbCli"));
        String itemsStr = request.getParameter("items");
        String[] items = itemsStr.split("_");
        for (String item : items) {
            Long productId = Long.parseLong(item.split("-")[0]);
            Integer quantity = Integer.parseInt(item.split("-")[1]);
            OrderItem orderItem = new OrderItem(quantity, new Product(productId, null, null, null, null));
            itemList.add(orderItem);
        }
        order = new Order(null, itemList, null, null, new Customer(customerId, null, null, null, null), null, null, null);
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            OrderDao dao = SessionUtils.getOrderDao(connection, session);
            dao.insert(order);
        } catch (Exception ex) {
            Logger.getLogger(AddOrderController.class.getName()).log(Level.SEVERE, null, ex);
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
