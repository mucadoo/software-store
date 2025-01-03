package controller;

import entities.Product;
import entities.Stock;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.ProductDao;
import utils.FormatUtils;
import utils.SessionUtils;

public class AddProductController implements ControllerInterface {

    private String page;
    private Product product;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        try {
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            BigDecimal price = FormatUtils.strToBig(request.getParameter("price"));
            Integer quantity = Integer.parseInt(request.getParameter("quantity"));
            product = new Product(null, name, description, price, new Stock(quantity, null));
            page = "pages/response.jsp";
            this.request = request;
        } catch (ParseException ex) {
            Logger.getLogger(AddProductController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            ProductDao dao = SessionUtils.getProductDao(connection, session);
            dao.insert(product);
        } catch (Exception ex) {
            Logger.getLogger(AddProductController.class.getName()).log(Level.SEVERE, null, ex);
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
