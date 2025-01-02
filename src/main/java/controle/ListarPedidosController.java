package controle;

import entidades.Cliente;
import entidades.FormaPagamento;
import entidades.Pedido;
import entidades.Produto;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ClienteDao;
import persistencia.ConexaoInterface;

import persistencia.FormaPagamentoDao;
import persistencia.PedidoDao;
import persistencia.ProdutoDao;
import utils.SessionUtils;

public class ListarPedidosController implements ControllerInterface {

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
            ClienteDao cliDao = SessionUtils.getClienteDao(conexao, session);
            ProdutoDao prodDao = SessionUtils.getProdutoDao(conexao, session);
            FormaPagamentoDao pagtoDao = SessionUtils.getFormaPagtoDao(conexao, session);
            PedidoDao dao = SessionUtils.getPedidoDao(conexao, session);
            List<Cliente> listaCli = cliDao.listar();
            List<Produto> listaProd = prodDao.listar();
            List<Pedido> listaPendentes = dao.listarPendentes();
            List<Pedido> listaFinal = dao.listarFinalizados();
            List<FormaPagamento> listaFormaPagtos = pagtoDao.listar();
            request.setAttribute("pag", "orders");
            request.setAttribute("context", "admin");
            request.setAttribute("listaCli", listaCli);
            request.setAttribute("listaProd", listaProd);
            request.setAttribute("listaPagtos", listaFormaPagtos);
            request.setAttribute("listaPendentes", listaPendentes);
            request.setAttribute("listaFinal", listaFinal);
        } catch (Exception ex) {
            Logger.getLogger(ListarPedidosController.class.getName()).log(Level.SEVERE, null, ex);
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
