package controle;

import entidades.Produto;
import persistencia.ConexaoInterface;

import utils.SessionUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ProdutoDaoInterface;

public class SearchProductController implements ControllerInterface {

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
            ProdutoDaoInterface dao = SessionUtils.getProdutoDao(conexao, session);
            Produto produto = dao.buscar(id);
            request.setAttribute("response", produto.toJson());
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
