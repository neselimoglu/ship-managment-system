package functions;

import classes.VoyageType;
import database.crud.VoyageTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageTypeFunctions {
    public VoyageTypeFunctions() {}

    public void addVoyageType(VoyageType obj) {
        try {
            VoyageTypeCRUD.addVoyageType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVoyageType(int id) {
        try {
            VoyageTypeCRUD.deleteVoyageType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateVoyageType(int id) {
        try {
            VoyageTypeCRUD.unactivateVoyageType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateVoyageType(int id) {
        try {
            VoyageTypeCRUD.activateVoyageType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVoyageType(VoyageType obj) {
        try {
            VoyageTypeCRUD.updateVoyageType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public VoyageType getVoyageTypeById(int id) {
        try {
            return VoyageTypeCRUD.getVoyageTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<VoyageType> getAllVoyageType() {
        try {
            return VoyageTypeCRUD.getAllVoyageType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageType> getAllActiveVoyageType() {
        try {
            return VoyageTypeCRUD.getAllActiveVoyageType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageType> getAllInactiveVoyageType() {
        try {
            return VoyageTypeCRUD.getAllInactiveVoyageType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}