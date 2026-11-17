package functions;

import classes.Voyage;
import database.crud.VoyageCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageFunctions {
    public VoyageFunctions() {}

    public void addVoyage(Voyage obj) {
        try {
            VoyageCRUD.addVoyage(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVoyage(int id) {
        try {
            VoyageCRUD.deleteVoyage(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateVoyage(int id) {
        try {
            VoyageCRUD.unactivateVoyage(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateVoyage(int id) {
        try {
            VoyageCRUD.activateVoyage(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVoyage(Voyage obj) {
        try {
            VoyageCRUD.updateVoyage(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Voyage getVoyageById(int id) {
        try {
            return VoyageCRUD.getVoyageById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Voyage> getAllVoyage() {
        try {
            return VoyageCRUD.getAllVoyage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Voyage> getAllActiveVoyage() {
        try {
            return VoyageCRUD.getAllActiveVoyage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Voyage> getAllInactiveVoyage() {
        try {
            return VoyageCRUD.getAllInactiveVoyage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Guncel bilet satislarina gore seferin baslatilmaya hazir olup olmadigini tahmin eder.
    public boolean checkVoyageReadiness(Voyage voyage, int totalSoldTickets, int minRequiredCapacity) {
        if (voyage == null || !"Scheduled".equalsIgnoreCase(voyage.getStatus())) {
            System.out.println("Error: Voyage is not in 'Scheduled' status or missing.");
            return false;
        }
        if (totalSoldTickets < minRequiredCapacity) {
            System.out.println("Warning: Not enough tickets sold. Sold: " + totalSoldTickets + ", Min: " + minRequiredCapacity);
            return false;
        }
        System.out.println("Success: Voyage is ready to depart.");
        return true;
    }

    // Beklenen yeni satislarin geminin maksimum kapasitesini asip asmayacagini tahmin eder.
    public boolean predictOverbooking(int predictedNewSales, int currentSoldTickets, int maxCapacity) {
        int totalExpected = currentSoldTickets + predictedNewSales;
        if (totalExpected > maxCapacity) {
            System.out.println("Warning: Overbooking predicted! Expected: " + totalExpected + ", Max: " + maxCapacity);
            return true;
        }
        System.out.println("Success: Capacity is sufficient for expected sales.");
        return false;
    }
}