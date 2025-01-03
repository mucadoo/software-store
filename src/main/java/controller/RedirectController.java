package controller;

import javax.servlet.http.HttpServletRequest;

public class RedirectController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        page = "index.jsp";
        this.request = request;
    }

    @Override
    public void execute() {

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
