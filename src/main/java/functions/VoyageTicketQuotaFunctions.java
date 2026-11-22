package functions;

import classes.VoyageTicketQuota;
import database.crud.VoyageTicketQuotaCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VoyageTicketQuotaFunctions {
    
    public VoyageTicketQuotaFunctions() {}

    public void addVoyageTicketQuota(VoyageTicketQuota obj) throws SQLException {
        VoyageTicketQuotaCRUD.addVoyageTicketQuota(obj);
    }

    public void deleteVoyageTicketQuota(int id) throws SQLException {
        VoyageTicketQuotaCRUD.deleteVoyageTicketQuota(id);
    }

    public void unactivateVoyageTicketQuota(int id) throws SQLException {
        VoyageTicketQuotaCRUD.unactivateVoyageTicketQuota(id);
    }

    public void activateVoyageTicketQuota(int id) throws SQLException {
        VoyageTicketQuotaCRUD.activateVoyageTicketQuota(id);
    }

    public void updateVoyageTicketQuota(VoyageTicketQuota obj) throws SQLException {
        VoyageTicketQuotaCRUD.updateVoyageTicketQuota(obj);
    }

    public VoyageTicketQuota getVoyageTicketQuotaById(int id) throws SQLException {
        return VoyageTicketQuotaCRUD.getVoyageTicketQuotaById(id);
    }

    public List<VoyageTicketQuota> getAllVoyageTicketQuota() throws SQLException {
        return VoyageTicketQuotaCRUD.getAllVoyageTicketQuota();
    }

    public List<VoyageTicketQuota> getAllActiveVoyageTicketQuota() throws SQLException {
        return VoyageTicketQuotaCRUD.getAllActiveVoyageTicketQuota();
    }

    public List<VoyageTicketQuota> getAllInactiveVoyageTicketQuota() throws SQLException {
        return VoyageTicketQuotaCRUD.getAllInactiveVoyageTicketQuota();
    }
    
    public VoyageTicketQuota getQuotaByVoyageAndTicketType(int voyageId, int ticketTypeId) throws SQLException {
        return VoyageTicketQuotaCRUD.getQuotaByVoyageAndTicketType(voyageId, ticketTypeId);
    }
}