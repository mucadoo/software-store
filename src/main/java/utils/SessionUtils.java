package utils;

import javax.servlet.http.HttpSession;
import entidades.Usuario;
import persistencia.ConexaoInterface;
import persistencia.Conexao;
import persistencia.ClienteDao;
import persistencia.FormaPagamentoDao;
import persistencia.PedidoDao;
import persistencia.ProdutoDao;
import persistencia.UsuarioDao;

public class SessionUtils {

    public static ConexaoInterface getConexao(HttpSession session) {
        ConexaoInterface conexao;
        conexao = (ConexaoInterface) session.getAttribute("conexao");
        if (conexao == null) {
            conexao = new Conexao(System.getenv("DB_HOST"), Integer.parseInt(System.getenv("DB_PORT")), System.getenv("DB_NAME"), System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
            session.setAttribute("conexaoSessao", conexao);
        }
        return conexao;
    }

    public static UsuarioDao getUsuarioDao(ConexaoInterface conexao, HttpSession session) {
        UsuarioDao dao;
        dao = (UsuarioDao) session.getAttribute("usuarioDao");
        if (dao == null) {
            dao = new UsuarioDao(conexao);
            session.setAttribute("usuarioDao", dao);
        }
        return dao;
    }

    public static ProdutoDao getProdutoDao(ConexaoInterface conexao, HttpSession session) {
        ProdutoDao dao;
        dao = (ProdutoDao) session.getAttribute("produtoDao");
        if (dao == null) {
            dao = new ProdutoDao(conexao);
            session.setAttribute("produtoDao", dao);
        }
        return dao;
    }

    public static ClienteDao getClienteDao(ConexaoInterface conexao, HttpSession session) {
        ClienteDao dao;
        dao = (ClienteDao) session.getAttribute("clienteDao");
        if (dao == null) {
            dao = new ClienteDao(conexao);
            session.setAttribute("clienteDao", dao);
        }
        return dao;
    }

    public static void login(Usuario u, HttpSession session) {
        session.setAttribute("usuario", u);
    }

    public static void logout(HttpSession session) {
        session.invalidate();
    }

    public static boolean logged(HttpSession session) {
        return session.getAttribute("usuario") != null;
    }

    public static PedidoDao getPedidoDao(ConexaoInterface conexao, HttpSession session) {
        PedidoDao dao;
        dao = (PedidoDao) session.getAttribute("pedidoDao");
        if (dao == null) {
            dao = new PedidoDao(conexao);
            session.setAttribute("pedidoDao", dao);
        }
        return dao;
    }

    public static FormaPagamentoDao getFormaPagtoDao(ConexaoInterface conexao, HttpSession session) {
        FormaPagamentoDao dao;
        dao = (FormaPagamentoDao) session.getAttribute("formaPagtoDao");
        if (dao == null) {
            dao = new FormaPagamentoDao(conexao);
            session.setAttribute("formaPagtoDao", dao);
        }
        return dao;
    }

}
