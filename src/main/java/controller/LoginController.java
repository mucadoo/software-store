package controller;

import entities.User;
import persistence.ConnectionInterface;
import persistence.UserDaoInterface;
import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class LoginController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;
    private String username;
    private String password;

    @Override
    public void init(HttpServletRequest request) {
        page = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConnectionInterface connection = SessionUtils.getConnection(session);
            UserDaoInterface dao = SessionUtils.getUserDao(connection, session);
            username = request.getParameter("username");
            password = request.getParameter("password");
            User user = dao.login(username, password);
            SessionUtils.login(user, session);
            request.setAttribute("response", user != null);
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
