package persistence;

import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Connection implements ConnectionInterface {

    private final String host;
    private final int port;
    private final String databaseName;
    private final String username;
    private final String password;
    private java.sql.Connection connection = null;

    public Connection(String host, int port, String databaseName, String username, String password) {
        this.host = host;
        this.port = port;
        this.databaseName = databaseName;
        this.username = username;
        this.password = password;
    }

    @Override
    public java.sql.Connection getConnection() {
        if (connection == null) {
            String url = "jdbc:derby://" + host + ":" + port + "/" + databaseName;
            try {
                Class.forName("org.apache.derby.jdbc.ClientDriver");
                connection = DriverManager.getConnection(url, username, password);
            } catch (ClassNotFoundException | SQLException ex) {
                Logger.getLogger(CustomerDao.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        return connection;
    }
}
