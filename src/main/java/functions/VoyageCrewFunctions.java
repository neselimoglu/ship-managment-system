package functions;

import classes.VoyageCrew;
import database.crud.VoyageCrewCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageCrewFunctions {
    public VoyageCrewFunctions() {}

    public void addVoyageCrew(VoyageCrew obj) throws SQLException {
        VoyageCrewCRUD.addVoyageCrew(obj);
    }

    public void deleteVoyageCrew(int id) throws SQLException {
        VoyageCrewCRUD.deleteVoyageCrew(id);
    }

    public void unactivateVoyageCrew(int id) throws SQLException {
        VoyageCrewCRUD.unactivateVoyageCrew(id);
    }

    public void activateVoyageCrew(int id) throws SQLException {
        VoyageCrewCRUD.activateVoyageCrew(id);
    }

    public void updateVoyageCrew(VoyageCrew obj) throws SQLException {
        VoyageCrewCRUD.updateVoyageCrew(obj);
    }

    public VoyageCrew getVoyageCrewById(int id) throws SQLException {
        return VoyageCrewCRUD.getVoyageCrewById(id);
    }

    public List<VoyageCrew> getAllVoyageCrew() throws SQLException {
        return VoyageCrewCRUD.getAllVoyageCrew();
    }

    public List<VoyageCrew> getAllActiveVoyageCrew() throws SQLException {
        return VoyageCrewCRUD.getAllActiveVoyageCrew();
    }

    public List<VoyageCrew> getAllInactiveVoyageCrew() throws SQLException {
        return VoyageCrewCRUD.getAllInactiveVoyageCrew();
    }
    // Sefere atanan murettebat sayisinin, geminin guvenli kalkisi icin gereken asgari sayiyi karsilayip karsilamadigini denetler.
}