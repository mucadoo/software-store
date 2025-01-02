package controle;

import javax.servlet.http.HttpServletRequest;

public class NotFoundController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        pagina = "pages/loader.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        request.setAttribute("pag", "404");
    }

    @Override
    public String getReturnPage() {
        return pagina;
    }

    @Override
    public ControllerInterface.ReturnType getReturnType() {
        return ControllerInterface.ReturnType.FORWARD;
    }

}
