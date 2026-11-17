/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Ship;
import classes.ShipMaintenance;
import functions.ShipFunctions;
import functions.ShipMaintenanceFunctions;
import java.util.List;
import java.sql.Date;

/**
 *
 * @author erens
 */
public class screenShipMaintenance extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenShipMaintenance.class.getName());
    private int selectedShipFilterId = -1;
    private List<Ship> ships;
    private List<ShipMaintenance> maintenances;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenShipMaintenance
     */
    public screenShipMaintenance() {
        initComponents();
        tableShip.setDefaultEditor(Object.class, null);
        tableMaintenance.setDefaultEditor(Object.class, null);
        loadTables();
        setupListeners();
        try {
            javax.swing.text.MaskFormatter dateMask = new javax.swing.text.MaskFormatter("####-##-##");
            dateMask.setPlaceholderCharacter('_');
            dateMask.install(txtDate);
        } catch (java.text.ParseException ex) {
            ex.printStackTrace();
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
            e.printStackTrace();
        }
    }

    private void loadMaintenanceTable(int filterShipId) {
        try {
            javax.swing.table.DefaultTableModel maintenanceModel = new javax.swing.table.DefaultTableModel();
            maintenanceModel.setColumnIdentifiers(new String[]{"Maintenance ID", "Ship Name", "Date", "Description", "Cost", "System Status"});

            List<Object[]> maintenanceRows = database.selectAllMethodsCRUD.screenShipMaintenance(activeFilter());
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
            e.printStackTrace();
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
                        txtDate.setText("");
                        txtDescription.setText("");
                        txtCost.setText("");
                    } else {
                        txtDate.setText(tableMaintenance.getValueAt(selectedRow, 2).toString());
                        txtDescription.setText(tableMaintenance.getValueAt(selectedRow, 3).toString());
                        txtCost.setText(tableMaintenance.getValueAt(selectedRow, 4).toString());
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
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Ships");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, -1, -1));

        jLabel2.setText("Maintenance");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 50, -1, -1));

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, -1, -1));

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

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 100, -1, -1));

        jLabel3.setText("Date:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 560, -1, -1));

        jLabel4.setText("Description:");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 650, -1, -1));

        jLabel5.setText("Cost:");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 600, -1, -1));

        txtDescription.setColumns(20);
        txtDescription.setRows(5);
        jScrollPane3.setViewportView(txtDescription);

        getContentPane().add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 651, -1, 50));

        txtCost.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCostKeyTyped(evt);
            }
        });
        getContentPane().add(txtCost, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 600, 230, -1));
        getContentPane().add(txtDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 560, 220, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 570, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 570, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 640, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 640, -1, -1));

        jLabel7.setText("FILTER");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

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
        
        java.util.List<ShipMaintenance> allMain = mainF.getAllShipMaintenance();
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
        newMain.setMaintenanceDate(java.time.LocalDate.parse(dateStr));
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
        e.printStackTrace();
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
            e.printStackTrace();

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

            mainF.unactivateShipMaintenance(mainId);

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
            e.printStackTrace();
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
        java.awt.EventQueue.invokeLater(() -> new screenShipMaintenance().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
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
