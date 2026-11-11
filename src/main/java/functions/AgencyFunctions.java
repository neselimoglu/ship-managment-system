package functions;

import classes.Agency;
import database.crud.AgencyCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AgencyFunctions {
    public AgencyFunctions() {}

    public void addAgency(Agency obj) {
        try {
            AgencyCRUD.addAgency(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteAgency(int id) {
        try {
            AgencyCRUD.deleteAgency(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateAgency(Agency obj) {
        try {
            AgencyCRUD.updateAgency(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Agency getAgencyById(int id) {
        try {
            return AgencyCRUD.getAgencyById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Agency> getAllAgency() {
        try {
            return AgencyCRUD.getAllAgency();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}