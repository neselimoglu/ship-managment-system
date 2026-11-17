/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Passenger;
import classes.PassengerType;
import classes.Person;
import classes.Ticket;
import classes.Voyage;
import classes.Ship;
import classes.Route;
import functions.PassengerFunctions;
import functions.PassengerTypeFunctions;
import functions.PersonFunctions;
import functions.TicketFunctions;
import functions.VoyageFunctions;
import functions.ShipFunctions;
import functions.RouteFunctions;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenPassanger extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenPassanger.class.getName());
    private List<Passenger> passengers;
    private List<PassengerType> passengerTypes;
    private List<Person> persons;
    private List<Ticket> tickets;
    private List<Voyage> voyages;
    private List<Ship> ships;
    private List<Route> routes;
    private int selectedPersonId = -1;
    private boolean showingVoyages = false;

    /**
     * Creates new form screenPassanger
     */
    public screenPassanger() {
        initComponents();
        loadData();
        loadPassengerTable();
        setupListeners();
        tablePassanger.setDefaultEditor(Object.class, null);
        this.setLocationRelativeTo(null);
    }

    private void loadData() {
        try {
            passengers = new PassengerFunctions().getAllPassenger();
            passengerTypes = new PassengerTypeFunctions().getAllPassengerType();
            persons = new PersonFunctions().getAllPerson();
            tickets = new TicketFunctions().getAllTicket();
            voyages = new VoyageFunctions().getAllVoyage();
            ships = new ShipFunctions().getAllShip();
            routes = new RouteFunctions().getAllRoute();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
        }
    }

    private String passengerTypeName(int passengerTypeId) {
        if (passengerTypes == null) return "Unknown";
        for (PassengerType pt : passengerTypes) {
            if (pt.getPassengerTypeId() != null && pt.getPassengerTypeId() == passengerTypeId) {
                return pt.getTypeName();
            }
        }
        return "Unknown";
    }

    private String discountRate(int passengerTypeId) {
        if (passengerTypes == null) return "";
        for (PassengerType pt : passengerTypes) {
            if (pt.getPassengerTypeId() != null && pt.getPassengerTypeId() == passengerTypeId) {
                return pt.getDiscountRate() != null ? pt.getDiscountRate().toString() : "";
            }
        }
        return "";
    }

    private Person findPerson(int personId) {
        if (persons == null) return null;
        for (Person p : persons) {
            if (p.getPersonId() == personId) return p;
        }
        return null;
    }

    private BigDecimal totalSpent(int personId) {
        BigDecimal total = BigDecimal.ZERO;
        if (tickets != null) {
            for (Ticket t : tickets) {
                if (t.getPassengerId() == personId && t.isActive() && t.getTicketPrice() != null) {
                    total = total.add(t.getTicketPrice());
                }
            }
        }
        return total;
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private String fmtTs(Object o) {
        if (o == null) return "";
        if (o instanceof java.sql.Timestamp ts) return ts.toLocalDateTime().toString();
        if (o instanceof java.time.LocalDateTime ldt) return ldt.toString();
        return o.toString();
    }

    private void loadPassengerTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Person ID", "First Name", "Last Name", "Passenger Type", "Discount Rate", "Total Spent", "System Status"});

            java.util.Map<Integer, Object> spentMap = new java.util.HashMap<>();
            List<Object[]> spentRows = database.selectAllMethodsCRUD.screenPassangerTotalSpent(activeFilter());
            for (Object[] row : spentRows) {
                spentMap.put(((Number) row[0]).intValue(), row[1]);
            }

            List<Object[]> passengerRows = database.selectAllMethodsCRUD.screenPassanger(activeFilter());
            for (Object[] row : passengerRows) {
                int personId = ((Number) row[0]).intValue();
                model.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[2],
                    row[4],
                    row[5],
                    spentMap.getOrDefault(personId, "0"),
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Passive"
                });
            }
            tablePassanger.setModel(model);
            jLabel1.setText("Passanger");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading passenger table: " + e.getMessage());
        }
    }

    private void loadVoyageTable(int personId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Ticket ID", "PNR", "Voyage ID", "Route", "Ship", "Departure", "Ticket Price", "Sale Date", "Status", "System Status"});

            List<Object[]> voyageRows = database.selectAllMethodsCRUD.screenPassangerVoyageView(activeFilter(), personId);
            for (Object[] row : voyageRows) {
                model.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[6],
                    row[8],
                    row[9],
                    fmtTs(row[7]),
                    row[2],
                    fmtTs(row[3]),
                    row[4],
                    Boolean.TRUE.equals(row[5]) ? "Active" : "Passive"
                });
            }
            tablePassanger.setModel(model);

            Person person = findPerson(personId);
            String name = person != null
                    ? (person.getFirstName() != null ? person.getFirstName() : "") + " " + (person.getLastName() != null ? person.getLastName() : "")
                    : "";
            jLabel1.setText("Voyages - " + name.trim());
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading voyage table: " + e.getMessage());
        }
    }

    private void selectRowByPersonId(int personId) {
        for (int i = 0; i < tablePassanger.getRowCount(); i++) {
            if (cell(tablePassanger, i, 0).equals(String.valueOf(personId))) {
                tablePassanger.setRowSelectionInterval(i, i);
                return;
            }
        }
    }

    private void setupListeners() {
        tablePassanger.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tablePassanger.rowAtPoint(evt.getPoint());
                if (selectedRow == -1) return;

                if (showingVoyages) {
                    if (evt.getClickCount() == 2) {
                        goBackToPassengers();
                    }
                } else {
                    int clickedPersonId = Integer.parseInt(cell(tablePassanger, selectedRow, 0));
                    selectedPersonId = clickedPersonId;
                    showingVoyages = true;
                    loadVoyageTable(clickedPersonId);
                }
            }
        });

        btnDelete.addActionListener(evt -> {
            if (showingVoyages) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please return to the passenger list first (double-click to go back)!");
                return;
            }
            if (selectedPersonId == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select a passenger first!");
                return;
            }
            try {
                PassengerFunctions passengerFunctions = new PassengerFunctions();
                Passenger passenger = passengerFunctions.getPassengerById(selectedPersonId);
                if (passenger == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Passenger not found!");
                    return;
                }

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this passenger?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                tickets = new TicketFunctions().getAllTicket();
                for (Ticket t : tickets) {
                    if (t.getPassengerId() == selectedPersonId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This passenger has tickets.");
                        return;
                    }
                }

                java.util.List<classes.Cart> carts = new functions.CartFunctions().getAllCart();
                for (classes.Cart c : carts) {
                    if (c.getPassengerId() == selectedPersonId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This passenger has a cart.");
                        return;
                    }
                }

                passengerFunctions.deletePassenger(selectedPersonId);
                selectedPersonId = -1;
                loadData();
                loadPassengerTable();
                javax.swing.JOptionPane.showMessageDialog(this, "Passenger deleted successfully!");
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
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
        tablePassanger = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablePassanger.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablePassanger);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(31, 58, 1130, -1));

        jLabel1.setText("Passanger");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, -1));

        btnDelete.setText("DELETE");
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 570, -1, -1));

        btnBack.setText("BACK");
        btnBack.addActionListener(this::btnBackActionPerformed);
        getContentPane().add(btnBack, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 570, -1, -1));

        jLabel7.setText("FILTER");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 510, 90, -1));

        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        getContentPane().add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 540, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        getContentPane().add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 580, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        getContentPane().add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 620, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void goBackToPassengers() {
        showingVoyages = false;
        loadData();
        loadPassengerTable();
        selectRowByPersonId(selectedPersonId);
    }

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        if (showingVoyages) {
            goBackToPassengers();
        }
    }//GEN-LAST:event_btnBackActionPerformed

    private Boolean activeFilter() {
        if (checkActive.isSelected()) {
            return Boolean.TRUE;
        }
        if (checkInactive.isSelected()) {
            return Boolean.FALSE;
        }
        return null;
    }

    private void reloadFilteredTables() {
        if (showingVoyages) {
            loadVoyageTable(selectedPersonId);
        } else {
            loadPassengerTable();
            selectRowByPersonId(selectedPersonId);
        }
    }

    private void checkAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAllActionPerformed
        checkAll.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkInactiveActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new screenPassanger().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePassanger;
    // End of variables declaration//GEN-END:variables
}
