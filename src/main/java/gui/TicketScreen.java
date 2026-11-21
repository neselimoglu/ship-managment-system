/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Ticket;
import classes.Voyage;
import classes.Route;
import classes.Cabin;
import classes.CabinType;
import classes.TicketType;
import functions.TicketFunctions;
import functions.VoyageFunctions;
import functions.RouteFunctions;
import functions.CabinFunctions;
import functions.CabinTypeFunctions;
import functions.TicketTypeFunctions;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author memin
 */
public class TicketScreen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TicketScreen.class.getName());
    private List<Ticket> displayedTickets = new ArrayList<>();

    /**
     * Creates new form TicketScreen
     */
    public TicketScreen() {
        initComponents();
        
        this.setLocationRelativeTo(null);
        
        DefaultTableModel tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableTicket.setModel(tableModel);
        String[] column = {"PNR","Route","Date","Type","Cabin","Cabin Type","Price","Sale Date","Status"};
        tableModel.setColumnIdentifiers(column);

        tableTicket.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tableTicket.getSelectedRow();
                if (evt.getClickCount() == 2 && row >= 0 && row < displayedTickets.size()) {
                    Ticket t = displayedTickets.get(row);
                    if (t.getVoyageId() != null) {
                        VoyageScreen screen = new VoyageScreen(t.getVoyageId(), t);
                        screen.setVisible(true);
                        dispose();
                    }
                }
            }
        });

        loadTickets();
    }

    private void loadTickets() {
        DefaultTableModel model = (DefaultTableModel) tableTicket.getModel();
        model.setRowCount(0);

        if (MainScreen.currentUserId <= 0) {
            JOptionPane.showMessageDialog(this, "No user logged in!");
            return;
        }

        try {
            List<Ticket> tickets = new ArrayList<>();
            for (Ticket t : new TicketFunctions().getAllTicket()) {
                if (t.getPassengerId() != null && t.getPassengerId() == MainScreen.currentUserId) {
                    tickets.add(t);
                }
            }

            tickets.sort(Comparator
                    .comparing((Ticket t) -> voyageDate(t), Comparator.nullsLast(Comparator.reverseOrder()))
                    .thenComparing(t -> t.getTicketId() != null ? t.getTicketId() : 0, Comparator.reverseOrder()));

            displayedTickets = tickets;

            for (Ticket t : tickets) {
                Voyage voyage = t.getVoyageId() != null ? new VoyageFunctions().getVoyageById(t.getVoyageId()) : null;
                Route route = voyage != null && voyage.getRouteId() != null ? new RouteFunctions().getRouteById(voyage.getRouteId()) : null;
                TicketType ticketType = t.getTicketTypeId() != null ? new TicketTypeFunctions().getTicketTypeById(t.getTicketTypeId()) : null;
                Cabin cabin = t.getCabinId() != null ? new CabinFunctions().getCabinById(t.getCabinId()) : null;
                CabinType cabinType = cabin != null && cabin.getCabinTypeId() != null
                        ? new CabinTypeFunctions().getCabinTypeById(cabin.getCabinTypeId()) : null;

                LocalDateTime date = voyage != null ? voyage.getDepartureTime() : t.getSaleDate();
                LocalDateTime departure = voyage != null ? voyage.getDepartureTime() : null;

                String status = t.getStatus() != null ? t.getStatus() : "-";
                if (departure != null && departure.isBefore(LocalDateTime.now())) {
                    status = "Expired";
                    if ("Active".equalsIgnoreCase(t.getStatus())) {
                        t.setStatus("Expired");
                        try {
                            new TicketFunctions().updateTicket(t);
                        } catch (Exception ex) {
                            logger.log(java.util.logging.Level.WARNING, "Could not update ticket status", ex);
                        }
                    }
                }

                model.addRow(new Object[]{
                    t.getPnrCode(),
                    route != null ? route.getRouteName() : "-",
                    date != null ? date.toString().replace('T', ' ') : "-",
                    ticketType != null ? ticketType.getTypeName() : "-",
                    cabin != null ? cabin.getDoorNumber() : "-",
                    cabinType != null ? cabinType.getTypeName() : "-",
                    t.getTicketPrice() != null ? t.getTicketPrice().toPlainString() : "-",
                    t.getSaleDate() != null ? t.getSaleDate().toString().replace('T', ' ') : "-",
                    status
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading tickets: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private LocalDateTime voyageDate(Ticket t) {
        try {
            Voyage voyage = t.getVoyageId() != null ? new VoyageFunctions().getVoyageById(t.getVoyageId()) : null;
            return voyage != null ? voyage.getDepartureTime() : null;
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnHome = new javax.swing.JButton();
        btnCart = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTicket = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 730));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setForeground(new java.awt.Color(51, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(38, 38, 38));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 700));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnHome.setBackground(new java.awt.Color(0, 51, 153));
        btnHome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 255, 255));
        btnHome.setText("Home");
        btnHome.addActionListener(this::btnHomeActionPerformed);

        btnCart.setBackground(new java.awt.Color(0, 153, 153));
        btnCart.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCart.setForeground(new java.awt.Color(255, 255, 255));
        btnCart.setText("Cart");
        btnCart.addActionListener(this::btnCartActionPerformed);

        btnProfile.setBackground(new java.awt.Color(51, 51, 51));
        btnProfile.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnProfile.setForeground(new java.awt.Color(0, 102, 153));
        btnProfile.setText("Profile");
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnLogout.setBackground(new java.awt.Color(153, 0, 0));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(39, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(106, 106, 106)
                .addComponent(btnHome)
                .addGap(36, 36, 36)
                .addComponent(btnCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 345, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(26, 26, 26)
                .addComponent(btnLogout)
                .addGap(59, 59, 59))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, -1));

        tableTicket.setBackground(new java.awt.Color(51, 51, 51));
        tableTicket.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tableTicket.setForeground(new java.awt.Color(255, 255, 255));
        tableTicket.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableTicket);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 40, 890, 610));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1200, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        // TODO add your handling code here:
        MainScreen screen = new MainScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCartActionPerformed
        // TODO add your handling code here:
        CartScreen screen = new CartScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCartActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        // TODO add your handling code here:
        RegisterScreen screen = new RegisterScreen("Profile", "Main");
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        LoginScreen screen = new LoginScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new TicketScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCart;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProfile;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableTicket;
    // End of variables declaration//GEN-END:variables
}
