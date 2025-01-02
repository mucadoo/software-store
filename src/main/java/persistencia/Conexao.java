package persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexao implements ConexaoInterface {

    private final String host;
    private final int porta;
    private final String nomeBase;
    private final String usuario;
    private final String senha;
    private Connection connection = null;

    public Conexao(String host, int porta, String nomeBase, String usuario, String senha) {
        this.host = host;
        this.porta = porta;
        this.nomeBase = nomeBase;
        this.usuario = usuario;
        this.senha = senha;
    }

    @Override
    public Connection getConnection()  {
        if (connection == null) {
            String url = "jdbc:derby://" + host + ":" + porta + "/" + nomeBase;
            try {
                Class.forName("org.apache.derby.jdbc.ClientDriver");
                connection = DriverManager.getConnection(url, usuario, senha);
            } catch (ClassNotFoundException | SQLException ex) {
                Logger.getLogger(ClienteDao.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return connection;
    }
}
