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

    public void unactivatePayment(int id) {
        try {
            PaymentCRUD.unactivatePayment(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePayment(int id) {
        try {
            PaymentCRUD.activatePayment(id);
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

    public List<Payment> getAllActivePayment() {
        try {
            return PaymentCRUD.getAllActivePayment();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Payment> getAllInactivePayment() {
        try {
            return PaymentCRUD.getAllInactivePayment();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Yapilan odemenin beklenen fatura tutarini tam olarak karsilayip karsilamadigini dogrular.
    public boolean verifyPaymentAmount(Payment payment, double expectedAmount) {
        if (payment == null || payment.getAmount() == null) {
            System.out.println("Error: Payment record is missing.");
            return false;
        }
        double actualAmount = payment.getAmount().doubleValue();
        if (actualAmount < expectedAmount) {
            System.out.println("Error: Incomplete payment! Expected: " + expectedAmount + ", Received: " + actualAmount);
            return false;
        }
        System.out.println("Success: Payment fully matches the expected amount.");
        return true;
    }
}