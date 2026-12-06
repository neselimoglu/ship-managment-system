
package gui;

import classes.Ship;
import classes.ShipMaintenance;
import functions.ShipFunctions;
import functions.ShipMaintenanceFunctions;
import java.util.List;

public class ShipMaintenanceScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ShipMaintenanceScreen.class.getName());
    private int selectedShipFilterId = -1;
    private List<Ship> ships;
    private List<ShipMaintenance> maintenances;
    private javax.swing.JTable lastSelectedTable = null;

    
    public ShipMaintenanceScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        tableShip.setDefaultEditor(Object.class, null);
        tableMaintenance.setDefaultEditor(Object.class, null);
        loadTables();
        setupListeners();
        try {
            javax.swing.text.MaskFormatter dateMask = new javax.swing.text.MaskFormatter("####-##-##");
            dateMask.setPlaceholderCharacter('_');
            dateMask.install(txtDate);
        } catch (java.text.ParseException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
            javax.swing.JOptionPane.showMessageDialog(this, "Error configuring date field: " + ex.getMessage());
        }
    }

    private void loadTables() {
        loadShipTable();
        loadMaintenanceTable(-1);
    }

    private void loadShipTable() {
        try {
            javax.swing.table.DefaultTableModel shipModel = new javax.swing.table.DefaultTableModel();
            shipModel.setColumnIdentifiers(new String[]{"Ship ID", "Ship Name", "Registry Number", "Status"});

            ShipFunctions shipF = new ShipFunctions();
            ships = shipF.getAllShip();

            for (Ship s : ships) {
                if (matchesStatusFilter(s.isActive())) {
                    shipModel.addRow(new Object[]{
                        s.getShipId(),
                        s.getShipName(),
                        s.getRegistryNumber(),
                        s.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tableShip.setModel(shipModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading ships: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void loadMaintenanceTable(int filterShipId) {
        try {
            javax.swing.table.DefaultTableModel maintenanceModel = new javax.swing.table.DefaultTableModel();
            maintenanceModel.setColumnIdentifiers(new String[]{"Maintenance ID", "Ship Name", "Date", "Description", "Cost", "System Status"});

            List<Object[]> maintenanceRows = database.SelectAllMethodsCRUD.screenShipMaintenance(activeFilter());
            for (Object[] row : maintenanceRows) {
                if (filterShipId != -1 && ((Number) row[6]).intValue() != filterShipId) {
                    continue;
                }
                maintenanceModel.addRow(new Object[]{
                    row[0],
                    row[5],
                    row[1],
                    row[2],
                    row[3],
                    Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            tableMaintenance.setModel(maintenanceModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading maintenance records: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void setupListeners() {
        tableShip.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableShip.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedShipId = Integer.parseInt(tableShip.getValueAt(selectedRow, 0).toString());

                    if (selectedShipFilterId == clickedShipId) {
                        selectedShipFilterId = -1;
                        tableShip.clearSelection();
                        loadMaintenanceTable(-1);
                    } else {
                        selectedShipFilterId = clickedShipId;
                        loadMaintenanceTable(selectedShipFilterId);
                    }

                    tableMaintenance.clearSelection();
                    txtDate.setText("");
                    txtDescription.setText("");
                    txtCost.setText("");
                }
            }
        });

        tableMaintenance.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableMaintenance.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    String desc = tableMaintenance.getValueAt(selectedRow, 3).toString();

                    if (tableMaintenance.isRowSelected(selectedRow) && desc.equals(txtDescription.getText())) {
                        tableMaintenance.clearSelection();
                        lastSelectedTable = null;
                        txtDate.setText("");
                        txtDescription.setText("");
                        txtCost.setText("");
                    } else {
                        lastSelectedTable = tableMaintenance;
                        String shipName = String.valueOf(tableMaintenance.getValueAt(selectedRow, 1));
                        for (int i = 0; i < tableShip.getRowCount(); i++) {
                            if (shipName.equals(String.valueOf(tableShip.getValueAt(i, 1)))) {
                                tableShip.setRowSelectionInterval(i, i);
                                tableShip.scrollRectToVisible(tableShip.getCellRect(i, 0, true));
                                selectedShipFilterId = Integer.parseInt(String.valueOf(tableShip.getValueAt(i, 0)));
                                break;
                            }
                        }
                        txtDate.setText(tableMaintenance.getValueAt(selectedRow, 2).toString());
                        txtDescription.setText(tableMaintenance.getValueAt(selectedRow, 3).toString());
                        txtCost.setText(tableMaintenance.getValueAt(selectedRow, 4).toString());
                    }
                }
            }
        });
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableShip = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableMaintenance = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtDescription = new javax.swing.JTextArea();
        txtCost = new javax.swing.JTextField();
        txtDate = new javax.swing.JFormattedTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnAdd.setBackground(new java.awt.Color(32, 150, 95));
        btnAdd.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("✚ Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnSoftDelete.setBackground(new java.awt.Color(210, 130, 40));
        btnSoftDelete.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnSoftDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnSoftDelete.setText("<html><center>⊘ Soft<br>Delete</center></html>");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);

        btnDelete.setBackground(new java.awt.Color(205, 65, 75));
        btnDelete.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("✖ Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(36, 123, 160));
        btnUpdate.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("✎ Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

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

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(45, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkAll)
                        .addComponent(checkActive)
                        .addComponent(checkInactive)
                        .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(40, 40, 40))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(btnBack)
                .addGap(64, 64, 64)
                .addComponent(jLabel7)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(77, 77, 77)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(155, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Ships");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Maintenance");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 590, -1));

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        tableShip.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableShip.setForeground(new java.awt.Color(19, 41, 61));
        tableShip.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableShip);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 70, 950, 210));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        tableMaintenance.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableMaintenance.setForeground(new java.awt.Color(19, 41, 61));
        tableMaintenance.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableMaintenance);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 960, 220));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Date:");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 610, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Description:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 620, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Cost:");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 620, -1, -1));

        jScrollPane3.setForeground(new java.awt.Color(19, 41, 61));

        txtDescription.setColumns(20);
        txtDescription.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtDescription.setRows(5);
        jScrollPane3.setViewportView(txtDescription);

        jPanel3.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 620, 350, 60));

        txtCost.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCost.setForeground(new java.awt.Color(19, 41, 61));
        txtCost.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCostKeyTyped(evt);
            }
        });
        jPanel3.add(txtCost, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 620, 130, -1));

        txtDate.setForeground(new java.awt.Color(19, 41, 61));
        txtDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel3.add(txtDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 620, 130, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, -1, -1));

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

    private void txtCostKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCostKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtCostKeyTyped

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String dateStr = txtDate.getText().replace("_", "").trim();
    String desc = txtDescription.getText().trim();
    String costStr = txtCost.getText().trim();
    int selectedShipRow = tableShip.getSelectedRow();

    if (selectedShipRow == -1 || dateStr.length() != 10 || desc.isEmpty() || costStr.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Please select a ship from the table and fill all fields!");
        return;
    }

    try {
        int shipId = Integer.parseInt(tableShip.getValueAt(selectedShipRow, 0).toString());
        java.time.LocalDate newDate = java.time.LocalDate.parse(dateStr);
        
        ShipMaintenanceFunctions mainF = new ShipMaintenanceFunctions();
        
        List<ShipMaintenance> allMain = mainF.getAllShipMaintenance();
        for (ShipMaintenance m : allMain) {
            if (m.getShipId() == shipId && m.getMaintenanceDate().equals(newDate) && m.getDescription().equalsIgnoreCase(desc)) {
                javax.swing.JOptionPane.showMessageDialog(this, "This maintenance record already exists for the selected ship on this date!");
                return;
            }
        }

        ShipMaintenance newMain = new ShipMaintenance();
        newMain.setShipId(shipId);
        newMain.setMaintenanceDate(newDate);
        newMain.setDescription(desc);
        newMain.setCost(new java.math.BigDecimal(costStr));
        newMain.setIsActive(true);

        mainF.addShipMaintenance(newMain);
        
        loadShipTable();
        selectedShipFilterId = shipId;
        loadMaintenanceTable(selectedShipFilterId);
        
        for (int i = 0; i < tableShip.getRowCount(); i++) {
            if (Integer.parseInt(tableShip.getValueAt(i, 0).toString()) == shipId) {
                tableShip.setRowSelectionInterval(i, i);
                break;
            }
        }
        
        txtDate.setText("");
        txtDescription.setText("");
        txtCost.setText("");
        
    } catch (java.time.format.DateTimeParseException e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Invalid Date format!");
    } catch (Exception e) {
        javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        logger.log(java.util.logging.Level.SEVERE, null, e);
    }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable != tableMaintenance) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a maintenance record from the table!");
            return;
        }

        int selectedMainRow = tableMaintenance.getSelectedRow();
        int selectedShipRow = tableShip.getSelectedRow();

        if (selectedMainRow == -1 || selectedShipRow == -1) {
            return;
        }

        String dateStr = txtDate.getText().replace("_", "").trim();
        String desc = txtDescription.getText().trim();
        String costStr = txtCost.getText().trim();

        if (dateStr.length() != 10 || desc.isEmpty() || costStr.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            int mainId = Integer.parseInt(tableMaintenance.getValueAt(selectedMainRow, 0).toString());
            int shipId = Integer.parseInt(tableShip.getValueAt(selectedShipRow, 0).toString());

            ShipMaintenanceFunctions mainF = new ShipMaintenanceFunctions();
            ShipMaintenance updatedMain = mainF.getShipMaintenanceById(mainId);

            if (updatedMain == null) {
                updatedMain = new ShipMaintenance();
                updatedMain.setShipMaintenanceId(mainId);
            }

            updatedMain.setShipId(shipId);
            updatedMain.setMaintenanceDate(java.time.LocalDate.parse(dateStr));
            updatedMain.setDescription(desc);
            updatedMain.setCost(new java.math.BigDecimal(costStr));
            updatedMain.setIsActive(true);

            mainF.updateShipMaintenance(updatedMain);

            loadShipTable();
            selectedShipFilterId = shipId;
            loadMaintenanceTable(selectedShipFilterId);

            for (int i = 0; i < tableShip.getRowCount(); i++) {
                if (Integer.parseInt(tableShip.getValueAt(i, 0).toString()) == shipId) {
                    tableShip.setRowSelectionInterval(i, i);
                    break;
                }
            }

            txtDate.setText("");
            txtDescription.setText("");
            txtCost.setText("");
            lastSelectedTable = null;

        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid Date! Please use YYYY-MM-DD format.");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);

        }    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable != tableMaintenance) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a maintenance record!");
            return;
        }

        int selectedRow = tableMaintenance.getSelectedRow();
        if (selectedRow == -1) {
            return;
        }

        try {
            int mainId = Integer.parseInt(tableMaintenance.getValueAt(selectedRow, 0).toString());
            ShipMaintenanceFunctions mainF = new ShipMaintenanceFunctions();
            ShipMaintenance selectedMain = mainF.getShipMaintenanceById(mainId);
            if (selectedMain != null) {
                if (selectedMain.isActive()) {
                    mainF.unactivateShipMaintenance(mainId);
                } else {
                    Ship parentShip = selectedMain.getShipId() != null
                            ? new ShipFunctions().getShipById(selectedMain.getShipId()) : null;
                    if (parentShip != null && !parentShip.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent ship is inactive.");
                        return;
                    }
                    mainF.activateShipMaintenance(mainId);
                }
            }

            int currentShipFilter = selectedShipFilterId;
            loadShipTable();
            loadMaintenanceTable(currentShipFilter);

            if (currentShipFilter != -1) {
                for (int i = 0; i < tableShip.getRowCount(); i++) {
                    if (Integer.parseInt(tableShip.getValueAt(i, 0).toString()) == currentShipFilter) {
                        tableShip.setRowSelectionInterval(i, i);
                        break;
                    }
                }
            }

            txtDate.setText("");
            txtDescription.setText("");
            txtCost.setText("");
            lastSelectedTable = null;
            javax.swing.JOptionPane.showMessageDialog(this, "Maintenance status updated!");

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private Boolean activeFilter() {
        if (checkActive.isSelected()) {
            return Boolean.TRUE;
        }
        if (checkInactive.isSelected()) {
            return Boolean.FALSE;
        }
        return null;
    }

    private boolean matchesStatusFilter(boolean active) {
        Boolean filter = activeFilter();
        return filter == null || filter == active;
    }

    private void reloadFilteredTables() {
        loadShipTable();
        loadMaintenanceTable(selectedShipFilterId);
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        int selectedRow = tableMaintenance.getSelectedRow();
        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a maintenance record to delete!");
            return;
        }

        try {
            int mainId = Integer.parseInt(tableMaintenance.getValueAt(selectedRow, 0).toString());

            int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this maintenance record?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            ShipMaintenanceFunctions mainF = new ShipMaintenanceFunctions();
            mainF.deleteShipMaintenance(mainId);

            int currentShipFilter = selectedShipFilterId;
            loadShipTable();
            loadMaintenanceTable(currentShipFilter);

            if (currentShipFilter != -1) {
                for (int i = 0; i < tableShip.getRowCount(); i++) {
                    if (Integer.parseInt(tableShip.getValueAt(i, 0).toString()) == currentShipFilter) {
                        tableShip.setRowSelectionInterval(i, i);
                        break;
                    }
                }
            }

            txtDate.setText("");
            txtDescription.setText("");
            txtCost.setText("");
            lastSelectedTable = null;
            javax.swing.JOptionPane.showMessageDialog(this, "Maintenance record deleted successfully!");

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        AdminScreen screen = new AdminScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    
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

        
        java.awt.EventQueue.invokeLater(() -> new ShipMaintenanceScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable tableMaintenance;
    private javax.swing.JTable tableShip;
    private javax.swing.JTextField txtCost;
    private javax.swing.JFormattedTextField txtDate;
    private javax.swing.JTextArea txtDescription;
    // End of variables declaration//GEN-END:variables
}
