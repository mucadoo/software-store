package controller;

import entities.Product;
import persistence.ConnectionInterface;
import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ProductDaoInterface;

public class SearchProductController implements ControllerInterface {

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
            ProductDaoInterface dao = SessionUtils.getProductDao(connection, session);
            Product product = dao.search(id);
            request.setAttribute("response", product.toJson());
        } catch (Exception ex) {
            request.setAttribute("response", ex.toString());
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
