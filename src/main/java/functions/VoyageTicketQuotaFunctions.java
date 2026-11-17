package functions;

import classes.VoyageTicketQuota;
import database.crud.VoyageTicketQuotaCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageTicketQuotaFunctions {
    
    public VoyageTicketQuotaFunctions() {}

    public void addVoyageTicketQuota(VoyageTicketQuota obj) {
        try {
            VoyageTicketQuotaCRUD.addVoyageTicketQuota(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteVoyageTicketQuota(int id) {
        try {
            VoyageTicketQuotaCRUD.deleteVoyageTicketQuota(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateVoyageTicketQuota(int id) {
        try {
            VoyageTicketQuotaCRUD.unactivateVoyageTicketQuota(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateVoyageTicketQuota(int id) {
        try {
            VoyageTicketQuotaCRUD.activateVoyageTicketQuota(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateVoyageTicketQuota(VoyageTicketQuota obj) {
        try {
            VoyageTicketQuotaCRUD.updateVoyageTicketQuota(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public VoyageTicketQuota getVoyageTicketQuotaById(int id) {
        try {
            return VoyageTicketQuotaCRUD.getVoyageTicketQuotaById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<VoyageTicketQuota> getAllVoyageTicketQuota() {
        try {
            return VoyageTicketQuotaCRUD.getAllVoyageTicketQuota();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageTicketQuota> getAllActiveVoyageTicketQuota() {
        try {
            return VoyageTicketQuotaCRUD.getAllActiveVoyageTicketQuota();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<VoyageTicketQuota> getAllInactiveVoyageTicketQuota() {
        try {
            return VoyageTicketQuotaCRUD.getAllInactiveVoyageTicketQuota();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    public VoyageTicketQuota getQuotaByVoyageAndTicketType(int voyageId, int ticketTypeId) {
        try {
            return VoyageTicketQuotaCRUD.getQuotaByVoyageAndTicketType(voyageId, ticketTypeId);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}