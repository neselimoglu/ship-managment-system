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

    // Bilet satisi gerceklesmeden once girilen bilgilerin dogru ve eksiksiz oldugunu denetler.
    public boolean validateTicketForSale(Ticket ticket) {
        if (ticket == null) {
            System.out.println("Error: Ticket data is missing.");
            return false;
        }
        if (ticket.getPassengerId() == null || ticket.getPassengerId() <= 0
                || ticket.getVoyageId() == null || ticket.getVoyageId() <= 0
                || ticket.getCabinId() == null || ticket.getCabinId() <= 0) {
            System.out.println("Error: Ticket must have a valid passenger, voyage, and cabin ID.");
            return false;
        }
        if (ticket.getTicketPrice() == null || ticket.getTicketPrice().doubleValue() <= 0) {
            System.out.println("Error: Ticket price must be strictly greater than zero.");
            return false;
        }
        System.out.println("Success: Ticket is valid and ready for sale.");
        return true;
    }
}