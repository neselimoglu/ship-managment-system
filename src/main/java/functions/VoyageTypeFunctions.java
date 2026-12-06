package functions;

import classes.VoyageType;
import database.crud.VoyageTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageTypeFunctions {
    public VoyageTypeFunctions() {}

    public void addVoyageType(VoyageType obj) throws SQLException {
        VoyageTypeCRUD.addVoyageType(obj);
    }

    public void deleteVoyageType(int id) throws SQLException {
        VoyageTypeCRUD.deleteVoyageType(id);
    }

    public void unactivateVoyageType(int id) throws SQLException {
        VoyageTypeCRUD.unactivateVoyageType(id);
    }

    public void activateVoyageType(int id) throws SQLException {
        VoyageTypeCRUD.activateVoyageType(id);
    }

    public void updateVoyageType(VoyageType obj) throws SQLException {
        VoyageTypeCRUD.updateVoyageType(obj);
    }

    public VoyageType getVoyageTypeById(int id) throws SQLException {
        return VoyageTypeCRUD.getVoyageTypeById(id);
    }

    public List<VoyageType> getAllVoyageType() throws SQLException {
        return VoyageTypeCRUD.getAllVoyageType();
    }

    public List<VoyageType> getAllActiveVoyageType() throws SQLException {
        return VoyageTypeCRUD.getAllActiveVoyageType();
    }

    public List<VoyageType> getAllInactiveVoyageType() throws SQLException {
        return VoyageTypeCRUD.getAllInactiveVoyageType();
    }
}