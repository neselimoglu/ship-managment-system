package functions;

import classes.VoyageCrew;
import database.crud.VoyageCrewCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageCrewFunctions {
    public VoyageCrewFunctions() {}

    public void addVoyageCrew(VoyageCrew obj) {
        try {
            VoyageCrewCRUD.addVoyageCrew(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVoyageCrew(int id) {
        try {
            VoyageCrewCRUD.deleteVoyageCrew(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateVoyageCrew(int id) {
        try {
            VoyageCrewCRUD.unactivateVoyageCrew(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateVoyageCrew(int id) {
        try {
            VoyageCrewCRUD.activateVoyageCrew(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVoyageCrew(VoyageCrew obj) {
        try {
            VoyageCrewCRUD.updateVoyageCrew(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public VoyageCrew getVoyageCrewById(int id) {
        try {
            return VoyageCrewCRUD.getVoyageCrewById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<VoyageCrew> getAllVoyageCrew() {
        try {
            return VoyageCrewCRUD.getAllVoyageCrew();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageCrew> getAllActiveVoyageCrew() {
        try {
            return VoyageCrewCRUD.getAllActiveVoyageCrew();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageCrew> getAllInactiveVoyageCrew() {
        try {
            return VoyageCrewCRUD.getAllInactiveVoyageCrew();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Sefere atanan murettebat sayisinin, geminin guvenli kalkisi icin gereken asgari sayiyi karsilayip karsilamadigini denetler.
    public boolean validateCrewSufficiency(int assignedCrewCount, int minimumRequiredCrew) {
        if (minimumRequiredCrew <= 0) {
            System.out.println("Error: Minimum required crew must be greater than zero.");
            return false;
        }
        if (assignedCrewCount < minimumRequiredCrew) {
            System.out.println("Error: Insufficient crew! Assigned: " + assignedCrewCount + ", Required: " + minimumRequiredCrew);
            return false;
        }
        System.out.println("Success: Crew count is sufficient for the voyage.");
        return true;
    }
}