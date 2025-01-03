package controller;

import entities.Product;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import persistence.ConnectionInterface;
import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ProductDao;

public class ListProductsController implements ControllerInterface {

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
            ProductDao dao = SessionUtils.getProductDao(connection, session);
            List<Product> productList = dao.list();
            request.setAttribute("page", "products");
            request.setAttribute("context", "admin");
            request.setAttribute("productList", productList);
        } catch (Exception ex) {
            Logger.getLogger(ListProductsController.class.getName()).log(Level.SEVERE, null, ex);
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
