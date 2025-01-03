package controller;

import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class LogoutController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        page = "index.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        HttpSession session = request.getSession();
        SessionUtils.logout(session);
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
