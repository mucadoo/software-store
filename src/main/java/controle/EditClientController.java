package controle;

import entidades.Cliente;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import persistencia.ConexaoInterface;

import persistencia.ClienteDaoInterface;
import utils.SessionUtils;

public class EditClientController implements ControllerInterface {

    private String pagina;
    private Cliente cliente;
    private HttpServletRequest request;

    @Override
    public void init(HttpServletRequest request) {
        Long id = Long.parseLong(request.getParameter("id"));
        String nome = request.getParameter("nome");
        String tel = request.getParameter("tel");
        String email = request.getParameter("email");
        String cpf_cnpj = request.getParameter("cpf_cnpj");
        cliente = new Cliente(id, nome, tel, email, cpf_cnpj);
        pagina = "pages/response.jsp";
        this.request = request;
    }

    @Override
    public void execute() {
        try {
            HttpSession session = request.getSession();
            ConexaoInterface conexao = SessionUtils.getConexao(session);
            ClienteDaoInterface dao = SessionUtils.getClienteDao(conexao, session);
            dao.update(cliente);
        } catch (Exception ex) {
            Logger.getLogger(EditClientController.class.getName()).log(Level.SEVERE, null, ex);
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
