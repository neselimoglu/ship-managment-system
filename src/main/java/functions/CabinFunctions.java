package functions;

import classes.Cabin;
import database.crud.CabinCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CabinFunctions {
    public CabinFunctions() {}

    public void addCabin(Cabin obj) {
        try {
            CabinCRUD.addCabin(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCabin(int id) {
        try {
            CabinCRUD.deleteCabin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCabin(int id) {
        try {
            CabinCRUD.unactivateCabin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCabin(int id) {
        try {
            CabinCRUD.activateCabin(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCabin(Cabin obj) {
        try {
            CabinCRUD.updateCabin(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Cabin getCabinById(int id) {
        try {
            return CabinCRUD.getCabinById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Cabin> getAllCabin() {
        try {
            return CabinCRUD.getAllCabin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Cabin> getAllActiveCabin() {
        try {
            return CabinCRUD.getAllActiveCabin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Cabin> getAllInactiveCabin() {
        try {
            return CabinCRUD.getAllInactiveCabin();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}