package functions;

import classes.Region;
import database.crud.RegionCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegionFunctions {
    public RegionFunctions() {}

    public  void addRegion(Region obj) {
        try {
            RegionCRUD.addRegion(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteRegion(int id) {
        try {
            RegionCRUD.deleteRegion(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateRegion(int id) {
        try {
            RegionCRUD.unactivateRegion(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateRegion(int id) {
        try {
            RegionCRUD.activateRegion(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateRegion(Region obj) {
        try {
            RegionCRUD.updateRegion(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Region getRegionById(int id) {
        try {
            return RegionCRUD.getRegionById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Region> getAllRegion() {
        try {
            return RegionCRUD.getAllRegion();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Region> getAllActiveRegion() {
        try {
            return RegionCRUD.getAllActiveRegion();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Region> getAllInactiveRegion() {
        try {
            return RegionCRUD.getAllInactiveRegion();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}