package controller;

import entities.Stock;
import entities.Product;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.ProductDaoInterface;
import utils.FormatUtils;
import utils.SessionUtils;

public class EditProductController implements ControllerInterface {

    private String page;
    private Product product;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String name = request.getParameter("name");
            String description = request.getParameter("description");
            BigDecimal price = FormatUtils.strToBig(request.getParameter("price"));
            Integer quantity = Integer.parseInt(request.getParameter("quantity"));
            product = new Product(id, name, description, price, new Stock(quantity, null));
            page = "pages/response.jsp";
            this.request = request;
        } catch (ParseException ex) {
            Logger.getLogger(EditProductController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            ProductDaoInterface dao = SessionUtils.getProductDao(connection, session);
            dao.update(product);
        } catch (Exception ex) {
            // Handle exception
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
