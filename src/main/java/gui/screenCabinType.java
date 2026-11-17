/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Cabin;
import classes.CabinType;
import classes.Ship;
import functions.CabinFunctions;
import functions.CabinTypeFunctions;
import functions.ShipFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenCabinType extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenCabinType.class.getName());

    private javax.swing.JTable lastSelectedTable = null;
    private String selectedCabinTypeName = null;

    List<Cabin> cabins;
    List<CabinType> cabinTypes;
    List<Ship> ships;

    /**
     * Creates new form screenCabinType
     */
    public screenCabinType() {
        initComponents();
        loadTables();
        setupListeners();
        tableCabinType.setDefaultEditor(Object.class, null);
        tableCabin.setDefaultEditor(Object.class, null);

    }

    private void loadTables() {
        loadCabinTypeTable();
        loadCabinTable();
    }

    private void loadCabinTypeTable() {
        try {
            javax.swing.table.DefaultTableModel typeModel = new javax.swing.table.DefaultTableModel();
            typeModel.setColumnIdentifiers(new String[]{"Type ID", "Type Name", "Base Price", "System Status"});

            CabinTypeFunctions typeF = new CabinTypeFunctions();
            cabinTypes = typeF.getAllCabinType();

            for (CabinType ct : cabinTypes) {
                if (matchesStatusFilter(ct.isActive())) {
                    typeModel.addRow(new Object[]{
                        ct.getCabinTypeId(),
                        ct.getTypeName(),
                        ct.getBasePrice(),
                        ct.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tableCabinType.setModel(typeModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading cabin types: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void loadCabinTable() {
        try {
            javax.swing.table.DefaultTableModel cabinModel = new javax.swing.table.DefaultTableModel();
            cabinModel.setColumnIdentifiers(new String[]{"Cabin ID", "Ship Name", "Type Name", "Door Number", "Floor", "Bed Count", "System Status"});

            ShipFunctions shipF = new ShipFunctions();
            ships = shipF.getAllShip();

            comboShip.removeAllItems();
            for (Ship sh : ships) {
                comboShip.addItem(sh.getShipName());
            }

            List<Object[]> cabinRows = database.selectAllMethodsCRUD.screenCabinType(activeFilter());
            for (Object[] row : cabinRows) {
                if (selectedCabinTypeName != null
                        && (row[6] == null || !selectedCabinTypeName.equalsIgnoreCase(row[6].toString()))) {
                    continue;
                }
                cabinModel.addRow(new Object[]{
                    row[0],
                    row[5],
                    row[6],
                    row[1],
                    row[2],
                    row[3],
                    Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            tableCabin.setModel(cabinModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading cabins: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void setupListeners() {
        tableCabinType.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = tableCabinType;
                int selectedRow = tableCabinType.rowAtPoint(evt.getPoint());

                if (selectedRow != -1) {
                    if (evt.getClickCount() == 2) {
                        selectedCabinTypeName = null;
                        tableCabinType.clearSelection();
                        txtTypeName.setText("");
                        txtBasePrice.setText("");
                        txtDoorNumber.setText("");
                        txtFloor.setText("");
                        txtBedCount.setText("");
                        comboShip.setSelectedIndex(-1);
                        tableCabin.clearSelection();
                        lastSelectedTable = null;
                        loadCabinTable();
                        return;
                    }

                    String typeName = tableCabinType.getValueAt(selectedRow, 1).toString();
                    String basePrice = tableCabinType.getValueAt(selectedRow, 2).toString();

                    if (tableCabinType.isRowSelected(selectedRow) && typeName.equals(txtTypeName.getText())) {
                        tableCabinType.clearSelection();
                        selectedCabinTypeName = null;
                        txtTypeName.setText("");
                        txtBasePrice.setText("");
                        txtDoorNumber.setText("");
                        txtFloor.setText("");
                        txtBedCount.setText("");
                        comboShip.setSelectedIndex(-1);
                        tableCabin.clearSelection();
                        lastSelectedTable = null;
                        loadCabinTable();
                    } else {
                        txtTypeName.setText(typeName);
                        txtBasePrice.setText(basePrice);
                        txtDoorNumber.setText("");
                        txtFloor.setText("");
                        txtBedCount.setText("");
                        comboShip.setSelectedIndex(-1);

                        selectedCabinTypeName = typeName;
                        tableCabin.clearSelection();
                        loadCabinTable();
                    }
                }
            }
        });
        tableCabin.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = tableCabin;
                int selectedRow = tableCabin.rowAtPoint(evt.getPoint());

                if (selectedRow != -1) {
                    String shipName = tableCabin.getValueAt(selectedRow, 1).toString();
                    String typeName = tableCabin.getValueAt(selectedRow, 2).toString();
                    String doorNumber = tableCabin.getValueAt(selectedRow, 3).toString();
                    String floor = tableCabin.getValueAt(selectedRow, 4).toString();
                    String bedCount = tableCabin.getValueAt(selectedRow, 5).toString();

                    if (tableCabin.isRowSelected(selectedRow) && doorNumber.equals(txtDoorNumber.getText())) {
                        tableCabin.clearSelection();
                        txtDoorNumber.setText("");
                        txtFloor.setText("");
                        txtBedCount.setText("");
                        comboShip.setSelectedIndex(-1);

                        txtTypeName.setText("");
                        txtBasePrice.setText("");
                        tableCabinType.clearSelection();
                        lastSelectedTable = null;
                    } else {
                        txtDoorNumber.setText(doorNumber);
                        txtFloor.setText(floor);
                        txtBedCount.setText(bedCount);
                        comboShip.setSelectedItem(shipName);
                        txtTypeName.setText(typeName);

                        for (int i = 0; i < tableCabinType.getRowCount(); i++) {
                            Object ctVal = tableCabinType.getValueAt(i, 1);
                            if (ctVal != null && ctVal.toString().equalsIgnoreCase(typeName)) {
                                tableCabinType.setRowSelectionInterval(i, i);
                                tableCabinType.scrollRectToVisible(tableCabinType.getCellRect(i, 0, true));
                                txtBasePrice.setText(tableCabinType.getValueAt(i, 2).toString());
                                break;
                            }
                        }
                    }
                }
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

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableCabinType = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCabin = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        comboShip = new javax.swing.JComboBox<>();
        txtDoorNumber = new javax.swing.JTextField();
        txtFloor = new javax.swing.JTextField();
        txtBedCount = new javax.swing.JTextField();
        txtBasePrice = new javax.swing.JTextField();
        txtTypeName = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Cabin Type");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(76, 68, -1, -1));

        jLabel2.setText("Cabin");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 70, -1, -1));

        tableCabinType.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableCabinType);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, -1));

        tableCabin.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableCabin);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 110, -1, -1));

        jLabel3.setText("Room Type:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 600, 80, -1));

        jLabel4.setText("Base Price:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 650, 100, -1));

        jLabel5.setText("Ship Name:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 550, -1, -1));

        jLabel6.setText("Door Number:");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 580, 90, -1));

        jLabel7.setText("Floor:");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 610, -1, -1));

        jLabel8.setText("Bed Count:");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 650, -1, -1));

        getContentPane().add(comboShip, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 550, 250, -1));

        txtDoorNumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDoorNumberKeyReleased(evt);
            }
        });
        getContentPane().add(txtDoorNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 580, 180, -1));

        txtFloor.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtFloorKeyReleased(evt);
            }
        });
        getContentPane().add(txtFloor, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 610, 180, -1));

        txtBedCount.setMinimumSize(new java.awt.Dimension(1200, 700));
        txtBedCount.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBedCountKeyReleased(evt);
            }
        });
        getContentPane().add(txtBedCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 640, 160, -1));

        txtBasePrice.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBasePriceKeyReleased(evt);
            }
        });
        getContentPane().add(txtBasePrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 650, 140, -1));

        txtTypeName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTypeNameKeyReleased(evt);
            }
        });
        getContentPane().add(txtTypeName, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 600, 140, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 460, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 520, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 580, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 630, -1, -1));

        jLabel9.setText("FILTER");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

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

    private void txtTypeNameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTypeNameKeyReleased
       
        if (!txtDoorNumber.getText().trim().isEmpty()) {
            return;
        }

        String text = txtTypeName.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tableCabinType.clearSelection();
            tableCabin.clearSelection();
            txtBasePrice.setText("");
            lastSelectedTable = null;
            selectedCabinTypeName = null;
            loadCabinTable();
            return;
        }

        boolean found = false;
        for (int i = 0; i < tableCabinType.getRowCount(); i++) {
            Object value = tableCabinType.getValueAt(i, 1); 

            if (value != null && value.toString().toLowerCase().startsWith(text)) {
          
                tableCabinType.setRowSelectionInterval(i, i);
                tableCabinType.scrollRectToVisible(tableCabinType.getCellRect(i, 0, true));
                lastSelectedTable = tableCabinType;

                txtBasePrice.setText(tableCabinType.getValueAt(i, 2).toString());

                txtDoorNumber.setText("");
                txtFloor.setText("");
                txtBedCount.setText("");
                comboShip.setSelectedIndex(-1);
                tableCabin.clearSelection();

                String typeName = value.toString();
                selectedCabinTypeName = typeName;
                tableCabin.clearSelection();
                loadCabinTable();

                found = true;
                break;
            }
        }

        if (!found) {
            tableCabinType.clearSelection();
            tableCabin.clearSelection();
            txtBasePrice.setText("");
            lastSelectedTable = null;
            selectedCabinTypeName = null;
            loadCabinTable();
        }
    }//GEN-LAST:event_txtTypeNameKeyReleased

    private void txtBasePriceKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBasePriceKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != '.' && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
        if (c == '.' && ((javax.swing.JTextField) evt.getSource()).getText().contains(".")) {
            evt.consume();
        }

    }//GEN-LAST:event_txtBasePriceKeyReleased

    private void txtDoorNumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDoorNumberKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDoorNumberKeyReleased

    private void txtFloorKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtFloorKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }    }//GEN-LAST:event_txtFloorKeyReleased

    private void txtBedCountKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBedCountKeyReleased
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }    }//GEN-LAST:event_txtBedCountKeyReleased

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a type or cabin to update!");
            return;
        }
        try {
            CabinTypeFunctions typeF = new CabinTypeFunctions();
            CabinFunctions cabinF = new CabinFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (lastSelectedTable == tableCabinType) {
                int selectedRow = tableCabinType.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int typeId = Integer.parseInt(tableCabinType.getValueAt(selectedRow, 0).toString());
                String typeName = txtTypeName.getText().trim();
                String basePriceStr = txtBasePrice.getText().trim();

                if (typeName.isEmpty() || basePriceStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all type fields!");
                    return;
                }

                CabinType updatedType = typeF.getCabinTypeById(typeId);
                if (updatedType == null) {
                    updatedType = new CabinType();
                    updatedType.setCabinTypeId(typeId);
                }
                updatedType.setTypeName(typeName);
                updatedType.setBasePrice(new java.math.BigDecimal(basePriceStr));
                updatedType.setIsActive(true);

                typeF.updateCabinType(updatedType);

                loadTables();
                txtTypeName.setText("");
                txtBasePrice.setText("");
                lastSelectedTable = null;
                tableCabinType.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin type updated successfully!");

            } else if (lastSelectedTable == tableCabin) {
                int selectedRow = tableCabin.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int cabinId = Integer.parseInt(tableCabin.getValueAt(selectedRow, 0).toString());
                String doorNum = txtDoorNumber.getText().trim();
                String floorStr = txtFloor.getText().trim();
                String bedStr = txtBedCount.getText().trim();
                String selectedShip = comboShip.getSelectedItem() != null ? comboShip.getSelectedItem().toString() : "";
                String typeName = txtTypeName.getText().trim();

                if (doorNum.isEmpty() || floorStr.isEmpty() || bedStr.isEmpty() || selectedShip.isEmpty() || typeName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all cabin fields!");
                    return;
                }

                ships = shipF.getAllShip();
                int shipId = -1;
                for (Ship s : ships) {
                    if (s.getShipName().equalsIgnoreCase(selectedShip)) {
                        shipId = s.getShipId();
                        break;
                    }
                }

                cabinTypes = typeF.getAllCabinType();
                CabinType targetType = null;
                for (CabinType ct : cabinTypes) {
                    if (ct.getTypeName().equalsIgnoreCase(typeName)) {
                        targetType = ct;
                        break;
                    }
                }

                if (targetType == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Invalid cabin type selected!");
                    return;
                }

                Cabin updatedCabin = cabinF.getCabinById(cabinId);
                if (updatedCabin == null) {
                    updatedCabin = new Cabin();
                    updatedCabin.setCabinId(cabinId);
                }

                updatedCabin.setShipId(shipId);
                updatedCabin.setCabinTypeId(targetType.getCabinTypeId());
                updatedCabin.setDoorNumber(doorNum);
                updatedCabin.setFloor(Integer.parseInt(floorStr));
                updatedCabin.setBedCount(Integer.parseInt(bedStr));
                updatedCabin.setIsActive(true);

                cabinF.updateCabin(updatedCabin);

                loadTables();
                txtDoorNumber.setText("");
                txtFloor.setText("");
                txtBedCount.setText("");
                txtTypeName.setText("");
                txtBasePrice.setText("");
                comboShip.setSelectedIndex(-1);
                lastSelectedTable = null;
                tableCabin.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin updated successfully!");
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Price, Floor, and Bed Count must be valid numbers!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String typeName = txtTypeName.getText().trim();
        String basePriceStr = txtBasePrice.getText().trim();
        String doorNum = txtDoorNumber.getText().trim();
        String floorStr = txtFloor.getText().trim();
        String bedStr = txtBedCount.getText().trim();
        String selectedShip = comboShip.getSelectedItem() != null ? comboShip.getSelectedItem().toString() : "";

        if (typeName.isEmpty() && doorNum.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a cabin type or cabin details!");
            return;
        }

        try {
            CabinTypeFunctions typeF = new CabinTypeFunctions();
            CabinFunctions cabinF = new CabinFunctions();
            ShipFunctions shipF = new ShipFunctions();

            if (!typeName.isEmpty() && doorNum.isEmpty()) {
                if (basePriceStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a base price for the cabin type!");
                    return;
                }
                cabinTypes = typeF.getAllCabinType();
                for (CabinType ct : cabinTypes) {
                    if (ct.getTypeName().equalsIgnoreCase(typeName)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cabin type already exists!");
                        return;
                    }
                }
                CabinType newType = new CabinType();
                newType.setTypeName(typeName);
                newType.setBasePrice(new java.math.BigDecimal(basePriceStr));
                newType.setIsActive(true);

                typeF.addCabinType(newType);

                loadTables();
                txtTypeName.setText("");
                txtBasePrice.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin type added successfully!");

            } else if (!doorNum.isEmpty()) {
                if (typeName.isEmpty() || floorStr.isEmpty() || bedStr.isEmpty() || selectedShip.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all cabin fields and specify a cabin type!");
                    return;
                }
                ships = shipF.getAllShip();
                int shipId = -1;
                for (Ship s : ships) {
                    if (s.getShipName().equalsIgnoreCase(selectedShip)) {
                        shipId = s.getShipId();
                        break;
                    }
                }

                cabins = cabinF.getAllCabin();
                for (Cabin c : cabins) {
                    if (c.getShipId() == shipId && c.getDoorNumber().equalsIgnoreCase(doorNum)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "This door number already exists on the selected ship!");
                        return;
                    }
                }

                cabinTypes = typeF.getAllCabinType();
                CabinType targetType = null;
                for (CabinType ct : cabinTypes) {
                    if (ct.getTypeName().equalsIgnoreCase(typeName)) {
                        targetType = ct;
                        break;
                    }
                }

                if (targetType == null) {
                    if (basePriceStr.isEmpty()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cabin type not found. Please provide a base price to create it.");
                        return;
                    }
                    targetType = new CabinType();
                    targetType.setTypeName(typeName);
                    targetType.setBasePrice(new java.math.BigDecimal(basePriceStr));
                    targetType.setIsActive(true);

                    typeF.addCabinType(targetType);

                    cabinTypes = typeF.getAllCabinType();
                    for (CabinType ct : cabinTypes) {
                        if (ct.getTypeName().equalsIgnoreCase(typeName)) {
                            targetType = ct;
                            break;
                        }
                    }
                }

                Cabin newCabin = new Cabin();
                newCabin.setShipId(shipId);
                newCabin.setCabinTypeId(targetType.getCabinTypeId());
                newCabin.setDoorNumber(doorNum);
                newCabin.setFloor(Integer.parseInt(floorStr));
                newCabin.setBedCount(Integer.parseInt(bedStr));
                newCabin.setIsActive(true);

                cabinF.addCabin(newCabin);

                loadTables();
                txtDoorNumber.setText("");
                txtFloor.setText("");
                txtBedCount.setText("");
                txtTypeName.setText("");
                txtBasePrice.setText("");
                comboShip.setSelectedIndex(-1);
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin added successfully!");
            }
        } catch (NumberFormatException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "Price, Floor, and Bed Count must be valid numbers!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a type or cabin to deactivate!");
            return;
        }
        try {
            CabinTypeFunctions typeF = new CabinTypeFunctions();
            CabinFunctions cabinF = new CabinFunctions();

            if (lastSelectedTable == tableCabinType) {
                int selectedRow = tableCabinType.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int typeId = Integer.parseInt(tableCabinType.getValueAt(selectedRow, 0).toString());

             
                cabins = cabinF.getAllCabin();
                for (Cabin c : cabins) {
                    if (c.getCabinTypeId() == typeId) {
                        cabinF.unactivateCabin(c.getCabinId());
                    }
                }
                
                typeF.unactivateCabinType(typeId);

                loadTables();
                txtTypeName.setText("");
                txtBasePrice.setText("");
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin type and its cabins deactivated successfully!");

            } else if (lastSelectedTable == tableCabin) {
                int selectedRow = tableCabin.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int cabinId = Integer.parseInt(tableCabin.getValueAt(selectedRow, 0).toString());

                cabinF.unactivateCabin(cabinId);

                loadTables();
                txtDoorNumber.setText("");
                txtFloor.setText("");
                txtBedCount.setText("");
                txtTypeName.setText("");
                txtBasePrice.setText("");
                comboShip.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin deactivated successfully!");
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
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a type or cabin to delete!");
            return;
        }
        try {
            CabinTypeFunctions typeF = new CabinTypeFunctions();
            CabinFunctions cabinF = new CabinFunctions();

            if (lastSelectedTable == tableCabinType) {
                int selectedRow = tableCabinType.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int typeId = Integer.parseInt(tableCabinType.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this cabin type?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                cabins = cabinF.getAllCabin();
                for (Cabin c : cabins) {
                    if (c.getCabinTypeId() == typeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This cabin type is used by one or more cabins.");
                        return;
                    }
                }

                typeF.deleteCabinType(typeId);
                loadTables();
                txtTypeName.setText("");
                txtBasePrice.setText("");
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin type deleted successfully!");

            } else if (lastSelectedTable == tableCabin) {
                int selectedRow = tableCabin.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int cabinId = Integer.parseInt(tableCabin.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this cabin?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                java.util.List<classes.Ticket> tickets = new functions.TicketFunctions().getAllTicket();
                for (classes.Ticket t : tickets) {
                    if (t.getCabinId() == cabinId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This cabin is used by one or more tickets.");
                        return;
                    }
                }

                java.util.List<classes.CartItem> cartItems = new functions.CartItemFunctions().getAllCartItem();
                for (classes.CartItem ci : cartItems) {
                    if (ci.getCabinId() == cabinId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This cabin is in one or more carts.");
                        return;
                    }
                }

                cabinF.deleteCabin(cabinId);
                loadTables();
                txtDoorNumber.setText("");
                txtFloor.setText("");
                txtBedCount.setText("");
                txtTypeName.setText("");
                txtBasePrice.setText("");
                comboShip.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Cabin deleted successfully!");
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
        java.awt.EventQueue.invokeLater(() -> new screenCabinType().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JComboBox<String> comboShip;
    private javax.swing.JLabel jLabel1;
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
    private javax.swing.JTable tableCabin;
    private javax.swing.JTable tableCabinType;
    private javax.swing.JTextField txtBasePrice;
    private javax.swing.JTextField txtBedCount;
    private javax.swing.JTextField txtDoorNumber;
    private javax.swing.JTextField txtFloor;
    private javax.swing.JTextField txtTypeName;
    // End of variables declaration//GEN-END:variables
}
