package functions;

import classes.TicketType;
import database.crud.TicketTypeCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TicketTypeFunctions {
    public TicketTypeFunctions() {}

    public void addTicketType(TicketType obj) throws SQLException {
        TicketTypeCRUD.addTicketType(obj);
    }

    public void deleteTicketType(int id) throws SQLException {
        TicketTypeCRUD.deleteTicketType(id);
    }

    public void unactivateTicketType(int id) throws SQLException {
        TicketTypeCRUD.unactivateTicketType(id);
    }

    public void activateTicketType(int id) throws SQLException {
        TicketTypeCRUD.activateTicketType(id);
    }

    public void updateTicketType(TicketType obj) throws SQLException {
        TicketTypeCRUD.updateTicketType(obj);
    }

    public TicketType getTicketTypeById(int id) throws SQLException {
        return TicketTypeCRUD.getTicketTypeById(id);
    }

    public List<TicketType> getAllTicketType() throws SQLException {
        return TicketTypeCRUD.getAllTicketType();
    }

    public List<TicketType> getAllActiveTicketType() throws SQLException {
        return TicketTypeCRUD.getAllActiveTicketType();
    }

    public List<TicketType> getAllInactiveTicketType() throws SQLException {
        return TicketTypeCRUD.getAllInactiveTicketType();
    }
}