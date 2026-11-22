/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Voyage;
import classes.VoyageTicketQuota;
import classes.TicketType;
import classes.Route;
import classes.Ship;
import functions.VoyageFunctions;
import functions.VoyageTicketQuotaFunctions;
import functions.TicketTypeFunctions;
import functions.RouteFunctions;
import functions.ShipFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenTicket extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenTicket.class.getName());
    private List<Voyage> voyages;
    private List<VoyageTicketQuota> quotas;
    private List<TicketType> ticketTypes;
    private List<Route> routes;
    private List<Ship> ships;
    private int selectedVoyageFilterId = -1;
    private int selectedQuotaId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenTicketBaggage
     */
    public screenTicket() {
        initComponents();
        loadDynamicComboBoxes();
        loadTables();
        setupListeners();
        jTable1.setDefaultEditor(Object.class, null);
        jTable2.setDefaultEditor(Object.class, null);
    }

    private void loadDynamicComboBoxes() {
        try {
            TicketTypeFunctions ttf = new TicketTypeFunctions();
            RouteFunctions rf = new RouteFunctions();
            ShipFunctions sf = new ShipFunctions();

            ticketTypes = ttf.getAllTicketType();
            routes = rf.getAllRoute();
            ships = sf.getAllShip();

            comboTicketType.removeAllItems();
            if (ticketTypes != null) {
                for (TicketType tt : ticketTypes) {
                    if (tt.isActive()) {
                        comboTicketType.addItem(tt.getTypeName());
                    }
                }
            }
            comboTicketType.setSelectedIndex(-1);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading combo boxes: " + e.getMessage());
        }
    }

    private void loadTables() {
        loadVoyageTable();
        loadQuotaTable(-1);
    }

    private String fmtTs(Object o) {
        if (o == null) return "";
        if (o instanceof java.sql.Timestamp ts) return ts.toLocalDateTime().toString();
        if (o instanceof java.time.LocalDateTime ldt) return ldt.toString();
        return o.toString();
    }

    private void loadVoyageTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Voyage ID", "Route", "Ship", "Departure", "Arrival", "Status", "System Status"});

            List<Object[]> voyageRows = database.selectAllMethodsCRUD.screenTicketVoyageList(activeFilter());
            for (Object[] row : voyageRows) {
                model.addRow(new Object[]{
                    row[0], row[5], row[6],
                    fmtTs(row[1]), fmtTs(row[2]),
                    row[3], Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            jTable1.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading voyages: " + e.getMessage());
        }
    }

    private void loadQuotaTable(int filterVoyageId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Quota ID", "Ticket Type", "Max Quantity", "System Status"});

            List<Object[]> quotaRows = database.selectAllMethodsCRUD.screenTicketQuota(activeFilter());
            for (Object[] row : quotaRows) {
                if (filterVoyageId != -1 && ((Number) row[4]).intValue() != filterVoyageId) {
                    continue;
                }
                model.addRow(new Object[]{
                    row[0], row[3], row[1],
                    Boolean.TRUE.equals(row[2]) ? "Active" : "Inactive"
                });
            }
            jTable2.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading quotas: " + e.getMessage());
        }
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void selectRowById(javax.swing.JTable table, int idCol, int id) {
        for (int i = 0; i < table.getRowCount(); i++) {
            if (Integer.parseInt(cell(table, i, idCol)) == id) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                break;
            }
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
                        jTable2.clearSelection();
                        selectedQuotaId = -1;
                        comboTicketType.setSelectedIndex(-1);
                        txtMaxQuantity.setText("");
                        loadQuotaTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedVoyageFilterId = clickedVoyageId;
                        jTable2.clearSelection();
                        selectedQuotaId = -1;
                        comboTicketType.setSelectedIndex(-1);
                        txtMaxQuantity.setText("");
                        loadQuotaTable(selectedVoyageFilterId);
                        lastSelectedTable = null;
                    }
                }
            }
        });

        jTable2.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = jTable2.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedQuotaId = Integer.parseInt(cell(jTable2, selectedRow, 0));

                    if (jTable2.isRowSelected(selectedRow) && clickedQuotaId == selectedQuotaId) {
                        jTable2.clearSelection();
                        selectedQuotaId = -1;
                        comboTicketType.setSelectedIndex(-1);
                        txtMaxQuantity.setText("");
                        lastSelectedTable = null;
                    } else {
                        selectedQuotaId = clickedQuotaId;
                        comboTicketType.setSelectedItem(cell(jTable2, selectedRow, 1));
                        txtMaxQuantity.setText(cell(jTable2, selectedRow, 2));

                        int voyageId = -1;
                        try {
                            quotas = new VoyageTicketQuotaFunctions().getAllVoyageTicketQuota();
                        } catch (Exception ex) {
                            javax.swing.JOptionPane.showMessageDialog(screenTicket.this, "Error loading quotas: " + ex.getMessage());
                            quotas = null;
                        }
                        if (quotas != null) {
                            for (VoyageTicketQuota q : quotas) {
                                if (q.getVoyageTicketQuotaId() == clickedQuotaId) {
                                    voyageId = q.getVoyageId();
                                    break;
                                }
                            }
                        }
                        if (voyageId != -1) {
                            selectRowById(jTable1, 0, voyageId);
                            selectedVoyageFilterId = voyageId;
                            loadQuotaTable(selectedVoyageFilterId);
                            selectRowById(jTable2, 0, clickedQuotaId);
                        }
                        lastSelectedTable = jTable2;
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        comboTicketType = new javax.swing.JComboBox<>();
        txtMaxQuantity = new javax.swing.JTextField();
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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 570, -1));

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

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 80, -1, -1));

        jLabel1.setText("Voyages");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        jLabel2.setText("Quota");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 30, -1, -1));

        jLabel3.setText("Ticket Type");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 540, -1, -1));

        jLabel4.setText("Max Quantity");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 600, 90, -1));

        getContentPane().add(comboTicketType, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, 140, -1));

        txtMaxQuantity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtMaxQuantityKeyTyped(evt);
            }
        });
        getContentPane().add(txtMaxQuantity, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 600, 110, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 560, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 560, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 640, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 640, -1, -1));

        jLabel7.setText("FILTER");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 180, 90, -1));

        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        getContentPane().add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 210, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        getContentPane().add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 250, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        getContentPane().add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 290, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMaxQuantityKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtMaxQuantityKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_txtMaxQuantityKeyTyped

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a quota record to toggle status!");
            return;
        }

        try {
            VoyageTicketQuotaFunctions vqf = new VoyageTicketQuotaFunctions();
            VoyageFunctions vf = new VoyageFunctions();

            if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) return;

                int quotaId = Integer.parseInt(cell(jTable2, selectedRow, 0));
                VoyageTicketQuota selectedQuota = vqf.getVoyageTicketQuotaById(quotaId);

                if (selectedQuota != null) {
                    Voyage parentVoyage = vf.getVoyageById(selectedQuota.getVoyageId());
                    if (parentVoyage != null && !parentVoyage.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent voyage is inactive.");
                        return;
                    }

                    if (selectedQuota.isActive()) vqf.unactivateVoyageTicketQuota(quotaId);
                    else vqf.activateVoyageTicketQuota(quotaId);
                }
                loadQuotaTable(selectedVoyageFilterId);
                lastSelectedTable = null;
                selectedQuotaId = -1;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            if (selectedVoyageFilterId == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select a Voyage from the left table!");
                return;
            }

            String typeSel = comboTicketType.getSelectedItem() != null ? comboTicketType.getSelectedItem().toString() : "";
            String qtyStr = txtMaxQuantity.getText().trim();

            if (typeSel.isEmpty() || qtyStr.isEmpty()) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select a Ticket Type and enter Max Quantity!");
                return;
            }

            int ticketTypeId = -1;
            if (ticketTypes != null) {
                for (TicketType tt : ticketTypes) {
                    if (tt.getTypeName().equals(typeSel)) {
                        ticketTypeId = tt.getTicketTypeId();
                        break;
                    }
                }
            }
            if (ticketTypeId == -1) {
                javax.swing.JOptionPane.showMessageDialog(this, "Invalid Ticket Type selection!");
                return;
            }

            int maxQuantity = Integer.parseInt(qtyStr);
            if (maxQuantity <= 0) {
                javax.swing.JOptionPane.showMessageDialog(this, "Max Quantity must be greater than 0!");
                return;
            }

            VoyageTicketQuotaFunctions vqf = new VoyageTicketQuotaFunctions();
            quotas = vqf.getAllVoyageTicketQuota();
            if (quotas != null) {
                for (VoyageTicketQuota q : quotas) {
                    if (q.isActive() && q.getVoyageId() == selectedVoyageFilterId && q.getTicketTypeId() == ticketTypeId) {
                        javax.swing.JOptionPane.showMessageDialog(this, "This Ticket Type already has a quota for this voyage!");
                        return;
                    }
                }
            }

            VoyageTicketQuota newQuota = new VoyageTicketQuota();
            newQuota.setVoyageId(selectedVoyageFilterId);
            newQuota.setTicketTypeId(ticketTypeId);
            newQuota.setMaxQuantity(maxQuantity);
            newQuota.setIsActive(true);

            vqf.addVoyageTicketQuota(newQuota);
            loadQuotaTable(selectedVoyageFilterId);
            comboTicketType.setSelectedIndex(-1);
            txtMaxQuantity.setText("");
            javax.swing.JOptionPane.showMessageDialog(this, "Quota added successfully!");
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid number format!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a quota record to update!");
            return;
        }

        try {
            VoyageTicketQuotaFunctions vqf = new VoyageTicketQuotaFunctions();

            if (lastSelectedTable == jTable2) {
                int selectedRow = jTable2.getSelectedRow();
                if (selectedRow == -1) return;

                int quotaId = Integer.parseInt(cell(jTable2, selectedRow, 0));
                String typeSel = comboTicketType.getSelectedItem() != null ? comboTicketType.getSelectedItem().toString() : "";
                String qtyStr = txtMaxQuantity.getText().trim();

                if (typeSel.isEmpty() || qtyStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Ticket Type and enter Max Quantity!");
                    return;
                }

                int ticketTypeId = -1;
                if (ticketTypes != null) {
                    for (TicketType tt : ticketTypes) {
                        if (tt.getTypeName().equals(typeSel)) {
                            ticketTypeId = tt.getTicketTypeId();
                            break;
                        }
                    }
                }
                if (ticketTypeId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Invalid Ticket Type selection!");
                    return;
                }

                int maxQuantity = Integer.parseInt(qtyStr);
                if (maxQuantity <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Max Quantity must be greater than 0!");
                    return;
                }

                quotas = vqf.getAllVoyageTicketQuota();
                if (quotas != null) {
                    for (VoyageTicketQuota q : quotas) {
                        if (q.isActive()
                                && q.getVoyageTicketQuotaId() != quotaId
                                && q.getVoyageId() == selectedVoyageFilterId
                                && q.getTicketTypeId() == ticketTypeId) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Ticket Type already has a quota for this voyage!");
                            return;
                        }
                    }
                }

                VoyageTicketQuota updatedQuota = vqf.getVoyageTicketQuotaById(quotaId);
                updatedQuota.setTicketTypeId(ticketTypeId);
                updatedQuota.setMaxQuantity(maxQuantity);

                vqf.updateVoyageTicketQuota(updatedQuota);
                loadQuotaTable(selectedVoyageFilterId);
                lastSelectedTable = null;
                selectedQuotaId = -1;
                jTable2.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Quota updated successfully!");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid number format!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private Boolean activeFilter() {
        if (checkActive.isSelected()) {
            return Boolean.TRUE;
        }
        if (checkInactive.isSelected()) {
            return Boolean.FALSE;
        }
        return null;
    }

    private void reloadFilteredTables() {
        loadVoyageTable();
        loadQuotaTable(selectedVoyageFilterId);
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable != jTable2) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a quota record to delete!");
            return;
        }

        try {
            int selectedRow = jTable2.getSelectedRow();
            if (selectedRow == -1) {
                return;
            }

            int quotaId = Integer.parseInt(cell(jTable2, selectedRow, 0));

            int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this quota?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                return;
            }

            VoyageTicketQuotaFunctions vqf = new VoyageTicketQuotaFunctions();
            vqf.deleteVoyageTicketQuota(quotaId);
            loadQuotaTable(selectedVoyageFilterId);
            lastSelectedTable = null;
            selectedQuotaId = -1;
            comboTicketType.setSelectedIndex(-1);
            txtMaxQuantity.setText("");
            javax.swing.JOptionPane.showMessageDialog(this, "Quota deleted successfully!");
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
        java.awt.EventQueue.invokeLater(() -> new screenTicket().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JComboBox<String> comboTicketType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField txtMaxQuantity;
    // End of variables declaration//GEN-END:variables
}
