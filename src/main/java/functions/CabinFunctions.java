package functions;

import classes.Cabin;
import database.crud.CabinCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CabinFunctions {
    public CabinFunctions() {}

    public void addCabin(Cabin obj) throws SQLException {
        CabinCRUD.addCabin(obj);
    }

    public void deleteCabin(int id) throws SQLException {
        CabinCRUD.deleteCabin(id);
    }

    public void unactivateCabin(int id) throws SQLException {
        CabinCRUD.unactivateCabin(id);
    }

    public void activateCabin(int id) throws SQLException {
        CabinCRUD.activateCabin(id);
    }

    public void updateCabin(Cabin obj) throws SQLException {
        CabinCRUD.updateCabin(obj);
    }

    public Cabin getCabinById(int id) throws SQLException {
        return CabinCRUD.getCabinById(id);
    }

    public List<Cabin> getAllCabin() throws SQLException {
        return CabinCRUD.getAllCabin();
    }

    public List<Cabin> getAllActiveCabin() throws SQLException {
        return CabinCRUD.getAllActiveCabin();
    }

    public List<Cabin> getAllInactiveCabin() throws SQLException {
        return CabinCRUD.getAllInactiveCabin();
    }
}