package functions;

import classes.Invoice;
import database.crud.InvoiceCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class InvoiceFunctions {
    public InvoiceFunctions() {}

    public void addInvoice(Invoice obj) {
        try {
            InvoiceCRUD.addInvoice(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteInvoice(int id) {
        try {
            InvoiceCRUD.deleteInvoice(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateInvoice(int id) {
        try {
            InvoiceCRUD.unactivateInvoice(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateInvoice(int id) {
        try {
            InvoiceCRUD.activateInvoice(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateInvoice(Invoice obj) {
        try {
            InvoiceCRUD.updateInvoice(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Invoice getInvoiceById(int id) {
        try {
            return InvoiceCRUD.getInvoiceById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Invoice> getAllInvoice() {
        try {
            return InvoiceCRUD.getAllInvoice();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Invoice> getAllActiveInvoice() {
        try {
            return InvoiceCRUD.getAllActiveInvoice();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Invoice> getAllInactiveInvoice() {
        try {
            return InvoiceCRUD.getAllInactiveInvoice();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}