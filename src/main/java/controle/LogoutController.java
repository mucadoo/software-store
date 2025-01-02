package controle;

import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class LogoutController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        pagina = "index.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        HttpSession session = request.getSession();
        SessionUtils.logout(session);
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
