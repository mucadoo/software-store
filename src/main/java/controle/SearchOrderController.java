package controle;

import entidades.Pedido;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;
import persistencia.PedidoDao;
import utils.SessionUtils;

public class SearchOrderController implements ControllerInterface {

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
            PedidoDao dao = SessionUtils.getPedidoDao(conexao, session);
            Pedido p = dao.buscar(id);
            request.setAttribute("response", p.toJson());
        } catch (Exception ex) {
            Logger.getLogger(SearchOrderController.class.getName()).log(Level.SEVERE, null, ex);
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
