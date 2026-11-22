package functions;

import classes.CabinType;
import database.crud.CabinTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CabinTypeFunctions {
    public CabinTypeFunctions() {}

    public void addCabinType(CabinType obj) throws SQLException {
        CabinTypeCRUD.addCabinType(obj);
    }

    public void deleteCabinType(int id) throws SQLException {
        CabinTypeCRUD.deleteCabinType(id);
    }

    public void unactivateCabinType(int id) throws SQLException {
        CabinTypeCRUD.unactivateCabinType(id);
    }

    public void activateCabinType(int id) throws SQLException {
        CabinTypeCRUD.activateCabinType(id);
    }

    public void updateCabinType(CabinType obj) throws SQLException {
        CabinTypeCRUD.updateCabinType(obj);
    }

    public CabinType getCabinTypeById(int id) throws SQLException {
        return CabinTypeCRUD.getCabinTypeById(id);
    }

    public List<CabinType> getAllCabinType() throws SQLException {
        return CabinTypeCRUD.getAllCabinType();
    }

    public List<CabinType> getAllActiveCabinType() throws SQLException {
        return CabinTypeCRUD.getAllActiveCabinType();
    }

    public List<CabinType> getAllInactiveCabinType() throws SQLException {
        return CabinTypeCRUD.getAllInactiveCabinType();
    }
}