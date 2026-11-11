package functions;

import classes.Baggage;
import database.crud.BaggageCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BaggageFunctions {
    public BaggageFunctions() {}

    public void addBaggage(Baggage obj) {
        try {
            BaggageCRUD.addBaggage(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteBaggage(int id) {
        try {
            BaggageCRUD.deleteBaggage(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateBaggage(Baggage obj) {
        try {
            BaggageCRUD.updateBaggage(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Baggage getBaggageById(int id) {
        try {
            return BaggageCRUD.getBaggageById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Baggage> getAllBaggage() {
        try {
            return BaggageCRUD.getAllBaggage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}