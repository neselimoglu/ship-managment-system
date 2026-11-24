
package gui;

import classes.Country;
import classes.Voyage;
import classes.VoyageStop;
import classes.VoyageType;
import functions.CountryFunctions;
import functions.VoyageFunctions;
import functions.VoyageStopFunctions;
import functions.VoyageTypeFunctions;
import functions.RouteFunctions;
import functions.RouteStopFunctions;
import functions.PortFunctions;
import functions.ShipFunctions;
import functions.PassengerFunctions;
import java.util.ArrayList;
import java.util.List;
import javax.swing.DefaultListModel;

public class MainScreen extends javax.swing.JFrame {

    public static int currentUserId = -1;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainScreen.class.getName());

    
    
    private VoyageTypeFunctions vtf = new VoyageTypeFunctions();
    private VoyageFunctions vf = new VoyageFunctions();
    private CountryFunctions cf = new CountryFunctions();
    private VoyageStopFunctions vsf = new VoyageStopFunctions();
    
    private DefaultListModel listModel = new DefaultListModel();
    private List<Object[]> voyageCache;
    
    public MainScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        
        listVoyage.setModel(listModel);
        
        cBoxVoyageType.addItem("All");
        cBoxDate.addItem("All");
        cBoxDestination.addItem("All");
        
        loadAllData();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnTicket = new javax.swing.JButton();
        btnCart = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cBoxVoyageType = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cBoxDestination = new javax.swing.JComboBox<>();
        btnSearch = new javax.swing.JButton();
        cBoxDate = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        listVoyage = new javax.swing.JList<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(232, 241, 242));
        jPanel1.setMaximumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(19, 41, 61)));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 700));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnLogout.setBackground(new java.awt.Color(165, 42, 52));
        btnLogout.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18));

        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("🚪 Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnProfile.setBackground(new java.awt.Color(19, 41, 61));
        btnProfile.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18));

        btnProfile.setForeground(new java.awt.Color(232, 241, 242));
        btnProfile.setText("👤 Profile");
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnTicket.setBackground(new java.awt.Color(0, 100, 148));
        btnTicket.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18));

        btnTicket.setForeground(new java.awt.Color(255, 255, 255));
        btnTicket.setText("🎟 Tickets");
        btnTicket.addActionListener(this::btnTicketActionPerformed);

        btnCart.setBackground(new java.awt.Color(0, 100, 148));
        btnCart.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18));

        btnCart.setForeground(new java.awt.Color(255, 255, 255));
        btnCart.setText("🛒 Cart");
        btnCart.addActionListener(this::btnCartActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnTicket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnTicket)
                .addGap(18, 18, 18)
                .addComponent(btnCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 484, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(18, 18, 18)
                .addComponent(btnLogout)
                .addGap(27, 27, 27))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 700));

        jPanel3.setBackground(new java.awt.Color(202, 225, 226));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255)));
        jPanel3.setMaximumSize(new java.awt.Dimension(1000, 100));
        jPanel3.setMinimumSize(new java.awt.Dimension(1000, 100));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 100));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Voyage Type :");

        cBoxVoyageType.setFont(new java.awt.Font("Segoe UI", 0, 18));

        cBoxVoyageType.setForeground(new java.awt.Color(19, 41, 61));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Date :");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Destination :");

        cBoxDestination.setFont(new java.awt.Font("Segoe UI", 0, 18));

        cBoxDestination.setForeground(new java.awt.Color(19, 41, 61));

        btnSearch.setBackground(new java.awt.Color(19, 41, 61));
        btnSearch.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18));

        btnSearch.setForeground(new java.awt.Color(255, 255, 255));
        btnSearch.setText("🔍");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        cBoxDate.setFont(new java.awt.Font("Segoe UI", 0, 18));

        cBoxDate.setForeground(new java.awt.Color(19, 41, 61));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(31, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cBoxVoyageType, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cBoxDate, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cBoxDestination, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(btnSearch, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cBoxVoyageType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(cBoxDestination, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch)
                    .addComponent(cBoxDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1000, 100));

        listVoyage.setFont(new java.awt.Font("Segoe UI", 0, 18));

        listVoyage.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listVoyageMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(listVoyage);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 130, 940, 540));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    private void loadAllData()
    {
        try {
            List<Object[]> rows = database.SelectAllMethodsCRUD.getVoyageBrowse();

            java.util.Set<String> types = new java.util.LinkedHashSet<>();
            java.util.Set<String> dates = new java.util.LinkedHashSet<>();
            java.util.Set<String> destinations = new java.util.LinkedHashSet<>();

            for (Object[] row : rows) {
                if (row[1] != null) types.add(row[1].toString());
                if (row[5] != null) dates.add(row[5].toString());
                if (row[7] != null) destinations.add(row[7].toString());
            }

            for (String t : types) {
                cBoxVoyageType.addItem(t);
            }
            for (String d : dates) {
                cBoxDate.addItem(d);
            }
            for (String d : destinations) {
                cBoxDestination.addItem(d);
            }

            voyageCache = rows;
            refreshVoyageList();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading data: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void refreshVoyageList() {
        listModel.clear();
        if (voyageCache == null) return;

        String selType = cBoxVoyageType.getSelectedItem() != null ? cBoxVoyageType.getSelectedItem().toString() : "All";
        String selDate = cBoxDate.getSelectedItem() != null ? cBoxDate.getSelectedItem().toString() : "All";
        String selDest = cBoxDestination.getSelectedItem() != null ? cBoxDestination.getSelectedItem().toString() : "All";

        for (Object[] row : voyageCache) {
            String typeName = row[1] != null ? row[1].toString() : null;
            if (!"All".equals(selType) && !selType.equals(typeName)) continue;

            String date = row[5] != null ? row[5].toString() : "";
            if (!"All".equals(selDate) && !selDate.equals(date)) continue;

            String dest = row[7] != null ? row[7].toString() : null;
            if (!"All".equals(selDest) && !selDest.equals(dest)) continue;

            StringBuilder sb = new StringBuilder();
            sb.append("#").append(row[0]);
            sb.append("  |  ").append(typeName != null ? typeName : "-");
            sb.append("  |  ").append(row[2] != null ? row[2] : "-");
            sb.append("  |  ").append(row[3] != null ? row[3] : "-");
            sb.append("  |  ").append(row[4] != null ? row[4] : "-");
            sb.append("  |  ").append(row[6] != null ? row[6] : "-");
            listModel.addElement(sb.toString());
        }
    }
    
    private void listVoyageMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listVoyageMouseClicked
        if (evt.getClickCount() == 2) {
        String element = listVoyage.getSelectedValue();
        
        if (element != null)
        {
            int voyageId = -1;
            try {
                String idPart = element.toString().split("\\|")[0].replace("#", "").trim();
                voyageId = Integer.parseInt(idPart);
            } catch (Exception ex) {
                voyageId = -1;
            }
            VoyageScreen screen = new VoyageScreen(voyageId);
            screen.setVisible(true);
            this.dispose(); 
        }
}
    }//GEN-LAST:event_listVoyageMouseClicked

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        MainScreen.currentUserId = -1;
        LoginScreen screen = new LoginScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTicketActionPerformed
        TicketScreen screen = new TicketScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTicketActionPerformed

    private void btnCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCartActionPerformed
        CartScreen screen = new CartScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCartActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        RegisterScreen screen = new RegisterScreen("Profile", "Main");
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        refreshVoyageList();
    }//GEN-LAST:event_btnSearchActionPerformed

    
    public static void main(String args[]) {
        
        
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

        
        java.awt.EventQueue.invokeLater(() -> new MainScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCart;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton btnTicket;
    private javax.swing.JComboBox<String> cBoxDate;
    private javax.swing.JComboBox<String> cBoxDestination;
    private javax.swing.JComboBox<String> cBoxVoyageType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JList<String> listVoyage;
    // End of variables declaration//GEN-END:variables
}
