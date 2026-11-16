/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Invoice;
import classes.Payment;
import classes.PaymentMethod;
import classes.Ticket;
import classes.Voyage;
import classes.Ship;
import classes.Route;
import functions.InvoiceFunctions;
import functions.PaymentFunctions;
import functions.PaymentMethodFunctions;
import functions.TicketFunctions;
import functions.VoyageFunctions;
import functions.ShipFunctions;
import functions.RouteFunctions;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenFinancial extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenFinancial.class.getName());
    private List<Invoice> invoices;
    private List<Payment> payments;
    private List<Ticket> tickets;
    private List<Voyage> voyages;
    private List<Ship> ships;
    private List<Route> routes;
    private List<PaymentMethod> paymentMethods;
    private LocalDate filterStartDate = null;
    private LocalDate filterEndDate = null;
    private int selectedVoyageFilterId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenFinancial
     */
    public screenFinancial() {
        initComponents();
        loadData();
        refreshDashboard();
        setupListeners();
        jTable1.setDefaultEditor(Object.class, null);
        tableInvoice.setDefaultEditor(Object.class, null);
        tablePayment.setDefaultEditor(Object.class, null);
        this.setLocationRelativeTo(null);
    }

    private void loadData() {
        try {
            invoices = new InvoiceFunctions().getAllInvoice();
            payments = new PaymentFunctions().getAllPayment();
            tickets = new TicketFunctions().getAllTicket();
            voyages = new VoyageFunctions().getAllVoyage();
            ships = new ShipFunctions().getAllShip();
            routes = new RouteFunctions().getAllRoute();
            paymentMethods = new PaymentMethodFunctions().getAllPaymentMethod();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private boolean inDateRange(LocalDateTime dateTime) {
        if (dateTime == null) return true;
        LocalDate d = dateTime.toLocalDate();
        if (filterStartDate != null && d.isBefore(filterStartDate)) return false;
        if (filterEndDate != null && d.isAfter(filterEndDate)) return false;
        return true;
    }

    private Integer voyageIdOfTicket(Integer ticketId) {
        if (tickets == null || ticketId == null) return null;
        for (Ticket t : tickets) {
            if (t.getTicketId() == ticketId) return t.getVoyageId();
        }
        return null;
    }

    private Integer voyageIdOfInvoice(Invoice inv) {
        return voyageIdOfTicket(inv.getTicketId());
    }

    private Integer voyageIdOfPayment(Payment p) {
        if (invoices == null || p.getInvoiceId() == null) return null;
        for (Invoice inv : invoices) {
            if (inv.getInvoiceId() == p.getInvoiceId()) return voyageIdOfInvoice(inv);
        }
        return null;
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void refreshDashboard() {
        try {
            java.math.BigDecimal totalRevenue = java.math.BigDecimal.ZERO;
            int totalTickets = 0;

            javax.swing.table.DefaultTableModel voyageModel = new javax.swing.table.DefaultTableModel();
            voyageModel.setColumnIdentifiers(new String[]{"Voyage ID", "Route", "Ship", "Revenue", "Tickets", "System Status"});

            if (voyages != null) {
                for (Voyage v : voyages) {
                    if (!v.isActive()) continue;

                    java.math.BigDecimal revenue = java.math.BigDecimal.ZERO;
                    int ticketCount = 0;
                    if (invoices != null) {
                        for (Invoice inv : invoices) {
                            if (!inv.isActive() || !inDateRange(inv.getIssueDate())) continue;
                            Integer vid = voyageIdOfInvoice(inv);
                            if (vid != null && vid == v.getVoyageId()) {
                                if (inv.getTotalAmount() != null) revenue = revenue.add(inv.getTotalAmount());
                                ticketCount++;
                            }
                        }
                    }

                    String routeName = "Unknown", shipName = "Unknown";
                    if (routes != null) {
                        for (Route r : routes) {
                            if (r.getRouteId() == v.getRouteId()) { routeName = r.getRouteName(); break; }
                        }
                    }
                    if (ships != null) {
                        for (Ship s : ships) {
                            if (s.getShipId() == v.getShipId()) { shipName = s.getShipName(); break; }
                        }
                    }

                    voyageModel.addRow(new Object[]{
                        v.getVoyageId(), routeName, shipName,
                        revenue.toString(), ticketCount, "Active"
                    });
                }
            }
            jTable1.setModel(voyageModel);

            if (invoices != null) {
                for (Invoice inv : invoices) {
                    if (!inv.isActive() || !inDateRange(inv.getIssueDate())) continue;
                    if (inv.getTotalAmount() != null) totalRevenue = totalRevenue.add(inv.getTotalAmount());
                    totalTickets++;
                }
            }
            labelRevenue.setText(totalRevenue.toString());
            labelTickets.setText(String.valueOf(totalTickets));

            javax.swing.table.DefaultTableModel invoiceModel = new javax.swing.table.DefaultTableModel();
            invoiceModel.setColumnIdentifiers(new String[]{"Invoice ID", "Invoice No", "Ticket ID", "Amount", "Issue Date", "System Status"});
            if (invoices != null) {
                for (Invoice inv : invoices) {
                    if (!inv.isActive() || !inDateRange(inv.getIssueDate())) continue;
                    if (selectedVoyageFilterId != -1) {
                        Integer vid = voyageIdOfInvoice(inv);
                        if (vid == null || vid != selectedVoyageFilterId) continue;
                    }
                    invoiceModel.addRow(new Object[]{
                        inv.getInvoiceId(), inv.getInvoiceNumber(), inv.getTicketId(),
                        inv.getTotalAmount() != null ? inv.getTotalAmount().toString() : "",
                        inv.getIssueDate() != null ? inv.getIssueDate().toString() : "",
                        "Active"
                    });
                }
            }
            tableInvoice.setModel(invoiceModel);

            javax.swing.table.DefaultTableModel paymentModel = new javax.swing.table.DefaultTableModel();
            paymentModel.setColumnIdentifiers(new String[]{"Payment ID", "Invoice ID", "Method", "Amount", "Payment Date", "Reference", "System Status"});
            if (payments != null) {
                for (Payment p : payments) {
                    if (!p.isActive() || !inDateRange(p.getPaymentDate())) continue;
                    if (selectedVoyageFilterId != -1) {
                        Integer vid = voyageIdOfPayment(p);
                        if (vid == null || vid != selectedVoyageFilterId) continue;
                    }

                    String methodName = "Unknown";
                    if (paymentMethods != null && p.getPaymentMethodId() != null) {
                        for (PaymentMethod pm : paymentMethods) {
                            if (pm.getPaymentMethodId() == p.getPaymentMethodId()) {
                                methodName = pm.getMethodName();
                                break;
                            }
                        }
                    }

                    paymentModel.addRow(new Object[]{
                        p.getPaymentId(), p.getInvoiceId(), methodName,
                        p.getAmount() != null ? p.getAmount().toString() : "",
                        p.getPaymentDate() != null ? p.getPaymentDate().toString() : "",
                        p.getTransactionReference() != null ? p.getTransactionReference() : "",
                        "Active"
                    });
                }
            }
            tablePayment.setModel(paymentModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error refreshing dashboard: " + e.getMessage());
        }
    }

    private void setupListeners() {
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = jTable1.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedVoyageId = Integer.parseInt(cell(jTable1, selectedRow, 0));

                    if (jTable1.isRowSelected(selectedRow) && clickedVoyageId == selectedVoyageFilterId) {
                        jTable1.clearSelection();
                        selectedVoyageFilterId = -1;
                    } else {
                        selectedVoyageFilterId = clickedVoyageId;
                    }
                    refreshDashboard();
                }
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtEndDate = new javax.swing.JFormattedTextField();
        txtStartDate = new javax.swing.JFormattedTextField();
        btnFilter = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        labelRevenue = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        labelTickets = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablePayment = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableInvoice = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        jLabel1.setText("Voyage");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 110, -1));

        jLabel2.setText("Start Date");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 90, -1, -1));

        jLabel3.setText("End Date");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 140, -1, -1));

        txtEndDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtEndDateKeyTyped(evt);
            }
        });
        getContentPane().add(txtEndDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 140, 110, -1));

        txtStartDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtStartDateKeyTyped(evt);
            }
        });
        getContentPane().add(txtStartDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 90, 110, -1));

        btnFilter.setText("FILTER");
        btnFilter.addActionListener(this::btnFilterActionPerformed);
        getContentPane().add(btnFilter, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 200, -1, -1));

        jLabel4.setText("Total Revenue");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 270, -1, -1));

        labelRevenue.setText("NUMBER");
        getContentPane().add(labelRevenue, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 270, -1, -1));
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 360, -1, -1));

        labelTickets.setText("NUMBER");
        getContentPane().add(labelTickets, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 310, -1, -1));

        jLabel6.setText("Total Tickets");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 310, -1, -1));

        tablePayment.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tablePayment);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 380, 310, 290));

        tableInvoice.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tableInvoice);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 40, 310, 290));

        jLabel7.setText("Payment");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 350, -1, -1));

        jLabel8.setText("Invoice");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 10, -1, 20));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterActionPerformed
        try {
            String startStr = txtStartDate.getText().trim();
            String endStr = txtEndDate.getText().trim();

            filterStartDate = null;
            filterEndDate = null;

            if (!startStr.isEmpty()) {
                filterStartDate = LocalDate.parse(startStr.length() > 10 ? startStr.substring(0, 10) : startStr);
            }
            if (!endStr.isEmpty()) {
                filterEndDate = LocalDate.parse(endStr.length() > 10 ? endStr.substring(0, 10) : endStr);
            }
            if (filterStartDate != null && filterEndDate != null && filterStartDate.isAfter(filterEndDate)) {
                javax.swing.JOptionPane.showMessageDialog(this, "Start Date cannot be after End Date!");
                return;
            }

            refreshDashboard();
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD");
        }
    }//GEN-LAST:event_btnFilterActionPerformed

    private void txtStartDateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStartDateKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!Character.isDigit(c) && c != '-') {
            evt.consume();
        }
    }//GEN-LAST:event_txtStartDateKeyTyped

    private void txtEndDateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtEndDateKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!Character.isDigit(c) && c != '-') {
            evt.consume();
        }
    }//GEN-LAST:event_txtEndDateKeyTyped

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new screenFinancial().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFilter;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel labelRevenue;
    private javax.swing.JLabel labelTickets;
    private javax.swing.JTable tableInvoice;
    private javax.swing.JTable tablePayment;
    private javax.swing.JFormattedTextField txtEndDate;
    private javax.swing.JFormattedTextField txtStartDate;
    // End of variables declaration//GEN-END:variables
}
