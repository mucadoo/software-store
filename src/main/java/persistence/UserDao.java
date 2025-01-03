package persistence;

import entities.User;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class UserDao implements UserDaoInterface {

    private ConnectionInterface connection;
    private PreparedStatement loginStatement;

    public UserDao(ConnectionInterface connection) {
        try {
            this.connection = connection;
            String sql;
            sql = "select * from \"USER\" where (username=? or email=?) and password=?";
            loginStatement = connection.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(UserDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public User login(String username, String password) {
        User user = null;
        try {
            loginStatement.setString(1, username);
            loginStatement.setString(2, username);
            loginStatement.setString(3, password);
            ResultSet result = loginStatement.executeQuery();
            if (result.next()) {
                long id = result.getLong("user_id");
                String name = result.getString("name");
                String email = result.getString("email");
                user = new User(id, name, email, username, "");
            }
        } catch (SQLException ex) {
            Logger.getLogger(UserDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return user;
    }

}
