
package gui;

import classes.ShipModel;
import classes.Ship;
import functions.ShipFunctions;
import functions.ShipModelFunctions;
import java.util.List;

public class ShipModelsScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ShipModelsScreen.class.getName());

    List<Ship> ships;
    List<ShipModel> shipModels;
    private String selectedModelFilter = null;
    private String selectedShipModelFilter = null;
    javax.swing.JTable lastSelectedTable;

    
    public ShipModelsScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);

        jTable1.setDefaultEditor(Object.class, null);
        jTable2.setDefaultEditor(Object.class, null);

        loadTables();

        java.awt.event.KeyAdapter numericKeyAdapter = new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
                    evt.consume();
                }
            }
        };

        txtProductionYear.addKeyListener(numericKeyAdapter);
        txtMaxPassanger.addKeyListener(numericKeyAdapter);
        txtMaxCrew.addKeyListener(numericKeyAdapter);

        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = jTable1;
                int selectedRow = jTable1.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    String modelName = jTable1.getValueAt(selectedRow, 1).toString();
                    String prodYear = jTable1.getValueAt(selectedRow, 2).toString();
                    String maxPass = jTable1.getValueAt(selectedRow, 3).toString();
                    String maxCrew = jTable1.getValueAt(selectedRow, 4).toString();

                    if (evt.getClickCount() == 2 || (selectedModelFilter != null && selectedModelFilter.equalsIgnoreCase(modelName))) {
                        selectedModelFilter = null;
                        txtModelName.setText("");
                        txtProductionYear.setText("");
                        txtMaxPassanger.setText("");
                        txtMaxCrew.setText("");
                        jTable2.clearSelection();
                    } else {
                        selectedModelFilter = modelName;
                        txtModelName.setText(modelName);
                        txtProductionYear.setText(prodYear);
                        txtMaxPassanger.setText(maxPass);
                        txtMaxCrew.setText(maxCrew);
                        jTable2.clearSelection();
                    }
                    loadTables();
                }
            }
        });

        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = jTable2;
                int selectedRow = jTable2.rowAtPoint(evt.getPoint());

                if (selectedRow != -1) {
                    String shipName = jTable2.getValueAt(selectedRow, 1).toString();
                    String registryNo = jTable2.getValueAt(selectedRow, 2).toString();
                    String modelName = jTable2.getValueAt(selectedRow, 3).toString();

                    if (evt.getClickCount() == 2 || (selectedShipModelFilter != null && selectedShipModelFilter.equalsIgnoreCase(modelName))) {
                        selectedShipModelFilter = null;
                        txtShipName.setText("");
                        txtRegisteryNumber.setText("");
                        comboShipModel.setSelectedIndex(-1);
                        jTable1.clearSelection();
                    } else {
                        selectedShipModelFilter = modelName;
                        txtShipName.setText(shipName);
                        txtRegisteryNumber.setText(registryNo);
                        comboShipModel.setSelectedItem(modelName);

                        for (int i = 0; i < jTable1.getRowCount(); i++) {
                            Object modVal = jTable1.getValueAt(i, 1);
                            if (modVal != null && modVal.toString().equalsIgnoreCase(modelName)) {
                                txtModelName.setText(modVal.toString());
                                txtProductionYear.setText(jTable1.getValueAt(i, 2).toString());
                                txtMaxPassanger.setText(jTable1.getValueAt(i, 3).toString());
                                txtMaxCrew.setText(jTable1.getValueAt(i, 4).toString());
                                break;
                            }
                        }
                        jTable1.clearSelection();
                    }
                    loadTables();
                }
            }
        });

    }

    private void loadTables() {
        try {

            javax.swing.table.DefaultTableModel modelTableModel = new javax.swing.table.DefaultTableModel();
            modelTableModel.setColumnIdentifiers(new String[]{"Model ID", "Model Name", "Production Year", "Max Passenger", "Max Crew", "System Status"});

            ShipModelFunctions modelF = new ShipModelFunctions();
            shipModels = modelF.getAllShipModel();

            comboShipModel.removeAllItems();
            for (ShipModel sm : shipModels) {
                if (matchesStatusFilter(sm.isActive())
                        && (selectedShipModelFilter == null
                            || (sm.getModelName() != null && sm.getModelName().equalsIgnoreCase(selectedShipModelFilter)))) {
                    modelTableModel.addRow(new Object[]{
                        sm.getShipModelId(),
                        sm.getModelName(),
                        sm.getProductionYear(),
                        sm.getMaxPassenger(),
                        sm.getMaxCrew(),
                        sm.isActive() ? "Active" : "Inactive"
                    });
                }
                comboShipModel.addItem(sm.getModelName());
            }
            jTable1.setModel(modelTableModel);

            javax.swing.table.DefaultTableModel shipTableModel = new javax.swing.table.DefaultTableModel();
            shipTableModel.setColumnIdentifiers(new String[]{"Ship ID", "Ship Name", "Registry Number", "Model Name", "System Status"});

            List<Object[]> shipRows = database.SelectAllMethodsCRUD.screenShipModels(activeFilter());
            for (Object[] row : shipRows) {
                if (selectedModelFilter != null
                        && (row[4] == null || !row[4].toString().equalsIgnoreCase(selectedModelFilter))) {
                    continue;
                }
                shipTableModel.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[2],
                    row[4],
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Inactive"
                });
            }
            jTable2.setModel(shipTableModel);

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading tables: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jLabel10 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        txtMaxCrew = new javax.swing.JTextField();
        txtModelName = new javax.swing.JTextField();
        txtProductionYear = new javax.swing.JTextField();
        txtMaxPassanger = new javax.swing.JTextField();
        txtRegisteryNumber = new javax.swing.JTextField();
        txtShipName = new javax.swing.JTextField();
        comboShipModel = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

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

        btnAdd.setBackground(new java.awt.Color(32, 150, 95));
        btnAdd.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("✚ Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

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

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("FILTER");

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSoftDelete)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(btnBack)
                .addGap(54, 54, 54)
                .addComponent(jLabel10)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(68, 68, 68)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(166, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        jTable1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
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

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 940, 190));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        jTable2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jTable2.setForeground(new java.awt.Color(19, 41, 61));
        jTable2.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(jTable2);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 310, 950, 200));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Ship Model");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Ships");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 270, 520, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Max Crew:");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 650, 90, 30));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Model Name:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 530, 110, 30));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Production Year:");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 570, 130, 30));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Max Passanger:");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 610, 130, 30));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(19, 41, 61));
        jLabel7.setText("Ship Name:");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 530, 120, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(19, 41, 61));
        jLabel8.setText("Ship Model:");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 610, -1, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(19, 41, 61));
        jLabel9.setText("Registiry Number: ");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 570, -1, -1));

        txtMaxCrew.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtMaxCrew.setForeground(new java.awt.Color(19, 41, 61));
        txtMaxCrew.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMaxCrewKeyReleased(evt);
            }
        });
        jPanel3.add(txtMaxCrew, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 650, 180, 30));

        txtModelName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtModelName.setForeground(new java.awt.Color(19, 41, 61));
        txtModelName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtModelNameKeyReleased(evt);
            }
        });
        jPanel3.add(txtModelName, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 530, 180, 30));

        txtProductionYear.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtProductionYear.setForeground(new java.awt.Color(19, 41, 61));
        txtProductionYear.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtProductionYearKeyReleased(evt);
            }
        });
        jPanel3.add(txtProductionYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 570, 180, 30));

        txtMaxPassanger.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtMaxPassanger.setForeground(new java.awt.Color(19, 41, 61));
        txtMaxPassanger.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMaxPassangerKeyReleased(evt);
            }
        });
        jPanel3.add(txtMaxPassanger, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 610, 180, 30));

        txtRegisteryNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtRegisteryNumber.setForeground(new java.awt.Color(19, 41, 61));
        txtRegisteryNumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRegisteryNumberKeyReleased(evt);
            }
        });
        jPanel3.add(txtRegisteryNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 570, 190, -1));

        txtShipName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtShipName.setForeground(new java.awt.Color(19, 41, 61));
        txtShipName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtShipNameKeyReleased(evt);
            }
        });
        jPanel3.add(txtShipName, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 530, 190, -1));

        comboShipModel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboShipModel.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboShipModel, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 610, 190, -1));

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

    private void txtModelNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtModelNameKeyReleased
        if (!txtShipName.getText().trim().isEmpty()) {
        return;
    }

    String text = txtModelName.getText().trim().toLowerCase();

    if (text.isEmpty()) {
        jTable1.clearSelection();
        jTable2.clearSelection();
        txtShipName.setText("");
        txtRegisteryNumber.setText("");
        comboShipModel.setSelectedIndex(-1);
        lastSelectedTable = null;
        return;
    }

    boolean found = false;
    for (int i = 0; i < jTable1.getRowCount(); i++) {
        Object value = jTable1.getValueAt(i, 1);

        if (value != null && value.toString().toLowerCase().startsWith(text)) {
            jTable1.setRowSelectionInterval(i, i);
            jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));
            lastSelectedTable = jTable1;
            
            txtShipName.setText("");
            txtRegisteryNumber.setText("");
            comboShipModel.setSelectedIndex(-1);
            jTable2.clearSelection();

            String modelName = value.toString();
            for (int j = 0; j < jTable2.getRowCount(); j++) {
                Object shipModVal = jTable2.getValueAt(j, 3);
                if (shipModVal != null && shipModVal.toString().equalsIgnoreCase(modelName)) {
                    if (jTable2.getSelectionModel().isSelectionEmpty()) {
                        jTable2.setRowSelectionInterval(j, j);
                    } else {
                        jTable2.addRowSelectionInterval(j, j);
                    }
                }
            }
            
            found = true;
            break;
        }
    }

    if (!found) {
        jTable1.clearSelection();
        jTable2.clearSelection();
        txtShipName.setText("");
        txtRegisteryNumber.setText("");
        comboShipModel.setSelectedIndex(-1);
        lastSelectedTable = null;
    }
    }//GEN-LAST:event_txtModelNameKeyReleased

    private void txtProductionYearKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtProductionYearKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }

    }//GEN-LAST:event_txtProductionYearKeyReleased

    private void txtMaxPassangerKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaxPassangerKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtMaxPassangerKeyReleased

    private void txtMaxCrewKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaxCrewKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtMaxCrewKeyReleased

    private void txtShipNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtShipNameKeyReleased
        if (!txtModelName.getText().trim().isEmpty()) {
        return;
    }

    String text = txtShipName.getText().trim().toLowerCase();

    if (text.isEmpty()) {
        jTable2.clearSelection();
        jTable1.clearSelection();
        comboShipModel.setSelectedIndex(-1);
        txtRegisteryNumber.setText("");
        txtModelName.setText("");
        txtProductionYear.setText("");
        txtMaxPassanger.setText("");
        txtMaxCrew.setText("");
        lastSelectedTable = null;
        return;
    }

    boolean found = false;
    for (int i = 0; i < jTable2.getRowCount(); i++) {
        Object value = jTable2.getValueAt(i, 1);

        if (value != null && value.toString().toLowerCase().startsWith(text)) {
            jTable2.setRowSelectionInterval(i, i);
            jTable2.scrollRectToVisible(jTable2.getCellRect(i, 0, true));
            lastSelectedTable = jTable2;
            
            String registryNo = jTable2.getValueAt(i, 2).toString();
            String modelName = jTable2.getValueAt(i, 3).toString();
            
            txtRegisteryNumber.setText(registryNo);
            comboShipModel.setSelectedItem(modelName);

            for (int j = 0; j < jTable1.getRowCount(); j++) {
                Object modVal = jTable1.getValueAt(j, 1);
                if (modVal != null && modVal.toString().equalsIgnoreCase(modelName)) {
                    jTable1.setRowSelectionInterval(j, j);
                    jTable1.scrollRectToVisible(jTable1.getCellRect(j, 0, true));
                    
                    txtModelName.setText(modVal.toString());
                    txtProductionYear.setText(jTable1.getValueAt(j, 2).toString());
                    txtMaxPassanger.setText(jTable1.getValueAt(j, 3).toString());
                    txtMaxCrew.setText(jTable1.getValueAt(j, 4).toString());
                    break;
                }
            }
            
            found = true;
            break;
        }
    }

    if (!found) {
        jTable2.clearSelection();
        jTable1.clearSelection();
        comboShipModel.setSelectedIndex(-1);
        txtRegisteryNumber.setText("");
        txtModelName.setText("");
        txtProductionYear.setText("");
        txtMaxPassanger.setText("");
        txtMaxCrew.setText("");
        lastSelectedTable = null;
    }
    }//GEN-LAST:event_txtShipNameKeyReleased

    private void txtRegisteryNumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRegisteryNumberKeyReleased
        
    }//GEN-LAST:event_txtRegisteryNumberKeyReleased

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String modelName = txtModelName.getText().trim();
        String prodYearStr = txtProductionYear.getText().trim();
        String maxPassStr = txtMaxPassanger.getText().trim();
        String maxCrewStr = txtMaxCrew.getText().trim();

        String shipName = txtShipName.getText().trim();
        String regNumber = txtRegisteryNumber.getText().trim();
        String selectedModel = comboShipModel.getSelectedItem() != null ? comboShipModel.getSelectedItem().toString() : "";

        if (modelName.isEmpty() && shipName.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a ship model or ship details!");
            return;
        }

        try {
            ShipModelFunctions modelF = new ShipModelFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (!modelName.isEmpty() && shipName.isEmpty()) {
                if (prodYearStr.isEmpty() || maxPassStr.isEmpty() || maxCrewStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all model fields (Year, Passenger, Crew)!");
                    return;
                }

                int year = Integer.parseInt(prodYearStr);
                int pass = Integer.parseInt(maxPassStr);
                int crew = Integer.parseInt(maxCrewStr);

                shipModels = modelF.getAllShipModel();
                for (ShipModel sm : shipModels) {
                    if (sm.getModelName().equalsIgnoreCase(modelName)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Ship model already exists!");
                        return;
                    }
                }

                ShipModel newModel = new ShipModel();
                newModel.setModelName(modelName);
                newModel.setProductionYear(year);
                newModel.setMaxPassenger(pass);
                newModel.setMaxCrew(crew);

                modelF.addShipModel(newModel);
                loadTables();

                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Ship model added successfully!");

            } else if (!shipName.isEmpty() && !regNumber.isEmpty()) {
                if (selectedModel.isEmpty() && modelName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select or enter a ship model!");
                    return;
                }

                ships = shipF.getAllShip();
                for (Ship s : ships) {
                    if (s.getRegistryNumber().equalsIgnoreCase(regNumber)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "A ship with this registry number already exists!");
                        return;
                    }
                }

                ShipModel targetModel = null;
                shipModels = modelF.getAllShipModel();

                String modelToSearch = !selectedModel.isEmpty() ? selectedModel : modelName;

                for (ShipModel sm : shipModels) {
                    if (sm.getModelName().equalsIgnoreCase(modelToSearch)) {
                        targetModel = sm;
                        break;
                    }
                }

                if (targetModel == null) {
                    if (prodYearStr.isEmpty() || maxPassStr.isEmpty() || maxCrewStr.isEmpty()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Model not found. To create it, fill Year, Passenger, and Crew fields!");
                        return;
                    }
                    targetModel = new ShipModel();
                    targetModel.setModelName(modelName);
                    targetModel.setProductionYear(Integer.parseInt(prodYearStr));
                    targetModel.setMaxPassenger(Integer.parseInt(maxPassStr));
                    targetModel.setMaxCrew(Integer.parseInt(maxCrewStr));

                    modelF.addShipModel(targetModel);

                    shipModels = modelF.getAllShipModel();
                    for (ShipModel sm : shipModels) {
                        if (sm.getModelName().equalsIgnoreCase(modelName)) {
                            targetModel = sm;
                            break;
                        }
                    }
                }

                Ship newShip = new Ship();
                newShip.setShipName(shipName);
                newShip.setRegistryNumber(regNumber);
                newShip.setShipModelId(targetModel.getShipModelId());

                shipF.addShip(newShip);

                loadTables();
                txtShipName.setText("");
                txtRegisteryNumber.setText("");
                comboShipModel.setSelectedIndex(-1);
                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");

                javax.swing.JOptionPane.showMessageDialog(this, "Ship added successfully!");
            } else {
                javax.swing.JOptionPane.showMessageDialog(this, "Please fill all required ship fields (Name and Registry Number)!");
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Year, Passenger, and Crew must be valid numbers!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a model or ship to update!");
            return;
        }

        try {
            ShipModelFunctions modelF = new ShipModelFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (lastSelectedTable == jTable1) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a model to update!");
                    return;
                }

                int modelId = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
                String modelName = txtModelName.getText().trim();
                String prodYearStr = txtProductionYear.getText().trim();
                String maxPassStr = txtMaxPassanger.getText().trim();
                String maxCrewStr = txtMaxCrew.getText().trim();

                if (modelName.isEmpty() || prodYearStr.isEmpty() || maxPassStr.isEmpty() || maxCrewStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all model fields!");
                    return;
                }

                ShipModel updatedModel = modelF.getShipModelById(modelId);
                if (updatedModel == null) {
                    updatedModel = new ShipModel();
                    updatedModel.setShipModelId(modelId);
                }

                updatedModel.setModelName(modelName);
                updatedModel.setProductionYear(Integer.parseInt(prodYearStr));
                updatedModel.setMaxPassenger(Integer.parseInt(maxPassStr));
                updatedModel.setMaxCrew(Integer.parseInt(maxCrewStr));

                modelF.updateShipModel(updatedModel);
                loadTables();

                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");
                lastSelectedTable = null;
                jTable1.clearSelection();
                jTable2.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Ship model updated successfully!");

            } else if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a ship to update!");
                    return;
                }

                int shipId = Integer.parseInt(jTable2.getValueAt(selectedRow, 0).toString());
                String shipName = txtShipName.getText().trim();
                String regNumber = txtRegisteryNumber.getText().trim();
                String selectedModel = comboShipModel.getSelectedItem() != null ? comboShipModel.getSelectedItem().toString() : "";

                if (shipName.isEmpty() || regNumber.isEmpty() || selectedModel.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all ship fields and select a model!");
                    return;
                }

                shipModels = modelF.getAllShipModel();
                ShipModel targetModel = null;
                for (ShipModel sm : shipModels) {
                    if (sm.getModelName().equalsIgnoreCase(selectedModel)) {
                        targetModel = sm;
                        break;
                    }
                }

                if (targetModel == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Invalid model selected!");
                    return;
                }

                Ship updatedShip = shipF.getShipById(shipId);
                if (updatedShip == null) {
                    updatedShip = new Ship();
                    updatedShip.setShipId(shipId);
                }

                updatedShip.setShipName(shipName);
                updatedShip.setRegistryNumber(regNumber);
                updatedShip.setShipModelId(targetModel.getShipModelId());

                shipF.updateShip(updatedShip);
                loadTables();

                txtShipName.setText("");
                txtRegisteryNumber.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                jTable2.clearSelection();
                jTable1.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Ship updated successfully!");
            }

        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Year, Passenger, and Crew must be valid numbers!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a model or ship to deactivate!");
            return;
        }

        try {
            ShipModelFunctions modelF = new ShipModelFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (lastSelectedTable == jTable1) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a model to deactivate!");
                    return;
                }

                int modelId = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());
                ShipModel selectedModel = modelF.getShipModelById(modelId);
                boolean activating = selectedModel != null && !selectedModel.isActive();

                ships = shipF.getAllShip();
                for (Ship s : ships) {
                    if (s.getShipModelId() != null && s.getShipModelId().intValue() == modelId) {
                        if (activating) shipF.activateShip(s.getShipId());
                        else shipF.unactivateShip(s.getShipId());
                    }
                }

                if (activating) modelF.activateShipModel(modelId);
                else modelF.unactivateShipModel(modelId);
                loadTables();

                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, activating
                        ? "Ship model and related ships activated successfully!"
                        : "Ship model and related ships deactivated successfully!");

            } else if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a ship to deactivate!");
                    return;
                }

                int shipId = Integer.parseInt(jTable2.getValueAt(selectedRow, 0).toString());
                Ship selectedShip = shipF.getShipById(shipId);
                if (selectedShip != null) {
                    if (selectedShip.isActive()) {
                        shipF.unactivateShip(shipId);
                    } else {
                        ShipModel parentModel = selectedShip.getShipModelId() != null
                                ? modelF.getShipModelById(selectedShip.getShipModelId()) : null;
                        if (parentModel != null && !parentModel.isActive()) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent ship model is inactive.");
                            return;
                        }
                        shipF.activateShip(shipId);
                    }
                }
                loadTables();

                txtShipName.setText("");
                txtRegisteryNumber.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Ship status updated!");
            }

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

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a model or ship to delete!");
            return;
        }

        try {
            ShipModelFunctions modelF = new ShipModelFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (lastSelectedTable == jTable1) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int modelId = Integer.parseInt(jTable1.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this ship model?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                ships = shipF.getAllShip();
                for (Ship s : ships) {
                    if (s.getShipModelId() == modelId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This model is used by one or more ships.");
                        return;
                    }
                }

                modelF.deleteShipModel(modelId);
                loadTables();

                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Ship model deleted successfully!");

            } else if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int shipId = Integer.parseInt(jTable2.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this ship?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                List<classes.Cabin> cabins = new functions.CabinFunctions().getAllCabin();
                for (classes.Cabin c : cabins) {
                    if (c.getShipId() == shipId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ship has cabins.");
                        return;
                    }
                }

                List<classes.Voyage> voyages = new functions.VoyageFunctions().getAllVoyage();
                for (classes.Voyage v : voyages) {
                    if (v.getShipId() == shipId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ship is assigned to one or more voyages.");
                        return;
                    }
                }

                List<classes.ShipMaintenance> maintenances = new functions.ShipMaintenanceFunctions().getAllShipMaintenance();
                for (classes.ShipMaintenance m : maintenances) {
                    if (m.getShipId() == shipId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ship has maintenance records.");
                        return;
                    }
                }

                shipF.deleteShip(shipId);
                loadTables();

                txtShipName.setText("");
                txtRegisteryNumber.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Ship deleted successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void checkAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAllActionPerformed
        checkAll.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        loadTables();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadTables();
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

        
        java.awt.EventQueue.invokeLater(() -> new ShipModelsScreen().setVisible(true));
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
    private javax.swing.JComboBox<String> comboShipModel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField txtMaxCrew;
    private javax.swing.JTextField txtMaxPassanger;
    private javax.swing.JTextField txtModelName;
    private javax.swing.JTextField txtProductionYear;
    private javax.swing.JTextField txtRegisteryNumber;
    private javax.swing.JTextField txtShipName;
    // End of variables declaration//GEN-END:variables
}
