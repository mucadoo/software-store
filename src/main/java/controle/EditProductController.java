package controle;

import entidades.Estoque;
import entidades.Produto;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.ProdutoDaoInterface;
import utils.FormatUtils;
import utils.SessionUtils;

public class EditProductController implements ControllerInterface {

    private String pagina;
    private Produto produto;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        try {
            Long id = Long.parseLong(request.getParameter("id"));
            String nome = request.getParameter("nome");
            String desc = request.getParameter("desc");
            BigDecimal preco = FormatUtils.strToBig(request.getParameter("preco"));
            Integer qtde = Integer.parseInt(request.getParameter("qtde"));
            produto = new Produto(id, nome, desc, preco, new Estoque(qtde, null));
            pagina = "pages/response.jsp";
            this.request = request;
        } catch (ParseException ex) {
            Logger.getLogger(EditProductController.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            ProdutoDaoInterface dao = SessionUtils.getProdutoDao(conexao, session);
            dao.update(produto);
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
