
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

public class CartScreen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CartScreen.class.getName());

    
    public CartScreen() {
        initComponents();
        this.setResizable(false);
        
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
            List<Object[]> rows = new ArrayList<>(database.SelectAllMethodsCRUD.getUserCart(MainScreen.currentUserId));
            rows.sort((a, b) -> String.valueOf(b[2]).compareTo(String.valueOf(a[2])));

            BigDecimal total = BigDecimal.ZERO;
            for (Object[] row : rows) {
                if (row[5] instanceof BigDecimal) {
                    total = total.add((BigDecimal) row[5]);
                }
                model.addRow(new Object[]{
                    row[0],
                    row[1] != null ? row[1] : "-",
                    row[2] != null ? row[2] : "-",
                    row[3] != null ? row[3] : "-",
                    row[4] != null ? row[4] : "-",
                    row[5] != null ? row[5].toString() : "-"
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

        jPanel1.setBackground(new java.awt.Color(232, 241, 242));
        jPanel1.setMaximumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(19, 41, 61)));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 700));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnHome.setBackground(new java.awt.Color(0, 100, 148));
        btnHome.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnHome.setForeground(new java.awt.Color(232, 241, 242));
        btnHome.setText("🏠 Home");
        btnHome.addActionListener(this::btnHomeActionPerformed);

        btnTicket.setBackground(new java.awt.Color(0, 100, 148));
        btnTicket.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnTicket.setForeground(new java.awt.Color(232, 241, 242));
        btnTicket.setText("🎟 Tickets");
        btnTicket.addActionListener(this::btnTicketActionPerformed);

        btnProfile.setBackground(new java.awt.Color(19, 41, 61));
        btnProfile.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnProfile.setForeground(new java.awt.Color(232, 241, 242));
        btnProfile.setText("👤 Profile");
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnLogout.setBackground(new java.awt.Color(165, 42, 52));
        btnLogout.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("🚪 Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(btnLogout, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnHome, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTicket, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(btnHome)
                .addGap(18, 18, 18)
                .addComponent(btnTicket)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 484, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(18, 18, 18)
                .addComponent(btnLogout)
                .addGap(25, 25, 25))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, -1));

        tableTicket.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableTicket.setForeground(new java.awt.Color(19, 41, 61));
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
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Total Price :");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 560, -1, -1));

        lblTotalPrice.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTotalPrice.setForeground(new java.awt.Color(0, 100, 148));
        lblTotalPrice.setText("2300");
        jPanel1.add(lblTotalPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 560, -1, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Payment Method :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 560, -1, -1));

        cBoxPaymentMethod.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxPaymentMethod.setForeground(new java.awt.Color(19, 41, 61));
        jPanel1.add(cBoxPaymentMethod, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 560, 160, -1));

        btnDecline.setBackground(new java.awt.Color(214, 56, 68));
        btnDecline.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnDecline.setForeground(new java.awt.Color(255, 255, 255));
        btnDecline.setText("Decline");
        btnDecline.addActionListener(this::btnDeclineActionPerformed);
        jPanel1.add(btnDecline, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 610, 180, -1));

        btnPayment1.setBackground(new java.awt.Color(16, 145, 105));
        btnPayment1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPayment1.setForeground(new java.awt.Color(255, 255, 255));
        btnPayment1.setText("Confirm Payment");
        btnPayment1.addActionListener(this::btnPayment1ActionPerformed);
        jPanel1.add(btnPayment1, new org.netbeans.lib.awtextra.AbsoluteConstraints(970, 560, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        MainScreen screen = new MainScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTicketActionPerformed
        TicketScreen screen = new TicketScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTicketActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        RegisterScreen screen = new RegisterScreen("Profile", "Main");
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        MainScreen.currentUserId = -1;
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

            List<Object[]> cartRows = database.SelectAllMethodsCRUD.getUserCart(MainScreen.currentUserId);

            java.util.Set<Integer> checkedVoyageIds = new java.util.HashSet<>();
            for (Object[] row : cartRows) {
                int voyageId = ((Number) row[7]).intValue();
                if (!checkedVoyageIds.add(voyageId)) continue;
                classes.Voyage voyage = new functions.VoyageFunctions().getVoyageById(voyageId);
                if (voyage == null || !voyage.isActive()
                        || !"Scheduled".equalsIgnoreCase(voyage.getStatus())
                        || voyage.getDepartureTime() == null
                        || voyage.getDepartureTime().isBefore(java.time.LocalDateTime.now())) {
                    JOptionPane.showMessageDialog(this, "One or more voyages in your cart are no longer available for booking!");
                    return;
                }
            }

            int ticketCount = 0;
            database.DatabaseConnection.beginTransaction();
            try {
                java.util.Set<Integer> completedCartIds = new java.util.HashSet<>();
                for (Object[] row : cartRows) {
                    int cartItemId = ((Number) row[0]).intValue();
                    int cartId = ((Number) row[6]).intValue();
                    java.math.BigDecimal unitPrice = row[5] instanceof java.math.BigDecimal
                            ? (java.math.BigDecimal) row[5]
                            : new java.math.BigDecimal(String.valueOf(row[5]));

                    Ticket ticket = new Ticket();
                    ticket.setVoyageId(((Number) row[7]).intValue());
                    ticket.setPassengerId(MainScreen.currentUserId);
                    ticket.setCabinId(((Number) row[8]).intValue());
                    ticket.setTicketTypeId(((Number) row[9]).intValue());
                    ticket.setAgencyId(null);
                    ticket.setPnrCode(generateUniquePnr(existingPnrs));
                    ticket.setSaleDate(java.time.LocalDateTime.now());
                    ticket.setTicketPrice(unitPrice);
                    ticket.setStatus("Active");
                    ticket.setIsActive(true);
                    if (!new TicketFunctions().validateTicketForSale(ticket)) {
                        throw new java.sql.SQLException("Ticket validation failed for cart item " + cartItemId);
                    }
                    int ticketId = new TicketFunctions().addTicket(ticket);

                    Invoice invoice = new Invoice();
                    invoice.setTicketId(ticketId);
                    invoice.setInvoiceNumber(generateUniqueCode("INV", existingInvoices));
                    invoice.setTotalAmount(unitPrice);
                    invoice.setIssueDate(java.time.LocalDateTime.now());
                    invoice.setIsActive(true);
                    int invoiceId = new functions.InvoiceFunctions().addInvoice(invoice);

                    java.math.BigDecimal expectedPrice = recomputeItemPrice(
                            ((Number) row[8]).intValue(),
                            ((Number) row[9]).intValue(),
                            ((Number) row[10]).intValue());
                    if (expectedPrice == null) {
                        throw new java.sql.SQLException("Could not verify item price for cart item " + cartItemId);
                    }

                    Payment payment = new Payment();
                    payment.setInvoiceId(invoiceId);
                    payment.setPaymentMethodId(paymentMethodId);
                    payment.setPaymentDate(java.time.LocalDateTime.now());
                    payment.setAmount(unitPrice);
                    payment.setTransactionReference(generateUniqueCode("TXN", existingRefs));
                    payment.setIsActive(true);
                    if (!new functions.PaymentFunctions().verifyPaymentAmount(payment, expectedPrice.doubleValue())) {
                        throw new java.sql.SQLException("Payment amount does not match current item price for cart item " + cartItemId);
                    }
                    new functions.PaymentFunctions().addPayment(payment);

                    new CartItemFunctions().unactivateCartItem(cartItemId);
                    completedCartIds.add(cartId);
                    ticketCount++;
                }
                for (int cartId : completedCartIds) {
                    new CartFunctions().updateCartStatus(cartId, "Completed");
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

    private java.math.BigDecimal recomputeItemPrice(int cabinId, int ticketTypeId, int passengerTypeId) throws java.sql.SQLException {
        classes.Cabin cabin = new functions.CabinFunctions().getCabinById(cabinId);
        classes.CabinType cabinType = (cabin != null && cabin.getCabinTypeId() != null)
                ? new functions.CabinTypeFunctions().getCabinTypeById(cabin.getCabinTypeId()) : null;
        classes.TicketType ticketType = new functions.TicketTypeFunctions().getTicketTypeById(ticketTypeId);
        classes.PassengerType paxType = new functions.PassengerTypeFunctions().getPassengerTypeById(passengerTypeId);
        if (cabinType == null || ticketType == null || paxType == null
                || cabinType.getBasePrice() == null || ticketType.getPriceMultiplier() == null
                || paxType.getDiscountRate() == null) {
            return null;
        }
        return cabinType.getBasePrice()
                .multiply(ticketType.getPriceMultiplier())
                .multiply(java.math.BigDecimal.ONE.subtract(
                        paxType.getDiscountRate().divide(java.math.BigDecimal.valueOf(100))))
                .setScale(2, java.math.RoundingMode.HALF_UP);
    }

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
