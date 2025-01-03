package controller;

import entities.Customer;
import entities.OrderItem;
import entities.Order;
import entities.Product;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.OrderDao;
import utils.SessionUtils;

public class EditOrderController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;
    private Order order;

    @Override
    public void init(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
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
        order = new Order(id, itemList, null, null, new Customer(customerId, null, null, null, null), null, null, null);
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        HttpSession session = request.getSession();
        ConnectionInterface connection = SessionUtils.getConnection(session);
        OrderDao dao = SessionUtils.getOrderDao(connection, session);
        dao.update(order);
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
