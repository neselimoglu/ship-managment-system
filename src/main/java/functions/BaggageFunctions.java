package functions;

import classes.Baggage;
import database.crud.BaggageCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BaggageFunctions {
    public BaggageFunctions() {}

    public void addBaggage(Baggage obj) throws SQLException {
        BaggageCRUD.addBaggage(obj);
    }

    public void deleteBaggage(int id) throws SQLException {
        BaggageCRUD.deleteBaggage(id);
    }

    public void unactivateBaggage(int id) throws SQLException {
        BaggageCRUD.unactivateBaggage(id);
    }

    public void activateBaggage(int id) throws SQLException {
        BaggageCRUD.activateBaggage(id);
    }

    public void updateBaggage(Baggage obj) throws SQLException {
        BaggageCRUD.updateBaggage(obj);
    }

    public Baggage getBaggageById(int id) throws SQLException {
        return BaggageCRUD.getBaggageById(id);
    }

    public List<Baggage> getAllBaggage() throws SQLException {
        return BaggageCRUD.getAllBaggage();
    }

    public List<Baggage> getAllActiveBaggage() throws SQLException {
        return BaggageCRUD.getAllActiveBaggage();
    }

    public List<Baggage> getAllInactiveBaggage() throws SQLException {
        return BaggageCRUD.getAllInactiveBaggage();
    }
    // Yolcuya ait bagajin gemi kurallarindaki agirlik limitini asip asmadigini kontrol eder.
}