package functions;

import classes.TicketType;
import database.crud.TicketTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketTypeFunctions {
    public TicketTypeFunctions() {}

    public void addTicketType(TicketType obj) {
        try {
            TicketTypeCRUD.addTicketType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteTicketType(int id) {
        try {
            TicketTypeCRUD.deleteTicketType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateTicketType(int id) {
        try {
            TicketTypeCRUD.unactivateTicketType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateTicketType(int id) {
        try {
            TicketTypeCRUD.activateTicketType(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateTicketType(TicketType obj) {
        try {
            TicketTypeCRUD.updateTicketType(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public TicketType getTicketTypeById(int id) {
        try {
            return TicketTypeCRUD.getTicketTypeById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<TicketType> getAllTicketType() {
        try {
            return TicketTypeCRUD.getAllTicketType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<TicketType> getAllActiveTicketType() {
        try {
            return TicketTypeCRUD.getAllActiveTicketType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<TicketType> getAllInactiveTicketType() {
        try {
            return TicketTypeCRUD.getAllInactiveTicketType();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}