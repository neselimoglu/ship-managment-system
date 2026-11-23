
package gui;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class FinancialScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FinancialScreen.class.getName());
    private LocalDate filterStartDate = null;
    private LocalDate filterEndDate = null;
    private int selectedVoyageFilterId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    
    public FinancialScreen() {
        initComponents();
        refreshDashboard();
        setupListeners();
        jTable1.setDefaultEditor(Object.class, null);
        tableInvoice.setDefaultEditor(Object.class, null);
        tablePayment.setDefaultEditor(Object.class, null);
        this.setLocationRelativeTo(null);
    }

    private boolean inDateRange(LocalDateTime dateTime) {
        if (dateTime == null) return true;
        LocalDate d = dateTime.toLocalDate();
        if (filterStartDate != null && d.isBefore(filterStartDate)) return false;
        if (filterEndDate != null && d.isAfter(filterEndDate)) return false;
        return true;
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

    private void refreshDashboard() {
        try {
            javax.swing.table.DefaultTableModel voyageModel = new javax.swing.table.DefaultTableModel();
            voyageModel.setColumnIdentifiers(new String[]{"Voyage ID", "Route", "Ship", "Revenue", "Tickets", "System Status"});

            List<Object[]> revenueRows = database.SelectAllMethodsCRUD.screenFinancialVoyageRevenue(true, filterStartDate, filterEndDate);
            for (Object[] row : revenueRows) {
                voyageModel.addRow(new Object[]{
                    row[0], row[1], row[2], row[4], row[5],
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Inactive"
                });
            }
            jTable1.setModel(voyageModel);

            Object[] summary = database.SelectAllMethodsCRUD.screenFinancialTotalSummary(true, filterStartDate, filterEndDate);
            if (summary != null) {
                labelRevenue.setText(summary[0] != null ? summary[0].toString() : "0");
                labelTickets.setText(summary[1] != null ? summary[1].toString() : "0");
            } else {
                labelRevenue.setText("0");
                labelTickets.setText("0");
            }

            javax.swing.table.DefaultTableModel invoiceModel = new javax.swing.table.DefaultTableModel();
            invoiceModel.setColumnIdentifiers(new String[]{"Invoice ID", "Invoice No", "Ticket ID", "Amount", "Issue Date", "System Status"});
            List<Object[]> invoiceRows = database.SelectAllMethodsCRUD.screenFinancialInvoice(true, filterStartDate, filterEndDate);
            for (Object[] row : invoiceRows) {
                if (selectedVoyageFilterId != -1 && ((Number) row[7]).intValue() != selectedVoyageFilterId) continue;
                invoiceModel.addRow(new Object[]{
                    row[0], row[1], row[5], row[2], fmtTs(row[3]),
                    Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            tableInvoice.setModel(invoiceModel);

            javax.swing.table.DefaultTableModel paymentModel = new javax.swing.table.DefaultTableModel();
            paymentModel.setColumnIdentifiers(new String[]{"Payment ID", "Invoice ID", "Method", "Amount", "Payment Date", "Reference", "System Status"});
            List<Object[]> paymentRows = database.SelectAllMethodsCRUD.screenFinancialPayment(true, filterStartDate, filterEndDate);
            for (Object[] row : paymentRows) {
                if (selectedVoyageFilterId != -1 && ((Number) row[7]).intValue() != selectedVoyageFilterId) continue;
                paymentModel.addRow(new Object[]{
                    row[0], row[6], row[5], row[1], fmtTs(row[2]), row[3],
                    Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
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

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtEndDate = new javax.swing.JFormattedTextField();
        txtStartDate = new javax.swing.JFormattedTextField();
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
        jPanel1 = new javax.swing.JPanel();
        btnFilter = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel3.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(232, 241, 242));
        jPanel2.setPreferredSize(new java.awt.Dimension(1000, 700));

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jTable1.setForeground(new java.awt.Color(19, 41, 61));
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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Voyage");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Start Date");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("End Date");

        txtEndDate.setForeground(new java.awt.Color(19, 41, 61));
        txtEndDate.setFont(new java.awt.Font("Segoe UI", 0, 18));

        txtEndDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtEndDateKeyTyped(evt);
            }
        });

        txtStartDate.setForeground(new java.awt.Color(19, 41, 61));
        txtStartDate.setFont(new java.awt.Font("Segoe UI", 0, 18));

        txtStartDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtStartDateKeyTyped(evt);
            }
        });

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Total Revenue");

        labelRevenue.setFont(new java.awt.Font("Segoe UI", 0, 18));

        labelRevenue.setForeground(new java.awt.Color(19, 41, 61));
        labelRevenue.setText("NUMBER");

        labelTickets.setFont(new java.awt.Font("Segoe UI", 0, 18));

        labelTickets.setForeground(new java.awt.Color(19, 41, 61));
        labelTickets.setText("NUMBER");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Total Tickets");

        tablePayment.setFont(new java.awt.Font("Segoe UI", 0, 18));

        tablePayment.setForeground(new java.awt.Color(19, 41, 61));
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

        tableInvoice.setFont(new java.awt.Font("Segoe UI", 0, 18));

        tableInvoice.setForeground(new java.awt.Color(19, 41, 61));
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

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel7.setForeground(new java.awt.Color(19, 41, 61));
        jLabel7.setText("Payment");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18));

        jLabel8.setForeground(new java.awt.Color(19, 41, 61));
        jLabel8.setText("Invoice");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 566, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel5))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(74, 74, 74)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4))
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelTickets)
                            .addComponent(labelRevenue)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(42, 42, 42))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(360, 360, 360)
                        .addComponent(jLabel5))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(39, 39, 39)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(56, 56, 56)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtStartDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4)
                                    .addComponent(labelRevenue))
                                .addGap(8, 8, 8)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtEndDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel6)
                                    .addComponent(labelTickets)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(24, 24, 24)
                                .addComponent(jLabel7)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(43, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 0, 1050, 700));

        jPanel1.setBackground(new java.awt.Color(19, 41, 61));
        jPanel1.setPreferredSize(new java.awt.Dimension(200, 700));

        btnFilter.setBackground(new java.awt.Color(0, 100, 148));
        btnFilter.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18));

        btnFilter.setForeground(new java.awt.Color(255, 255, 255));
        btnFilter.setText("☰  Filter");
        btnFilter.addActionListener(this::btnFilterActionPerformed);

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18));

        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnFilter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(27, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(btnBack)
                .addGap(28, 28, 28)
                .addComponent(btnFilter)
                .addContainerGap(585, Short.MAX_VALUE))
        );

        jPanel3.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 150, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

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

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        AdminScreen screen = new AdminScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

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

        
        java.awt.EventQueue.invokeLater(() -> new FinancialScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnFilter;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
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
