package controle;

import entidades.Cliente;
import entidades.Produto;
import entidades.ItemPedido;
import entidades.Pedido;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.PedidoDao;
import utils.SessionUtils;

public class AddOrderController implements ControllerInterface {

    private String pagina;
    private Pedido pedido;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        List<ItemPedido> lista = new ArrayList<>();
        Long idCli = Long.parseLong(request.getParameter("cmbCli"));
        String itensStr = request.getParameter("itens");
        String[] itens = itensStr.split("_");
        for (String item : itens) {
            Long idProd = Long.parseLong(item.split("-")[0]);
            Integer qtde = Integer.parseInt(item.split("-")[1]);
            ItemPedido i = new ItemPedido(qtde, new Produto(idProd, null, null, null, null));
            lista.add(i);
        }
        pedido = new Pedido(null, lista, null, null, new Cliente(idCli, null, null, null, null), null, null, null);
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            PedidoDao dao = SessionUtils.getPedidoDao(conexao, session);
            dao.inserir(pedido);
        } catch (Exception ex) {
            Logger.getLogger(AddOrderController.class.getName()).log(Level.SEVERE, null, ex);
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
