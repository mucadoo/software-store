package controller;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistence.ConnectionInterface;
import persistence.ProductDaoInterface;
import utils.SessionUtils;

public class DelProductController implements ControllerInterface {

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
            ProductDaoInterface dao = SessionUtils.getProductDao(connection, session);
            dao.delete(id);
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
