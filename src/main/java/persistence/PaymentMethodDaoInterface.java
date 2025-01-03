package persistence;

import entities.PaymentMethod;
import java.util.List;

interface PaymentMethodDaoInterface {

    public List<PaymentMethod> list();
}
