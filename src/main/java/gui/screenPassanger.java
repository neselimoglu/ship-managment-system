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
        this.setLocationRelativeTo(null);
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

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnGoBack = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePassanger = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel3.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnGoBack.setBackground(new java.awt.Color(19, 41, 61));
        btnGoBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnGoBack.setForeground(new java.awt.Color(255, 255, 255));
        btnGoBack.setText("↩");
        btnGoBack.addActionListener(this::btnGoBackActionPerformed);

        checkInactive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive.setForeground(new java.awt.Color(255, 255, 255));
        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);

        checkActive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive.setForeground(new java.awt.Color(255, 255, 255));
        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);

        checkAll.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll.setForeground(new java.awt.Color(255, 255, 255));
        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FILTER");

        btnBack.setBackground(new java.awt.Color(36, 123, 160));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("◀  Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        btnDelete.setBackground(new java.awt.Color(205, 65, 75));
        btnDelete.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("✖ Delete");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnGoBack, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(45, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(btnGoBack)
                .addGap(75, 75, 75)
                .addComponent(jLabel7)
                .addGap(14, 14, 14)
                .addComponent(checkAll)
                .addGap(20, 20, 20)
                .addComponent(checkActive)
                .addGap(20, 20, 20)
                .addComponent(checkInactive)
                .addGap(61, 61, 61)
                .addComponent(btnBack)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(256, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel1.setBackground(new java.awt.Color(232, 241, 242));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablePassanger.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tablePassanger.setForeground(new java.awt.Color(19, 41, 61));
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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 950, 570));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Passanger");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1010, 700));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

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

    private void btnGoBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGoBackActionPerformed
        // TODO add your handling code here:
        screenAdmin screen = new screenAdmin();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnGoBackActionPerformed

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
    private javax.swing.JButton btnGoBack;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePassanger;
    // End of variables declaration//GEN-END:variables
}
