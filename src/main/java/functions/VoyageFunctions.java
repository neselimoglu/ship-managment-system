package functions;

import classes.Voyage;
import database.crud.VoyageCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageFunctions {
    public VoyageFunctions() {}

    public void addVoyage(Voyage obj) throws SQLException {
        VoyageCRUD.addVoyage(obj);
    }

    public void deleteVoyage(int id) throws SQLException {
        VoyageCRUD.deleteVoyage(id);
    }

    public void unactivateVoyage(int id) throws SQLException {
        VoyageCRUD.unactivateVoyage(id);
    }

    public void activateVoyage(int id) throws SQLException {
        VoyageCRUD.activateVoyage(id);
    }

    public void updateVoyage(Voyage obj) throws SQLException {
        VoyageCRUD.updateVoyage(obj);
    }

    public Voyage getVoyageById(int id) throws SQLException {
        return VoyageCRUD.getVoyageById(id);
    }

    public List<Voyage> getAllVoyage() throws SQLException {
        return VoyageCRUD.getAllVoyage();
    }

    public List<Voyage> getAllActiveVoyage() throws SQLException {
        return VoyageCRUD.getAllActiveVoyage();
    }

    public List<Voyage> getAllInactiveVoyage() throws SQLException {
        return VoyageCRUD.getAllInactiveVoyage();
    }
    // Guncel bilet satislarina gore seferin baslatilmaya hazir olup olmadigini tahmin eder.
    // Beklenen yeni satislarin geminin maksimum kapasitesini asip asmayacagini tahmin eder.
}