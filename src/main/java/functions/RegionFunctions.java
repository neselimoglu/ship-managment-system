package functions;

import classes.Region;
import database.crud.RegionCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegionFunctions {
    public RegionFunctions() {}

    public  void addRegion(Region obj) throws SQLException {
        RegionCRUD.addRegion(obj);
    }

    public void deleteRegion(int id) throws SQLException {
        RegionCRUD.deleteRegion(id);
    }

    public void unactivateRegion(int id) throws SQLException {
        RegionCRUD.unactivateRegion(id);
    }

    public void activateRegion(int id) throws SQLException {
        RegionCRUD.activateRegion(id);
    }

    public void updateRegion(Region obj) throws SQLException {
        RegionCRUD.updateRegion(obj);
    }

    public Region getRegionById(int id) throws SQLException {
        return RegionCRUD.getRegionById(id);
    }

    public List<Region> getAllRegion() throws SQLException {
        return RegionCRUD.getAllRegion();
    }

    public List<Region> getAllActiveRegion() throws SQLException {
        return RegionCRUD.getAllActiveRegion();
    }

    public List<Region> getAllInactiveRegion() throws SQLException {
        return RegionCRUD.getAllInactiveRegion();
    }
}