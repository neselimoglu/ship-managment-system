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
}