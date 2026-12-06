package functions;

import classes.PaymentMethod;
import database.crud.PaymentMethodCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentMethodFunctions {
    public PaymentMethodFunctions() {}

    public void addPaymentMethod(PaymentMethod obj) throws SQLException {
        PaymentMethodCRUD.addPaymentMethod(obj);
    }

    public void deletePaymentMethod(int id) throws SQLException {
        PaymentMethodCRUD.deletePaymentMethod(id);
    }

    public void unactivatePaymentMethod(int id) throws SQLException {
        PaymentMethodCRUD.unactivatePaymentMethod(id);
    }

    public void activatePaymentMethod(int id) throws SQLException {
        PaymentMethodCRUD.activatePaymentMethod(id);
    }

    public void updatePaymentMethod(PaymentMethod obj) throws SQLException {
        PaymentMethodCRUD.updatePaymentMethod(obj);
    }

    public PaymentMethod getPaymentMethodById(int id) throws SQLException {
        return PaymentMethodCRUD.getPaymentMethodById(id);
    }

    public List<PaymentMethod> getAllPaymentMethod() throws SQLException {
        return PaymentMethodCRUD.getAllPaymentMethod();
    }

    public List<PaymentMethod> getAllActivePaymentMethod() throws SQLException {
        return PaymentMethodCRUD.getAllActivePaymentMethod();
    }

    public List<PaymentMethod> getAllInactivePaymentMethod() throws SQLException {
        return PaymentMethodCRUD.getAllInactivePaymentMethod();
    }
}