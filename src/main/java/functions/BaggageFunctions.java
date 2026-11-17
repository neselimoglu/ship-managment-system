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

    public void unactivateBaggage(int id) {
        try {
            BaggageCRUD.unactivateBaggage(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateBaggage(int id) {
        try {
            BaggageCRUD.activateBaggage(id);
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

    public List<Baggage> getAllActiveBaggage() {
        try {
            return BaggageCRUD.getAllActiveBaggage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Baggage> getAllInactiveBaggage() {
        try {
            return BaggageCRUD.getAllInactiveBaggage();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Yolcuya ait bagajin gemi kurallarindaki agirlik limitini asip asmadigini kontrol eder.
    public boolean isBaggageOverweight(Baggage baggage, double weightLimit) {
        if (baggage == null || baggage.getWeightKg() == null) {
            System.out.println("Error: Baggage data is missing.");
            return false;
        }
        if (baggage.getWeightKg().doubleValue() > weightLimit) {
            System.out.println("Warning: Baggage is overweight. Current: " + baggage.getWeightKg() + ", Limit: " + weightLimit);
            return true;
        }
        return false;
    }
}