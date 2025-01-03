package persistence;

import entities.PaymentMethod;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class PaymentMethodDao implements PaymentMethodDaoInterface {

    private ConnectionInterface connection;
    private PreparedStatement listStatement;

    public PaymentMethodDao(ConnectionInterface connection)  {
        try {
            this.connection = connection;
            String sql;
            sql = "select * from payment_method";
            listStatement = connection.getConnection().prepareStatement(sql);
        } catch (SQLException ex) {
            Logger.getLogger(PaymentMethodDao.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public List<PaymentMethod> list()  {
        List<PaymentMethod> paymentMethods = new ArrayList<>();
        try {
            ResultSet result = listStatement.executeQuery();
            while (result.next()) {
                long id = result.getLong("id_payment_method");
                String name = result.getString("name");
                PaymentMethod paymentMethod = new PaymentMethod(id, name);
                paymentMethods.add(paymentMethod);
            }
        } catch (SQLException ex) {
            Logger.getLogger(PaymentMethodDao.class.getName()).log(Level.SEVERE, null, ex);
        }
        return paymentMethods;
    }

}
