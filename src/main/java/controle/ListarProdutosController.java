package controle;

import entidades.Produto;
;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import persistencia.ConexaoInterface;

import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ProdutoDao;



public class ListarProdutosController implements ControllerInterface {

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
            ProdutoDao dao = SessionUtils.getProdutoDao(conexao, session);
            List<Produto> lista = dao.listar();
            request.setAttribute("pag", "products");
            request.setAttribute("context", "admin");
            request.setAttribute("lista", lista);
        } catch (Exception ex) {
            Logger.getLogger(ListarProdutosController.class.getName()).log(Level.SEVERE, null, ex);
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
