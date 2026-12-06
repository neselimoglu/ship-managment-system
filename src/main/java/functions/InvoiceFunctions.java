package functions;

import classes.Invoice;
import database.crud.InvoiceCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceFunctions {
    public InvoiceFunctions() {}

    public int addInvoice(Invoice obj) throws SQLException {
        return InvoiceCRUD.addInvoice(obj);
    }

    public void deleteInvoice(int id) throws SQLException {
        InvoiceCRUD.deleteInvoice(id);
    }

    public void unactivateInvoice(int id) throws SQLException {
        InvoiceCRUD.unactivateInvoice(id);
    }

    public void activateInvoice(int id) throws SQLException {
        InvoiceCRUD.activateInvoice(id);
    }

    public void updateInvoice(Invoice obj) throws SQLException {
        InvoiceCRUD.updateInvoice(obj);
    }

    public Invoice getInvoiceById(int id) throws SQLException {
        return InvoiceCRUD.getInvoiceById(id);
    }

    public List<Invoice> getAllInvoice() throws SQLException {
        return InvoiceCRUD.getAllInvoice();
    }

    public List<Invoice> getAllActiveInvoice() throws SQLException {
        return InvoiceCRUD.getAllActiveInvoice();
    }

    public List<Invoice> getAllInactiveInvoice() throws SQLException {
        return InvoiceCRUD.getAllInactiveInvoice();
    }
}