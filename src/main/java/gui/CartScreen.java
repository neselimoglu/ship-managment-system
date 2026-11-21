/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Cart;
import classes.CartItem;
import classes.Voyage;
import classes.Route;
import classes.Cabin;
import classes.TicketType;
import classes.PaymentMethod;
import classes.Invoice;
import classes.Payment;
import functions.CartFunctions;
import functions.CartItemFunctions;
import functions.VoyageFunctions;
import functions.RouteFunctions;
import functions.CabinFunctions;
import functions.TicketTypeFunctions;
import functions.PaymentMethodFunctions;
import functions.TicketFunctions;
import classes.Ticket;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author memin
 */
public class CartScreen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CartScreen.class.getName());

    /**
     * Creates new form CartScreen
     */
    public CartScreen() {
        initComponents();
        
        this.setLocationRelativeTo(null);
        
        DefaultTableModel tableModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tableTicket.setModel(tableModel);
        String[] column = {"Id","Route","Date","Type","Cabin","Price"};
        tableModel.setColumnIdentifiers(column);
        
        cBoxPaymentMethod.setSelectedIndex(-1);
        
        lblTotalPrice.setText("$$$");
        cBoxPaymentMethod.addItem("");

        loadPaymentMethods();
        loadCart();
    }

    private void loadPaymentMethods() {
        try {
            for (PaymentMethod pm : new PaymentMethodFunctions().getAllPaymentMethod()) {
                if (pm.isActive()) {
                    cBoxPaymentMethod.addItem(pm.getMethodName());
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void loadCart() {
        DefaultTableModel model = (DefaultTableModel) tableTicket.getModel();
        model.setRowCount(0);
        lblTotalPrice.setText("0.00");

        if (MainScreen.currentUserId <= 0) {
            JOptionPane.showMessageDialog(this, "No user logged in!");
            return;
        }

        try {
            Set<Integer> cartIds = new HashSet<>();
            for (Cart cart : new CartFunctions().getAllCart()) {
                if (cart.isActive() && "Active".equalsIgnoreCase(cart.getStatus())
                        && cart.getPassengerId() == MainScreen.currentUserId) {
                    cartIds.add(cart.getCartId());
                }
            }
            if (cartIds.isEmpty()) return;

            List<CartItem> items = new ArrayList<>();
            for (CartItem item : new CartItemFunctions().getAllCartItem()) {
                if (item.isActive() && cartIds.contains(item.getCartId())) {
                    items.add(item);
                }
            }

            items.sort(Comparator.comparing((CartItem i) -> voyageDate(i), Comparator.nullsLast(Comparator.reverseOrder()))
                    .thenComparing(i -> i.getCartItemId(), Comparator.reverseOrder()));

            BigDecimal total = BigDecimal.ZERO;
            for (CartItem item : items) {
                Voyage voyage = new VoyageFunctions().getVoyageById(item.getVoyageId());
                Route route = voyage != null && voyage.getRouteId() != null ? new RouteFunctions().getRouteById(voyage.getRouteId()) : null;
                TicketType ticketType = new TicketTypeFunctions().getTicketTypeById(item.getTicketTypeId());
                Cabin cabin = new CabinFunctions().getCabinById(item.getCabinId());
                LocalDateTime date = voyage != null ? voyage.getDepartureTime() : null;

                if (item.getUnitPrice() != null) {
                    total = total.add(item.getUnitPrice());
                }

                model.addRow(new Object[]{
                    item.getCartItemId(),
                    route != null ? route.getRouteName() : "-",
                    date != null ? date.toString().replace('T', ' ') : "-",
                    ticketType != null ? ticketType.getTypeName() : "-",
                    cabin != null ? cabin.getDoorNumber() : "-",
                    item.getUnitPrice() != null ? item.getUnitPrice().toPlainString() : "-"
                });
            }
            lblTotalPrice.setText(total.setScale(2, java.math.RoundingMode.HALF_UP).toPlainString());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading cart: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private LocalDateTime voyageDate(CartItem item) {
        try {
            Voyage voyage = new VoyageFunctions().getVoyageById(item.getVoyageId());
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
        btnTicket = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableTicket = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        lblTotalPrice = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        cBoxPaymentMethod = new javax.swing.JComboBox<>();
        btnDecline = new javax.swing.JButton();
        btnPayment1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 730));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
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

        btnTicket.setBackground(new java.awt.Color(0, 102, 153));
        btnTicket.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnTicket.setForeground(new java.awt.Color(255, 255, 255));
        btnTicket.setText("Ticket");
        btnTicket.addActionListener(this::btnTicketActionPerformed);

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
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnLogout, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHome, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTicket, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(130, 130, 130)
                .addComponent(btnHome)
                .addGap(48, 48, 48)
                .addComponent(btnTicket)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 316, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(35, 35, 35)
                .addComponent(btnLogout)
                .addGap(43, 43, 43))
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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 50, 900, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Total Price :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 560, -1, -1));

        lblTotalPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTotalPrice.setForeground(new java.awt.Color(102, 255, 102));
        lblTotalPrice.setText("jLabel2");
        jPanel1.add(lblTotalPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 560, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Payment Method :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 560, -1, -1));

        cBoxPaymentMethod.setBackground(new java.awt.Color(51, 51, 51));
        cBoxPaymentMethod.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel1.add(cBoxPaymentMethod, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 560, 160, -1));

        btnDecline.setBackground(new java.awt.Color(255, 0, 0));
        btnDecline.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnDecline.setForeground(new java.awt.Color(51, 51, 51));
        btnDecline.setText("Decline");
        btnDecline.addActionListener(this::btnDeclineActionPerformed);
        jPanel1.add(btnDecline, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 490, 180, -1));

        btnPayment1.setBackground(new java.awt.Color(0, 204, 0));
        btnPayment1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnPayment1.setForeground(new java.awt.Color(51, 51, 51));
        btnPayment1.setText("Confirm Payment");
        btnPayment1.addActionListener(this::btnPayment1ActionPerformed);
        jPanel1.add(btnPayment1, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 560, -1, -1));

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

    private void btnTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTicketActionPerformed
        // TODO add your handling code here:
        TicketScreen screen = new TicketScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTicketActionPerformed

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

    private void btnDeclineActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeclineActionPerformed
        int row = tableTicket.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select a ticket from the table!");
            return;
        }
        int cartItemId = (int) tableTicket.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to remove this ticket from the cart?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) return;
        try {
            new CartItemFunctions().deleteCartItem(cartItemId);
            loadCart();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not remove ticket: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeclineActionPerformed

    private void btnPayment1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayment1ActionPerformed
        String method = cBoxPaymentMethod.getSelectedItem() != null ? cBoxPaymentMethod.getSelectedItem().toString() : "";
        if (method.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please select a payment method!");
            return;
        }
        if (MainScreen.currentUserId <= 0) {
            JOptionPane.showMessageDialog(this, "No user logged in!");
            return;
        }
        try {
            Integer paymentMethodId = null;
            for (PaymentMethod pm : new PaymentMethodFunctions().getAllPaymentMethod()) {
                if (pm.isActive() && method.equals(pm.getMethodName())) {
                    paymentMethodId = pm.getPaymentMethodId();
                    break;
                }
            }
            if (paymentMethodId == null) {
                JOptionPane.showMessageDialog(this, "Invalid payment method!");
                return;
            }

            java.util.Set<String> existingPnrs = new java.util.HashSet<>();
            for (Ticket t : new TicketFunctions().getAllTicket()) {
                if (t.getPnrCode() != null) existingPnrs.add(t.getPnrCode());
            }
            java.util.Set<String> existingRefs = new java.util.HashSet<>();
            for (Payment p : new functions.PaymentFunctions().getAllPayment()) {
                if (p.getTransactionReference() != null) existingRefs.add(p.getTransactionReference());
            }
            java.util.Set<String> existingInvoices = new java.util.HashSet<>();
            for (Invoice inv : new functions.InvoiceFunctions().getAllInvoice()) {
                if (inv.getInvoiceNumber() != null) existingInvoices.add(inv.getInvoiceNumber());
            }

            int ticketCount = 0;
            database.DatabaseConnection.beginTransaction();
            try {
                for (Cart cart : new CartFunctions().getAllCart()) {
                    if (!cart.isActive() || !"Active".equalsIgnoreCase(cart.getStatus())
                            || cart.getPassengerId() != MainScreen.currentUserId) {
                        continue;
                    }

                    for (CartItem item : new CartItemFunctions().getAllCartItem()) {
                        if (!item.isActive() || item.getCartId() != cart.getCartId()) continue;

                        Ticket ticket = new Ticket();
                        ticket.setVoyageId(item.getVoyageId());
                        ticket.setPassengerId(cart.getPassengerId());
                        ticket.setCabinId(item.getCabinId());
                        ticket.setTicketTypeId(item.getTicketTypeId());
                        ticket.setAgencyId(null);
                        ticket.setPnrCode(generateUniquePnr(existingPnrs));
                        ticket.setSaleDate(java.time.LocalDateTime.now());
                        ticket.setTicketPrice(item.getUnitPrice());
                        ticket.setStatus("Active");
                        ticket.setIsActive(true);
                        int ticketId = database.crud.TicketCRUD.addTicket(ticket);

                        Invoice invoice = new Invoice();
                        invoice.setTicketId(ticketId);
                        invoice.setInvoiceNumber(generateUniqueCode("INV", existingInvoices));
                        invoice.setTotalAmount(item.getUnitPrice());
                        invoice.setIssueDate(java.time.LocalDateTime.now());
                        invoice.setIsActive(true);
                        int invoiceId = database.crud.InvoiceCRUD.addInvoice(invoice);

                        Payment payment = new Payment();
                        payment.setInvoiceId(invoiceId);
                        payment.setPaymentMethodId(paymentMethodId);
                        payment.setPaymentDate(java.time.LocalDateTime.now());
                        payment.setAmount(item.getUnitPrice());
                        payment.setTransactionReference(generateUniqueCode("TXN", existingRefs));
                        payment.setIsActive(true);
                        database.crud.PaymentCRUD.addPayment(payment);

                        database.crud.CartItemCRUD.unactivateCartItem(item.getCartItemId());
                        ticketCount++;
                    }

                    database.crud.CartCRUD.updateCartStatus(cart.getCartId(), "Completed");
                }
                database.DatabaseConnection.commitTransaction();
            } catch (Exception txEx) {
                database.DatabaseConnection.rollbackTransaction();
                throw txEx;
            }

            if (ticketCount == 0) {
                JOptionPane.showMessageDialog(this, "Your cart is empty!");
                return;
            }
            JOptionPane.showMessageDialog(this, "Payment successful! " + ticketCount + " ticket(s) created.");
            loadCart();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Payment failed: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnPayment1ActionPerformed

    private String generateUniquePnr(java.util.Set<String> existing) {
        java.util.Random random = new java.util.Random();
        String pnr;
        do {
            pnr = "PNR" + String.format("%06d", random.nextInt(1000000));
        } while (existing.contains(pnr));
        existing.add(pnr);
        return pnr;
    }

    private String generateUniqueCode(String prefix, java.util.Set<String> existing) {
        java.util.Random random = new java.util.Random();
        String code;
        do {
            code = prefix + String.format("%08d", random.nextInt(100000000));
        } while (existing.contains(code));
        existing.add(code);
        return code;
    }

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
        java.awt.EventQueue.invokeLater(() -> new CartScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnDecline;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnPayment1;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnTicket;
    private javax.swing.JComboBox<String> cBoxPaymentMethod;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTotalPrice;
    private javax.swing.JTable tableTicket;
    // End of variables declaration//GEN-END:variables
}
