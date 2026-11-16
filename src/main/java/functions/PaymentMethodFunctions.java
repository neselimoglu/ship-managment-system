package functions;

import classes.PaymentMethod;
import database.crud.PaymentMethodCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentMethodFunctions {
    public PaymentMethodFunctions() {}

    public void addPaymentMethod(PaymentMethod obj) {
        try {
            PaymentMethodCRUD.addPaymentMethod(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePaymentMethod(int id) {
        try {
            PaymentMethodCRUD.deletePaymentMethod(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePaymentMethod(int id) {
        try {
            PaymentMethodCRUD.unactivatePaymentMethod(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePaymentMethod(int id) {
        try {
            PaymentMethodCRUD.activatePaymentMethod(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePaymentMethod(PaymentMethod obj) {
        try {
            PaymentMethodCRUD.updatePaymentMethod(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PaymentMethod getPaymentMethodById(int id) {
        try {
            return PaymentMethodCRUD.getPaymentMethodById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PaymentMethod> getAllPaymentMethod() {
        try {
            return PaymentMethodCRUD.getAllPaymentMethod();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PaymentMethod> getAllActivePaymentMethod() {
        try {
            return PaymentMethodCRUD.getAllActivePaymentMethod();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PaymentMethod> getAllInactivePaymentMethod() {
        try {
            return PaymentMethodCRUD.getAllInactivePaymentMethod();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}