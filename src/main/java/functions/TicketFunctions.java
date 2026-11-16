package functions;

import classes.Ticket;
import database.crud.TicketCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketFunctions {
    public TicketFunctions() {}

    public void addTicket(Ticket obj) {
        try {
            TicketCRUD.addTicket(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteTicket(int id) {
        try {
            TicketCRUD.deleteTicket(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateTicket(int id) {
        try {
            TicketCRUD.unactivateTicket(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateTicket(int id) {
        try {
            TicketCRUD.activateTicket(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTicket(Ticket obj) {
        try {
            TicketCRUD.updateTicket(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Ticket getTicketById(int id) {
        try {
            return TicketCRUD.getTicketById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Ticket> getAllTicket() {
        try {
            return TicketCRUD.getAllTicket();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Ticket> getAllActiveTicket() {
        try {
            return TicketCRUD.getAllActiveTicket();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Ticket> getAllInactiveTicket() {
        try {
            return TicketCRUD.getAllInactiveTicket();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    // Bilet satisi gerceklesmeden once girilen bilgilerin dogru ve eksiksiz oldugunu denetler.
    public boolean validateTicketForSale(Ticket ticket) {
        if (ticket == null) {
            System.out.println("Error: Ticket data is missing.");
            return false;
        }
        if (ticket.getPassengerId() <= 0 || ticket.getVoyageId() <= 0 || ticket.getCabinId() <= 0) {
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