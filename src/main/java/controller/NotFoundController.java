package controller;

import javax.servlet.http.HttpServletRequest;

public class NotFoundController implements ControllerInterface {

    private String page;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        page = "pages/loader.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        request.setAttribute("page", "404");
    }

    @Override
    public String getReturnPage() {
        return page;
    }

    @Override
    public ControllerInterface.ReturnType getReturnType() {
        return ControllerInterface.ReturnType.FORWARD;
    }

}
