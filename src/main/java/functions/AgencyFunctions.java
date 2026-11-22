package functions;

import classes.Agency;
import database.crud.AgencyCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgencyFunctions {
    public AgencyFunctions() {}

    public void addAgency(Agency obj) throws SQLException {
        AgencyCRUD.addAgency(obj);
    }

    public void deleteAgency(int id) throws SQLException {
        AgencyCRUD.deleteAgency(id);
    }

    public void unactivateAgency(int id) throws SQLException {
        AgencyCRUD.unactivateAgency(id);
    }

    public void activateAgency(int id) throws SQLException {
        AgencyCRUD.activateAgency(id);
    }

    public void updateAgency(Agency obj) throws SQLException {
        AgencyCRUD.updateAgency(obj);
    }

    public Agency getAgencyById(int id) throws SQLException {
        return AgencyCRUD.getAgencyById(id);
    }

    public List<Agency> getAllAgency() throws SQLException {
        return AgencyCRUD.getAllAgency();
    }

    public List<Agency> getAllActiveAgency() throws SQLException {
        return AgencyCRUD.getAllActiveAgency();
    }

    public List<Agency> getAllInactiveAgency() throws SQLException {
        return AgencyCRUD.getAllInactiveAgency();
    }
    // Acentenin sattigi bilet uzerinden yuzdelik oranla ne kadar komisyon kazanacagini hesaplar.
}