package controle;

import entidades.FormaPagamento;
import entidades.Pedido;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.PedidoDao;
import utils.SessionUtils;

public class FinalOrderController implements ControllerInterface {

    private String pagina;
    private Pedido pedido;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        Long idPedido = Long.parseLong(request.getParameter("id"));
        Long idForma = Long.parseLong(request.getParameter("cmbPagto"));
        pedido = new Pedido(idPedido, null, null, null, null, new FormaPagamento(idForma, null), null, null);
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            PedidoDao dao = SessionUtils.getPedidoDao(conexao, session);
            dao.updateFin(pedido);
        } catch (Exception ex) {
            Logger.getLogger(FinalOrderController.class.getName()).log(Level.SEVERE, null, ex);
        }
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
