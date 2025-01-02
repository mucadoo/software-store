package controle;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.ProdutoDaoInterface;
import utils.SessionUtils;

public class DelProductController implements ControllerInterface {

    private long id;
    private String pagina;
    private HttpServletRequest request;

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
            dao.delete(id);
        } catch (Exception ex) {
            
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
