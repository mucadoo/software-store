package controle;

import entidades.Cliente;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ClienteDaoInterface;
import persistencia.ConexaoInterface;
import utils.SessionUtils;

public class AddClientController implements ControllerInterface {

    private String pagina;
    private Cliente cliente;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        String nome = request.getParameter("nome");
        String tel = request.getParameter("tel");
        String email = request.getParameter("email");
        String cpf_cnpj = request.getParameter("cpf_cnpj");
        cliente = new Cliente(new Long(0), nome, tel, email, cpf_cnpj);
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        HttpSession session = request.getSession();
        ConexaoInterface conexao = SessionUtils.getConexao(session);
        ClienteDaoInterface dao = SessionUtils.getClienteDao(conexao, session);
        dao.inserir(cliente);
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
