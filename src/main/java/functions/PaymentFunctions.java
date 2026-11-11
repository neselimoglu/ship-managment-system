package functions;

import classes.Payment;
import database.crud.PaymentCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentFunctions {
    public PaymentFunctions() {}

    public void addPayment(Payment obj) {
        try {
            PaymentCRUD.addPayment(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePayment(int id) {
        try {
            PaymentCRUD.deletePayment(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePayment(Payment obj) {
        try {
            PaymentCRUD.updatePayment(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Payment getPaymentById(int id) {
        try {
            return PaymentCRUD.getPaymentById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Payment> getAllPayment() {
        try {
            return PaymentCRUD.getAllPayment();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}