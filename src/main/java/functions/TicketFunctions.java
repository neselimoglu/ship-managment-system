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
}