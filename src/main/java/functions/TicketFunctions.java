package functions;

import classes.Ticket;
import database.crud.TicketCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketFunctions {
    public TicketFunctions() {}

    public int addTicket(Ticket obj) throws SQLException {
        return TicketCRUD.addTicket(obj);
    }

    public void deleteTicket(int id) throws SQLException {
        TicketCRUD.deleteTicket(id);
    }

    public void unactivateTicket(int id) throws SQLException {
        TicketCRUD.unactivateTicket(id);
    }

    public void activateTicket(int id) throws SQLException {
        TicketCRUD.activateTicket(id);
    }

    public void updateTicket(Ticket obj) throws SQLException {
        TicketCRUD.updateTicket(obj);
    }

    public Ticket getTicketById(int id) throws SQLException {
        return TicketCRUD.getTicketById(id);
    }

    public List<Ticket> getAllTicket() throws SQLException {
        return TicketCRUD.getAllTicket();
    }

    public List<Ticket> getAllActiveTicket() throws SQLException {
        return TicketCRUD.getAllActiveTicket();
    }

    public List<Ticket> getAllInactiveTicket() throws SQLException {
        return TicketCRUD.getAllInactiveTicket();
    }

    public boolean validateTicketForSale(Ticket ticket) {
        if (ticket == null) {
            return false;
        }
        if (ticket.getPassengerId() == null || ticket.getPassengerId() <= 0
                || ticket.getVoyageId() == null || ticket.getVoyageId() <= 0
                || ticket.getCabinId() == null || ticket.getCabinId() <= 0) {
            return false;
        }
        return ticket.getTicketPrice() != null && ticket.getTicketPrice().doubleValue() > 0;
    }
}