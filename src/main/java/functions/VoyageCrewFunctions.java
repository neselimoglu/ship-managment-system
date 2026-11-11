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
}