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

    private void loadPassengerTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Person ID", "First Name", "Last Name", "Passenger Type", "Discount Rate", "Total Spent", "System Status"});

            if (passengers != null) {
                for (Passenger p : passengers) {
                    Person person = findPerson(p.getPersonId());
                    String firstName = person != null && person.getFirstName() != null ? person.getFirstName() : "";
                    String lastName = person != null && person.getLastName() != null ? person.getLastName() : "";

                    model.addRow(new Object[]{
                        p.getPersonId(),
                        firstName,
                        lastName,
                        passengerTypeName(p.getPassengerTypeId()),
                        discountRate(p.getPassengerTypeId()),
                        totalSpent(p.getPersonId()).toString(),
                        p.isActive() ? "Active" : "Passive"
                    });
                }
            }
            tablePassanger.setModel(model);
            jLabel1.setText("Passanger");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading passenger table: " + e.getMessage());
        }
    }

    private String voyageRouteName(Voyage v) {
        if (routes == null || v.getRouteId() == null) return "Unknown";
        for (Route r : routes) {
            if (r.getRouteId() == v.getRouteId()) return r.getRouteName();
        }
        return "Unknown";
    }

    private String voyageShipName(Voyage v) {
        if (ships == null || v.getShipId() == null) return "Unknown";
        for (Ship s : ships) {
            if (s.getShipId() == v.getShipId()) return s.getShipName();
        }
        return "Unknown";
    }

    private void loadVoyageTable(int personId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Ticket ID", "PNR", "Voyage ID", "Route", "Ship", "Departure", "Ticket Price", "Sale Date", "Status", "System Status"});

            if (tickets != null) {
                for (Ticket t : tickets) {
                    if (t.getPassengerId() != personId) continue;
                    Voyage v = null;
                    if (voyages != null) {
                        for (Voyage voyage : voyages) {
                            if (voyage.getVoyageId() == t.getVoyageId()) { v = voyage; break; }
                        }
                    }

                    model.addRow(new Object[]{
                        t.getTicketId(),
                        t.getPnrCode() != null ? t.getPnrCode() : "",
                        t.getVoyageId() != null ? t.getVoyageId() : "",
                        v != null ? voyageRouteName(v) : "Unknown",
                        v != null ? voyageShipName(v) : "Unknown",
                        v != null && v.getDepartureTime() != null ? v.getDepartureTime().toString() : "",
                        t.getTicketPrice() != null ? t.getTicketPrice().toString() : "",
                        t.getSaleDate() != null ? t.getSaleDate().toString() : "",
                        t.getStatus() != null ? t.getStatus() : "",
                        t.isActive() ? "Active" : "Passive"
                    });
                }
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

                Person person = findPerson(selectedPersonId);
                if (person != null && !person.isActive() && passenger.isActive()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate passenger: parent person is inactive!");
                    return;
                }

                if (passenger.isActive()) {
                    passengerFunctions.unactivatePassenger(selectedPersonId);
                } else {
                    passengerFunctions.activatePassenger(selectedPersonId);
                }
                loadData();
                if (showingVoyages) {
                    loadVoyageTable(selectedPersonId);
                } else {
                    loadPassengerTable();
                    selectRowByPersonId(selectedPersonId);
                }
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
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablePassanger;
    // End of variables declaration//GEN-END:variables
}
