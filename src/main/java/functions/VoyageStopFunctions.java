package functions;

import classes.VoyageStop;
import database.crud.VoyageStopCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageStopFunctions {
    public VoyageStopFunctions() {}

    public void addVoyageStop(VoyageStop obj) throws SQLException {
        VoyageStopCRUD.addVoyageStop(obj);
    }

    public void deleteVoyageStop(int id) throws SQLException {
        VoyageStopCRUD.deleteVoyageStop(id);
    }

    public void unactivateVoyageStop(int id) throws SQLException {
        VoyageStopCRUD.unactivateVoyageStop(id);
    }

    public void activateVoyageStop(int id) throws SQLException {
        VoyageStopCRUD.activateVoyageStop(id);
    }

    public void updateVoyageStop(VoyageStop obj) throws SQLException {
        VoyageStopCRUD.updateVoyageStop(obj);
    }

    public VoyageStop getVoyageStopById(int id) throws SQLException {
        return VoyageStopCRUD.getVoyageStopById(id);
    }

    public List<VoyageStop> getAllVoyageStop() throws SQLException {
        return VoyageStopCRUD.getAllVoyageStop();
    }

    public List<VoyageStop> getAllActiveVoyageStop() throws SQLException {
        return VoyageStopCRUD.getAllActiveVoyageStop();
    }

    public List<VoyageStop> getAllInactiveVoyageStop() throws SQLException {
        return VoyageStopCRUD.getAllInactiveVoyageStop();
    }
}