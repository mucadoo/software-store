package controle;

import entidades.Cliente;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.ClienteDaoInterface;
import utils.SessionUtils;

public class SearchClientController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;
    private long id;

    @Override
    public void init(HttpServletRequest request) {
        id = Long.parseLong(request.getParameter("id"));
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            ClienteDaoInterface dao = SessionUtils.getClienteDao(conexao, session);
            Cliente cliente = dao.buscar(id);
            request.setAttribute("response", cliente.toJson());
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
