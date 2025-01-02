package controle;

import javax.servlet.http.HttpServletRequest;

public class RedirController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        pagina = "index.jsp";
        this.request = request;
    }

    @Override
    public void execute() {

    }

    @Override
    public String getReturnPage() {
        return pagina;
    }

    @Override
    public ReturnType getReturnType() {
        return ReturnType.REDIRECT;
    }

}
