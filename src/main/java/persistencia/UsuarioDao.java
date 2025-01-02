package persistencia;

import entidades.Usuario;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UsuarioDao implements UsuarioDaoInterface {

    private ConexaoInterface conexao;
    private PreparedStatement loginStatement;

    public UsuarioDao(ConexaoInterface conexao) {
        try {
            this.conexao = conexao;
            String sql;
            sql = "select * from usuario where (login=? or email=?) and senha=?";
            loginStatement = conexao.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public Usuario login(String login, String senha) {
        Usuario usuario = null;
        try {
            loginStatement.setString(1, login);
            loginStatement.setString(2, login);
            loginStatement.setString(3, senha);
            ResultSet result = loginStatement.executeQuery();
            if (result.next()) {
                long id = result.getLong("id_usuario");
                String nome = result.getString("nome");
                String email = result.getString("email");
                usuario = new Usuario(id, nome, email, login, "");
            }
        } catch (SQLException ex) {
            Logger.getLogger(UsuarioDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return usuario;
    }

}
