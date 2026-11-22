package functions;

import classes.Payment;
import database.crud.PaymentCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PaymentFunctions {
    public PaymentFunctions() {}

    public void addPayment(Payment obj) throws SQLException {
        PaymentCRUD.addPayment(obj);
    }

    public void deletePayment(int id) throws SQLException {
        PaymentCRUD.deletePayment(id);
    }

    public void unactivatePayment(int id) throws SQLException {
        PaymentCRUD.unactivatePayment(id);
    }

    public void activatePayment(int id) throws SQLException {
        PaymentCRUD.activatePayment(id);
    }

    public void updatePayment(Payment obj) throws SQLException {
        PaymentCRUD.updatePayment(obj);
    }

    public Payment getPaymentById(int id) throws SQLException {
        return PaymentCRUD.getPaymentById(id);
    }

    public List<Payment> getAllPayment() throws SQLException {
        return PaymentCRUD.getAllPayment();
    }

    public List<Payment> getAllActivePayment() throws SQLException {
        return PaymentCRUD.getAllActivePayment();
    }

    public List<Payment> getAllInactivePayment() throws SQLException {
        return PaymentCRUD.getAllInactivePayment();
    }

    // Yapilan odemenin beklenen fatura tutarini tam olarak karsilayip karsilamadigini dogrular.
    public boolean verifyPaymentAmount(Payment payment, double expectedAmount) {
        return payment != null && payment.getAmount() != null
                && Math.abs(payment.getAmount().doubleValue() - expectedAmount) < 0.01;
    }
}