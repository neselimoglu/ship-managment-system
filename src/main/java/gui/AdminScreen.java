
package gui;

public class AdminScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminScreen.class.getName());

    
    public AdminScreen() {
        initComponents();
        this.setLocationRelativeTo(null);

    }

    private void openScreen(javax.swing.JFrame screen) {
        screen.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        screen.setLocationRelativeTo(this);
        screen.setVisible(true);
        if (screen.isDisplayable()) {
            this.dispose();
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        labelHeader = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btnRegionandCountry = new javax.swing.JButton();
        btnPortanTerminal = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        btnShipModelInventory = new javax.swing.JButton();
        btnCabinandCapacityManagement = new javax.swing.JButton();
        btnShipMaintenanceTracking = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        btnRoutePlanningCenter = new javax.swing.JButton();
        btnVoyageScheduleManagement = new javax.swing.JButton();
        btnVoyageQuotaandnventoryManagement = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        btnCustomerRelations = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btnPricingRules = new javax.swing.JButton();
        btnAgencyandPaymentManagement = new javax.swing.JButton();
        btnFinancialReportingandSummary = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        btnPersonnelandCrewManagement = new javax.swing.JButton();
        btnAdminADD = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(19, 41, 61));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(19, 41, 61)));
        jPanel3.setPreferredSize(new java.awt.Dimension(1200, 60));

        labelHeader.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelHeader.setForeground(new java.awt.Color(255, 255, 255));
        labelHeader.setText("ADMIN PANEL");

        jButton1.setBackground(new java.awt.Color(165, 42, 52));
        jButton1.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("🚪 Logout");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(jButton1)
                .addGap(406, 406, 406)
                .addComponent(labelHeader)
                .addContainerGap(541, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelHeader, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(0, 8, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1200, 60));

        jPanel2.setBackground(new java.awt.Color(232, 241, 242));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(232, 241, 242)));
        jPanel2.setPreferredSize(new java.awt.Dimension(1200, 640));

        jPanel4.setBackground(new java.awt.Color(218, 227, 233));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel4.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel4.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel4.setPreferredSize(new java.awt.Dimension(560, 260));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Geography & Port Management");

        btnRegionandCountry.setBackground(new java.awt.Color(0, 100, 148));
        btnRegionandCountry.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRegionandCountry.setForeground(new java.awt.Color(255, 255, 255));
        btnRegionandCountry.setText("Region & Country Management");
        btnRegionandCountry.setFocusPainted(false);
        btnRegionandCountry.addActionListener(this::btnRegionandCountryActionPerformed);

        btnPortanTerminal.setBackground(new java.awt.Color(0, 100, 148));
        btnPortanTerminal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPortanTerminal.setForeground(new java.awt.Color(255, 255, 255));
        btnPortanTerminal.setText("Port & Terminal Management");
        btnPortanTerminal.setFocusPainted(false);
        btnPortanTerminal.addActionListener(this::btnPortanTerminalActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(btnRegionandCountry)
                    .addComponent(btnPortanTerminal))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRegionandCountry)
                .addGap(18, 18, 18)
                .addComponent(btnPortanTerminal)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(218, 227, 233));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel5.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel5.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel5.setPreferredSize(new java.awt.Dimension(560, 260));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Fleet Management");

        btnShipModelInventory.setBackground(new java.awt.Color(0, 100, 148));
        btnShipModelInventory.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnShipModelInventory.setForeground(new java.awt.Color(255, 255, 255));
        btnShipModelInventory.setText("Ship & Model Inventory");
        btnShipModelInventory.setFocusPainted(false);
        btnShipModelInventory.addActionListener(this::btnShipModelInventoryActionPerformed);

        btnCabinandCapacityManagement.setBackground(new java.awt.Color(0, 100, 148));
        btnCabinandCapacityManagement.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCabinandCapacityManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnCabinandCapacityManagement.setText("Cabin & Capacity Management");
        btnCabinandCapacityManagement.setFocusPainted(false);
        btnCabinandCapacityManagement.addActionListener(this::btnCabinandCapacityManagementActionPerformed);

        btnShipMaintenanceTracking.setBackground(new java.awt.Color(0, 100, 148));
        btnShipMaintenanceTracking.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnShipMaintenanceTracking.setForeground(new java.awt.Color(255, 255, 255));
        btnShipMaintenanceTracking.setText("Ship Maintenance Tracking");
        btnShipMaintenanceTracking.setFocusPainted(false);
        btnShipMaintenanceTracking.addActionListener(this::btnShipMaintenanceTrackingActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel3)
                    .addComponent(btnShipModelInventory)
                    .addComponent(btnCabinandCapacityManagement)
                    .addComponent(btnShipMaintenanceTracking))
                .addContainerGap(237, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnShipModelInventory)
                .addGap(18, 18, 18)
                .addComponent(btnCabinandCapacityManagement)
                .addGap(18, 18, 18)
                .addComponent(btnShipMaintenanceTracking)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(218, 227, 233));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel6.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel6.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel6.setPreferredSize(new java.awt.Dimension(560, 260));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Route & Voyage");

        btnRoutePlanningCenter.setBackground(new java.awt.Color(0, 100, 148));
        btnRoutePlanningCenter.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRoutePlanningCenter.setForeground(new java.awt.Color(255, 255, 255));
        btnRoutePlanningCenter.setText("Route Planning Center");
        btnRoutePlanningCenter.setFocusPainted(false);
        btnRoutePlanningCenter.addActionListener(this::btnRoutePlanningCenterActionPerformed);

        btnVoyageScheduleManagement.setBackground(new java.awt.Color(0, 100, 148));
        btnVoyageScheduleManagement.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnVoyageScheduleManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnVoyageScheduleManagement.setText("Voyage Schedule Management");
        btnVoyageScheduleManagement.setFocusPainted(false);
        btnVoyageScheduleManagement.addActionListener(this::btnVoyageScheduleManagementActionPerformed);

        btnVoyageQuotaandnventoryManagement.setBackground(new java.awt.Color(0, 100, 148));
        btnVoyageQuotaandnventoryManagement.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnVoyageQuotaandnventoryManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnVoyageQuotaandnventoryManagement.setText("Voyage Quota & Inventory Management");
        btnVoyageQuotaandnventoryManagement.setFocusPainted(false);
        btnVoyageQuotaandnventoryManagement.addActionListener(this::btnVoyageQuotaandnventoryManagementActionPerformed);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(btnRoutePlanningCenter)
                    .addComponent(btnVoyageScheduleManagement)
                    .addComponent(btnVoyageQuotaandnventoryManagement))
                .addContainerGap(153, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRoutePlanningCenter)
                .addGap(18, 18, 18)
                .addComponent(btnVoyageScheduleManagement)
                .addGap(18, 18, 18)
                .addComponent(btnVoyageQuotaandnventoryManagement)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(218, 227, 233));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel7.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel7.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel7.setPreferredSize(new java.awt.Dimension(560, 260));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Customer & Operations");

        btnCustomerRelations.setBackground(new java.awt.Color(0, 100, 148));
        btnCustomerRelations.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCustomerRelations.setForeground(new java.awt.Color(255, 255, 255));
        btnCustomerRelations.setText("Customer Relations");
        btnCustomerRelations.setFocusPainted(false);
        btnCustomerRelations.addActionListener(this::btnCustomerRelationsActionPerformed);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(btnCustomerRelations))
                .addContainerGap(341, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCustomerRelations)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(218, 227, 233));
        jPanel8.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel8.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel8.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel8.setPreferredSize(new java.awt.Dimension(560, 260));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Finance & Rules");

        btnPricingRules.setBackground(new java.awt.Color(0, 100, 148));
        btnPricingRules.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPricingRules.setForeground(new java.awt.Color(255, 255, 255));
        btnPricingRules.setText("Pricing Rules");
        btnPricingRules.setFocusPainted(false);
        btnPricingRules.addActionListener(this::btnPricingRulesActionPerformed);

        btnAgencyandPaymentManagement.setBackground(new java.awt.Color(0, 100, 148));
        btnAgencyandPaymentManagement.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAgencyandPaymentManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnAgencyandPaymentManagement.setText("Agency & Payment Management");
        btnAgencyandPaymentManagement.setFocusPainted(false);
        btnAgencyandPaymentManagement.addActionListener(this::btnAgencyandPaymentManagementActionPerformed);

        btnFinancialReportingandSummary.setBackground(new java.awt.Color(0, 100, 148));
        btnFinancialReportingandSummary.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnFinancialReportingandSummary.setForeground(new java.awt.Color(255, 255, 255));
        btnFinancialReportingandSummary.setText("Financial Reporting & Summary");
        btnFinancialReportingandSummary.setFocusPainted(false);
        btnFinancialReportingandSummary.addActionListener(this::btnFinancialReportingandSummaryActionPerformed);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addComponent(btnPricingRules)
                    .addComponent(btnAgencyandPaymentManagement)
                    .addComponent(btnFinancialReportingandSummary))
                .addContainerGap(224, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPricingRules)
                .addGap(18, 18, 18)
                .addComponent(btnAgencyandPaymentManagement)
                .addGap(18, 18, 18)
                .addComponent(btnFinancialReportingandSummary)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel9.setBackground(new java.awt.Color(218, 227, 233));
        jPanel9.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel9.setMaximumSize(new java.awt.Dimension(560, 260));
        jPanel9.setMinimumSize(new java.awt.Dimension(560, 260));
        jPanel9.setPreferredSize(new java.awt.Dimension(560, 260));

        btnPersonnelandCrewManagement.setBackground(new java.awt.Color(0, 100, 148));
        btnPersonnelandCrewManagement.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnPersonnelandCrewManagement.setForeground(new java.awt.Color(255, 255, 255));
        btnPersonnelandCrewManagement.setText("Personnel & Crew Management");
        btnPersonnelandCrewManagement.setFocusPainted(false);
        btnPersonnelandCrewManagement.addActionListener(this::btnPersonnelandCrewManagementActionPerformed);

        btnAdminADD.setBackground(new java.awt.Color(0, 100, 148));
        btnAdminADD.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnAdminADD.setForeground(new java.awt.Color(255, 255, 255));
        btnAdminADD.setText("Admin Add Screen");
        btnAdminADD.setFocusPainted(false);
        btnAdminADD.addActionListener(this::btnAdminADDActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Human Resources");

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5)
                    .addComponent(btnPersonnelandCrewManagement)
                    .addComponent(btnAdminADD))
                .addContainerGap(231, Short.MAX_VALUE))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnPersonnelandCrewManagement)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnAdminADD)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 584, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(26, 26, 26)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(27, 27, 27)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(10, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, -1, 640));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1200, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 700, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegionandCountryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegionandCountryActionPerformed
        openScreen(new RegionCountryScreen());
    }//GEN-LAST:event_btnRegionandCountryActionPerformed

    private void btnPortanTerminalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPortanTerminalActionPerformed
        openScreen(new PortTypeScreen());
    }//GEN-LAST:event_btnPortanTerminalActionPerformed

    private void btnShipModelInventoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShipModelInventoryActionPerformed
        openScreen(new ShipModelsScreen());
    }//GEN-LAST:event_btnShipModelInventoryActionPerformed

    private void btnCabinandCapacityManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCabinandCapacityManagementActionPerformed
        openScreen(new CabinTypeScreen());
    }//GEN-LAST:event_btnCabinandCapacityManagementActionPerformed

    private void btnShipMaintenanceTrackingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShipMaintenanceTrackingActionPerformed
        openScreen(new ShipMaintenanceScreen());
    }//GEN-LAST:event_btnShipMaintenanceTrackingActionPerformed

    private void btnRoutePlanningCenterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRoutePlanningCenterActionPerformed
        openScreen(new RouteScreen());
    }//GEN-LAST:event_btnRoutePlanningCenterActionPerformed

    private void btnVoyageScheduleManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoyageScheduleManagementActionPerformed
        openScreen(new VoyageManageScreen());
    }//GEN-LAST:event_btnVoyageScheduleManagementActionPerformed

    private void btnCustomerRelationsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCustomerRelationsActionPerformed
        openScreen(new PassangerScreen());
    }//GEN-LAST:event_btnCustomerRelationsActionPerformed

    private void btnVoyageQuotaandnventoryManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoyageQuotaandnventoryManagementActionPerformed
        openScreen(new TicketManageScreen());
    }//GEN-LAST:event_btnVoyageQuotaandnventoryManagementActionPerformed

    private void btnPersonnelandCrewManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPersonnelandCrewManagementActionPerformed
        openScreen(new HumanResourcesScreen());
    }//GEN-LAST:event_btnPersonnelandCrewManagementActionPerformed

    private void btnPricingRulesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPricingRulesActionPerformed
        openScreen(new PassangerTicketTypeScreen());
    }//GEN-LAST:event_btnPricingRulesActionPerformed

    private void btnAgencyandPaymentManagementActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgencyandPaymentManagementActionPerformed
        openScreen(new AgencyPaymentScreen());
    }//GEN-LAST:event_btnAgencyandPaymentManagementActionPerformed

    private void btnFinancialReportingandSummaryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinancialReportingandSummaryActionPerformed
        openScreen(new FinancialScreen());
    }//GEN-LAST:event_btnFinancialReportingandSummaryActionPerformed

    private void btnAdminADDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdminADDActionPerformed
        openScreen(new AdminManageScreen());
    }//GEN-LAST:event_btnAdminADDActionPerformed
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        MainScreen.currentUserId = -1;
        LoginScreen screen = new LoginScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    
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

        
        java.awt.EventQueue.invokeLater(() -> new AdminScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdminADD;
    private javax.swing.JButton btnAgencyandPaymentManagement;
    private javax.swing.JButton btnCabinandCapacityManagement;
    private javax.swing.JButton btnCustomerRelations;
    private javax.swing.JButton btnFinancialReportingandSummary;
    private javax.swing.JButton btnPersonnelandCrewManagement;
    private javax.swing.JButton btnPortanTerminal;
    private javax.swing.JButton btnPricingRules;
    private javax.swing.JButton btnRegionandCountry;
    private javax.swing.JButton btnRoutePlanningCenter;
    private javax.swing.JButton btnShipMaintenanceTracking;
    private javax.swing.JButton btnShipModelInventory;
    private javax.swing.JButton btnVoyageQuotaandnventoryManagement;
    private javax.swing.JButton btnVoyageScheduleManagement;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JLabel labelHeader;
    // End of variables declaration//GEN-END:variables
}
