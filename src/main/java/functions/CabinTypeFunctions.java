package functions;

import classes.CabinType;
import database.crud.CabinTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CabinTypeFunctions {
    public CabinTypeFunctions() {}

    public void addCabinType(CabinType obj) {
        try {
            CabinTypeCRUD.addCabinType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCabinType(int id) {
        try {
            CabinTypeCRUD.deleteCabinType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCabinType(int id) {
        try {
            CabinTypeCRUD.unactivateCabinType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCabinType(int id) {
        try {
            CabinTypeCRUD.activateCabinType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCabinType(CabinType obj) {
        try {
            CabinTypeCRUD.updateCabinType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public CabinType getCabinTypeById(int id) {
        try {
            return CabinTypeCRUD.getCabinTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<CabinType> getAllCabinType() {
        try {
            return CabinTypeCRUD.getAllCabinType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<CabinType> getAllActiveCabinType() {
        try {
            return CabinTypeCRUD.getAllActiveCabinType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<CabinType> getAllInactiveCabinType() {
        try {
            return CabinTypeCRUD.getAllInactiveCabinType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}