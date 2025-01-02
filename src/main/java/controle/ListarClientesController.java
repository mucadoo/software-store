package controle;

import entidades.Cliente;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ClienteDao;
import persistencia.ConexaoInterface;

import utils.SessionUtils;

public class ListarClientesController implements ControllerInterface {

    private String pagina;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        pagina = "pages/loader.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            ClienteDao dao = SessionUtils.getClienteDao(conexao, session);
            List<Cliente> lista = dao.listar();
            request.setAttribute("pag", "clients");
            request.setAttribute("context", "admin");
            request.setAttribute("lista", lista);
        } catch (Exception ex) {
            Logger.getLogger(ListarClientesController.class.getName()).log(Level.SEVERE, null, ex);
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
