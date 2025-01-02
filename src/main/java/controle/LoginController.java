package controle;

import entidades.Usuario;
import persistencia.ConexaoInterface;

import persistencia.UsuarioDaoInterface;
import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

public class LoginController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;
    private String login;
    private String senha;

    @Override
    public void init(HttpServletRequest request) {
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            UsuarioDaoInterface dao = SessionUtils.getUsuarioDao(conexao, session);
            login = request.getParameter("username");
            senha = request.getParameter("password");
            Usuario usuario = dao.login(login, senha);
            SessionUtils.login(usuario, session);
            request.setAttribute("response", usuario != null);
        } catch (Exception ex) {
            request.setAttribute("response", ex.toString());
        }
    }

    @Override
    public String getReturnPage() {
        return pagina;
    }

    @Override
    public ReturnType getReturnType() {
        return ReturnType.FORWARD;
    }

}
