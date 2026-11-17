/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.ShipModel;
import classes.Ship;
import functions.ShipFunctions;
import functions.ShipModelFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenShipModels extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenShipModels.class.getName());

    List<Ship> ships;
    List<ShipModel> shipModels;
    javax.swing.JTable lastSelectedTable;

    /**
     * Creates new form screenShipModels
     */
    public screenShipModels() {
        initComponents();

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

        // 2. Sol Tabloya (Ship Models - jTable1) tıklama olayı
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

                    if (jTable1.isRowSelected(selectedRow) && modelName.equals(txtModelName.getText())) {
                        jTable1.clearSelection();
                        txtModelName.setText("");
                        txtProductionYear.setText("");
                        txtMaxPassanger.setText("");
                        txtMaxCrew.setText("");
                        jTable2.clearSelection();
                        lastSelectedTable = null;
                    } else {
                        txtModelName.setText(modelName);
                        txtProductionYear.setText(prodYear);
                        txtMaxPassanger.setText(maxPass);
                        txtMaxCrew.setText(maxCrew);

                        jTable2.clearSelection();
                        for (int i = 0; i < jTable2.getRowCount(); i++) {
                            Object modelVal = jTable2.getValueAt(i, 3);
                            if (modelVal != null && modelVal.toString().equalsIgnoreCase(modelName)) {
                                if (jTable2.getSelectionModel().isSelectionEmpty()) {
                                    jTable2.setRowSelectionInterval(i, i);
                                } else {
                                    jTable2.addRowSelectionInterval(i, i);
                                }
                            }
                        }
                    }
                }
            }
        });

        // 3. Sağ Tabloya (Ships - jTable2) tıklama olayı
        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = jTable2;
                int selectedRow = jTable2.rowAtPoint(evt.getPoint());

                if (selectedRow != -1) {
                    String shipName = jTable2.getValueAt(selectedRow, 1).toString();
                    String registryNo = jTable2.getValueAt(selectedRow, 2).toString();
                    String modelName = jTable2.getValueAt(selectedRow, 3).toString();

                    if (jTable2.isRowSelected(selectedRow) && shipName.equals(txtShipName.getText())) {
                        jTable2.clearSelection();
                        txtShipName.setText("");
                        txtRegisteryNumber.setText("");
                        comboShipModel.setSelectedIndex(-1);
                        jTable1.clearSelection();
                        lastSelectedTable = null;
                    } else {
                        txtShipName.setText(shipName);
                        txtRegisteryNumber.setText(registryNo);
                        comboShipModel.setSelectedItem(modelName);

                        for (int i = 0; i < jTable1.getRowCount(); i++) {
                            Object modVal = jTable1.getValueAt(i, 1);
                            if (modVal != null && modVal.toString().equalsIgnoreCase(modelName)) {
                                jTable1.setRowSelectionInterval(i, i);
                                jTable1.scrollRectToVisible(jTable1.getCellRect(i, 0, true));

                                txtModelName.setText(modVal.toString());
                                txtProductionYear.setText(jTable1.getValueAt(i, 2).toString());
                                txtMaxPassanger.setText(jTable1.getValueAt(i, 3).toString());
                                txtMaxCrew.setText(jTable1.getValueAt(i, 4).toString());
                                break;
                            }
                        }
                    }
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
                if (matchesStatusFilter(sm.isActive())) {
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

            // SAĞ TABLO: Ships (jTable2)
            javax.swing.table.DefaultTableModel shipTableModel = new javax.swing.table.DefaultTableModel();
            shipTableModel.setColumnIdentifiers(new String[]{"Ship ID", "Ship Name", "Registry Number", "Model Name", "System Status"});

            List<Object[]> shipRows = database.selectAllMethodsCRUD.screenShipModels(activeFilter());
            for (Object[] row : shipRows) {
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
            e.printStackTrace();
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
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, -1, -1));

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

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 80, -1, -1));

        jLabel1.setText("Ship Model");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        jLabel2.setText("Ships");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 30, -1, -1));

        jLabel3.setText("Max Crew:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 650, 80, -1));

        jLabel4.setText("Model Name:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 550, 80, -1));

        jLabel5.setText("Production Year:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 580, 160, -1));

        jLabel6.setText("Max Passanger:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 610, 160, -1));

        jLabel7.setText("Ship Name:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 550, 120, -1));

        jLabel8.setText("Ship Model:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 640, -1, -1));

        jLabel9.setText("Registiry Number: ");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 590, -1, -1));

        txtMaxCrew.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMaxCrewKeyReleased(evt);
            }
        });
        getContentPane().add(txtMaxCrew, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 640, 110, -1));

        txtModelName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtModelNameKeyReleased(evt);
            }
        });
        getContentPane().add(txtModelName, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 540, 110, -1));

        txtProductionYear.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtProductionYearKeyReleased(evt);
            }
        });
        getContentPane().add(txtProductionYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 580, 110, -1));

        txtMaxPassanger.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtMaxPassangerKeyReleased(evt);
            }
        });
        getContentPane().add(txtMaxPassanger, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 610, 110, -1));

        txtRegisteryNumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRegisteryNumberKeyReleased(evt);
            }
        });
        getContentPane().add(txtRegisteryNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 590, 160, -1));

        txtShipName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtShipNameKeyReleased(evt);
            }
        });
        getContentPane().add(txtShipName, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 550, 160, -1));

        getContentPane().add(comboShipModel, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 640, 160, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 550, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 600, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 650, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 650, -1, -1));

        jLabel10.setText("FILTER");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        getContentPane().add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        getContentPane().add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 250, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        getContentPane().add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 290, -1, -1));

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
            e.printStackTrace();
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
            e.printStackTrace();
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

                ships = shipF.getAllShip();
                for (Ship s : ships) {
                    if (s.getShipModelId() == modelId) {
                        shipF.unactivateShip(s.getShipId());
                    }
                }

                modelF.unactivateShipModel(modelId);
                loadTables();

                txtModelName.setText("");
                txtProductionYear.setText("");
                txtMaxPassanger.setText("");
                txtMaxCrew.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Ship model and related ships deactivated successfully!");

            } else if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a ship to deactivate!");
                    return;
                }

                int shipId = Integer.parseInt(jTable2.getValueAt(selectedRow, 0).toString());
                shipF.unactivateShip(shipId);
                loadTables();

                txtShipName.setText("");
                txtRegisteryNumber.setText("");
                comboShipModel.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Ship deactivated successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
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

                java.util.List<classes.Cabin> cabins = new functions.CabinFunctions().getAllCabin();
                for (classes.Cabin c : cabins) {
                    if (c.getShipId() == shipId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ship has cabins.");
                        return;
                    }
                }

                java.util.List<classes.Voyage> voyages = new functions.VoyageFunctions().getAllVoyage();
                for (classes.Voyage v : voyages) {
                    if (v.getShipId() == shipId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ship is assigned to one or more voyages.");
                        return;
                    }
                }

                java.util.List<classes.ShipMaintenance> maintenances = new functions.ShipMaintenanceFunctions().getAllShipMaintenance();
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
            e.printStackTrace();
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
        java.awt.EventQueue.invokeLater(() -> new screenShipModels().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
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
