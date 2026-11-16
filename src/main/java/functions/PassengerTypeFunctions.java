package functions;

import classes.PassengerType;
import database.crud.PassengerTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PassengerTypeFunctions {
    public PassengerTypeFunctions() {}

    public void addPassengerType(PassengerType obj) {
        try {
            PassengerTypeCRUD.addPassengerType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletePassengerType(int id) {
        try {
            PassengerTypeCRUD.deletePassengerType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivatePassengerType(int id) {
        try {
            PassengerTypeCRUD.unactivatePassengerType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activatePassengerType(int id) {
        try {
            PassengerTypeCRUD.activatePassengerType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updatePassengerType(PassengerType obj) {
        try {
            PassengerTypeCRUD.updatePassengerType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public PassengerType getPassengerTypeById(int id) {
        try {
            return PassengerTypeCRUD.getPassengerTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<PassengerType> getAllPassengerType() {
        try {
            return PassengerTypeCRUD.getAllPassengerType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PassengerType> getAllActivePassengerType() {
        try {
            return PassengerTypeCRUD.getAllActivePassengerType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<PassengerType> getAllInactivePassengerType() {
        try {
            return PassengerTypeCRUD.getAllInactivePassengerType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Yolcu tipine gore bilet fiyati uzerinden yapilacak indirimi hesaplar.
    public double calculateDiscount(PassengerType pType, double baseTicketPrice) {
        if (pType == null || baseTicketPrice <= 0) {
            System.out.println("Error: Invalid passenger type or base price.");
            return baseTicketPrice;
        }
        if (pType.getDiscountRate() == null || pType.getDiscountRate().doubleValue() < 0) {
            System.out.println("Warning: Invalid discount rate, defaulting to no discount.");
            return baseTicketPrice;
        }
        double discountAmount = baseTicketPrice * (pType.getDiscountRate().doubleValue() / 100);
        double finalPrice = baseTicketPrice - discountAmount;
        System.out.println("Success: Discount applied. Final price: " + finalPrice);
        return finalPrice;
    }
}