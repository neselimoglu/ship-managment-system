package functions;

import classes.VoyageStop;
import database.crud.VoyageStopCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageStopFunctions {
    public VoyageStopFunctions() {}

    public void addVoyageStop(VoyageStop obj) {
        try {
            VoyageStopCRUD.addVoyageStop(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVoyageStop(int id) {
        try {
            VoyageStopCRUD.deleteVoyageStop(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateVoyageStop(int id) {
        try {
            VoyageStopCRUD.unactivateVoyageStop(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateVoyageStop(int id) {
        try {
            VoyageStopCRUD.activateVoyageStop(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVoyageStop(VoyageStop obj) {
        try {
            VoyageStopCRUD.updateVoyageStop(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public VoyageStop getVoyageStopById(int id) {
        try {
            return VoyageStopCRUD.getVoyageStopById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<VoyageStop> getAllVoyageStop() {
        try {
            return VoyageStopCRUD.getAllVoyageStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageStop> getAllActiveVoyageStop() {
        try {
            return VoyageStopCRUD.getAllActiveVoyageStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageStop> getAllInactiveVoyageStop() {
        try {
            return VoyageStopCRUD.getAllInactiveVoyageStop();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}