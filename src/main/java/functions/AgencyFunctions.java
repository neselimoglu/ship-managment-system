package functions;

import classes.Agency;
import database.crud.AgencyCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgencyFunctions {
    public AgencyFunctions() {}

    public void addAgency(Agency obj) {
        try {
            AgencyCRUD.addAgency(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAgency(int id) {
        try {
            AgencyCRUD.deleteAgency(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateAgency(int id) {
        try {
            AgencyCRUD.unactivateAgency(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateAgency(int id) {
        try {
            AgencyCRUD.activateAgency(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAgency(Agency obj) {
        try {
            AgencyCRUD.updateAgency(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Agency getAgencyById(int id) {
        try {
            return AgencyCRUD.getAgencyById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Agency> getAllAgency() {
        try {
            return AgencyCRUD.getAllAgency();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Agency> getAllActiveAgency() {
        try {
            return AgencyCRUD.getAllActiveAgency();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Agency> getAllInactiveAgency() {
        try {
            return AgencyCRUD.getAllInactiveAgency();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Acentenin sattigi bilet uzerinden yuzdelik oranla ne kadar komisyon kazanacagini hesaplar.
    public double calculateAgencyCommission(Agency agency, double ticketPrice) {
        if (agency == null || agency.getCommissionRate() == null) {
            System.out.println("Error: Agency or commission rate data is missing.");
            return 0.0;
        }
        if (ticketPrice <= 0) {
            System.out.println("Error: Invalid ticket price.");
            return 0.0;
        }
        double commissionPercentage = agency.getCommissionRate().doubleValue();
        double earnedCommission = ticketPrice * (commissionPercentage / 100);
        
        System.out.println("Success: Agency commission calculated: " + earnedCommission);
        return earnedCommission;
    }
}