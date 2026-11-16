/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.PassengerType;
import classes.TicketType;
import functions.PassengerTypeFunctions;
import functions.TicketTypeFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenPassangerTicketType extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenPassangerTicketType.class.getName());
    private List<PassengerType> passengerTypes;
    private List<TicketType> ticketTypes;
    private int selectedPassengerTypeId = -1;
    private int selectedTicketTypeId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenPassangerTicketType
     */
    public screenPassangerTicketType() {
        initComponents();
        loadTables();
        setupListeners();
        tablePassangerType.setDefaultEditor(Object.class, null);
        tableTicketType.setDefaultEditor(Object.class, null);

        txtBaggage.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent evt) {
                char c = evt.getKeyChar();
                if (c != java.awt.event.KeyEvent.CHAR_UNDEFINED && !Character.isDigit(c)) {
                    evt.consume();
                }
            }
        });
    }

    private void loadTables() {
        loadPassengerTypeTable();
        loadTicketTypeTable();
    }

    private void loadPassengerTypeTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Type ID", "Type Name", "Discount Rate", "System Status"});

            PassengerTypeFunctions ptf = new PassengerTypeFunctions();
            passengerTypes = ptf.getAllPassengerType();
            if (passengerTypes == null) {
                passengerTypes = new java.util.ArrayList<>();
            }

            for (PassengerType pt : passengerTypes) {
                model.addRow(new Object[]{
                    pt.getPassengerTypeId(), pt.getTypeName(),
                    pt.getDiscountRate() != null ? pt.getDiscountRate().toString() : "",
                    pt.isActive() ? "Active" : "Inactive"
                });
            }
            tablePassangerType.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading passenger types: " + e.getMessage());
        }
    }

    private void loadTicketTypeTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Type ID", "Type Name", "Price Multiplier", "Baggage (kg)", "System Status"});

            TicketTypeFunctions ttf = new TicketTypeFunctions();
            ticketTypes = ttf.getAllTicketType();
            if (ticketTypes == null) {
                ticketTypes = new java.util.ArrayList<>();
            }

            for (TicketType tt : ticketTypes) {
                model.addRow(new Object[]{
                    tt.getTicketTypeId(), tt.getTypeName(),
                    tt.getPriceMultiplier() != null ? tt.getPriceMultiplier().toString() : "",
                    tt.getBaggageAllowanceKg(),
                    tt.isActive() ? "Active" : "Inactive"
                });
            }
            tableTicketType.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading ticket types: " + e.getMessage());
        }
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void clearPassengerFields() {
        txtPassangerType.setText("");
        txtDiscountRate.setText("");
    }

    private void clearTicketFields() {
        txtTicketType.setText("");
        txtPriceMultiplier.setText("");
        txtBaggage.setText("");
    }

    private void setupListeners() {
        tablePassangerType.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tablePassangerType.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedId = Integer.parseInt(cell(tablePassangerType, selectedRow, 0));

                    if (tablePassangerType.isRowSelected(selectedRow) && clickedId == selectedPassengerTypeId) {
                        tablePassangerType.clearSelection();
                        selectedPassengerTypeId = -1;
                        clearPassengerFields();
                        lastSelectedTable = null;
                    } else {
                        selectedPassengerTypeId = clickedId;
                        txtPassangerType.setText(cell(tablePassangerType, selectedRow, 1));
                        txtDiscountRate.setText(cell(tablePassangerType, selectedRow, 2));
                        lastSelectedTable = tablePassangerType;
                    }
                }
            }
        });

        tableTicketType.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableTicketType.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedId = Integer.parseInt(cell(tableTicketType, selectedRow, 0));

                    if (tableTicketType.isRowSelected(selectedRow) && clickedId == selectedTicketTypeId) {
                        tableTicketType.clearSelection();
                        selectedTicketTypeId = -1;
                        clearTicketFields();
                        lastSelectedTable = null;
                    } else {
                        selectedTicketTypeId = clickedId;
                        txtTicketType.setText(cell(tableTicketType, selectedRow, 1));
                        txtPriceMultiplier.setText(cell(tableTicketType, selectedRow, 2));
                        txtBaggage.setText(cell(tableTicketType, selectedRow, 3));
                        lastSelectedTable = tableTicketType;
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
        tableTicketType = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablePassangerType = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtDiscountRate = new javax.swing.JTextField();
        txtPassangerType = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtTicketType = new javax.swing.JTextField();
        txtPriceMultiplier = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtBaggage = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableTicketType.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableTicketType);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 120, -1, -1));

        jLabel1.setText("Ticket Type");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 50, -1, -1));

        jLabel2.setText("Passanger Type");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, -1, -1));

        tablePassangerType.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tablePassangerType);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, -1, -1));

        jLabel3.setText("Passanger Type");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 600, -1, -1));

        jLabel4.setText("Discount Rate");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 640, 90, -1));

        txtDiscountRate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDiscountRateKeyTyped(evt);
            }
        });
        getContentPane().add(txtDiscountRate, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 630, 100, -1));
        getContentPane().add(txtPassangerType, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 600, 100, -1));

        jLabel5.setText("Ticket Type");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 600, -1, -1));

        jLabel6.setText("Price Multiplier");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 640, 90, -1));
        getContentPane().add(txtTicketType, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 600, 100, -1));

        txtPriceMultiplier.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPriceMultiplierKeyTyped(evt);
            }
        });
        getContentPane().add(txtPriceMultiplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 630, 100, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 530, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 580, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 630, -1, -1));

        jLabel7.setText("Baggage");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 570, -1, -1));
        getContentPane().add(txtBaggage, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 560, 100, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            PassengerTypeFunctions ptf = new PassengerTypeFunctions();
            TicketTypeFunctions ttf = new TicketTypeFunctions();

            String pName = txtPassangerType.getText().trim();
            String pRate = txtDiscountRate.getText().trim();
            String tName = txtTicketType.getText().trim();
            String tMult = txtPriceMultiplier.getText().trim();

            boolean pFilled = !pName.isEmpty() || !pRate.isEmpty();
            boolean tFilled = !tName.isEmpty() || !tMult.isEmpty();

            if (pFilled && tFilled) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please fill only one side (Passenger Type or Ticket Type)!");
                return;
            }
            if (!pFilled && !tFilled) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please fill the fields!");
                return;
            }

            if (pFilled) {
                if (pName.isEmpty() || pRate.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Passenger Type name and Discount Rate!");
                    return;
                }

                passengerTypes = ptf.getAllPassengerType();
                if (passengerTypes != null) {
                    for (PassengerType pt : passengerTypes) {
                        if (pName.equalsIgnoreCase(pt.getTypeName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Passenger Type already exists in the database!");
                            return;
                        }
                    }
                }

                PassengerType newType = new PassengerType();
                newType.setTypeName(pName);
                newType.setDiscountRate(new java.math.BigDecimal(pRate));
                newType.setIsActive(true);

                ptf.addPassengerType(newType);
                loadPassengerTypeTable();
                clearPassengerFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Passenger Type added successfully!");

            } else {
                String baggageStr = txtBaggage.getText().trim();
                if (tName.isEmpty() || tMult.isEmpty() || baggageStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Ticket Type name, Price Multiplier and Baggage (kg)!");
                    return;
                }

                ticketTypes = ttf.getAllTicketType();
                if (ticketTypes != null) {
                    for (TicketType tt : ticketTypes) {
                        if (tName.equalsIgnoreCase(tt.getTypeName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Ticket Type already exists in the database!");
                            return;
                        }
                    }
                }

                TicketType newType = new TicketType();
                newType.setTypeName(tName);
                newType.setPriceMultiplier(new java.math.BigDecimal(tMult));
                newType.setBaggageAllowanceKg(Integer.parseInt(baggageStr));
                newType.setIsActive(true);

                ttf.addTicketType(newType);
                loadTicketTypeTable();
                clearTicketFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket Type added successfully!");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid number format!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to update!");
            return;
        }

        try {
            PassengerTypeFunctions ptf = new PassengerTypeFunctions();
            TicketTypeFunctions ttf = new TicketTypeFunctions();

            if (lastSelectedTable == tablePassangerType) {
                int selectedRow = tablePassangerType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tablePassangerType, selectedRow, 0));
                String pName = txtPassangerType.getText().trim();
                String pRate = txtDiscountRate.getText().trim();

                if (pName.isEmpty() || pRate.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Passenger Type name and Discount Rate!");
                    return;
                }

                passengerTypes = ptf.getAllPassengerType();
                if (passengerTypes != null) {
                    for (PassengerType pt : passengerTypes) {
                        if (pt.getPassengerTypeId() != typeId && pName.equalsIgnoreCase(pt.getTypeName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Passenger Type already exists in the database!");
                            return;
                        }
                    }
                }

                PassengerType updatedType = ptf.getPassengerTypeById(typeId);
                updatedType.setTypeName(pName);
                updatedType.setDiscountRate(new java.math.BigDecimal(pRate));

                ptf.updatePassengerType(updatedType);
                loadPassengerTypeTable();
                lastSelectedTable = null;
                selectedPassengerTypeId = -1;
                tablePassangerType.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Passenger Type updated successfully!");

            } else if (lastSelectedTable == tableTicketType) {
                int selectedRow = tableTicketType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tableTicketType, selectedRow, 0));
                String tName = txtTicketType.getText().trim();
                String tMult = txtPriceMultiplier.getText().trim();
                String baggageStr = txtBaggage.getText().trim();

                if (tName.isEmpty() || tMult.isEmpty() || baggageStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Ticket Type name, Price Multiplier and Baggage (kg)!");
                    return;
                }

                ticketTypes = ttf.getAllTicketType();
                if (ticketTypes != null) {
                    for (TicketType tt : ticketTypes) {
                        if (tt.getTicketTypeId() != typeId && tName.equalsIgnoreCase(tt.getTypeName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Ticket Type already exists in the database!");
                            return;
                        }
                    }
                }

                TicketType updatedType = ttf.getTicketTypeById(typeId);
                updatedType.setTypeName(tName);
                updatedType.setPriceMultiplier(new java.math.BigDecimal(tMult));
                updatedType.setBaggageAllowanceKg(Integer.parseInt(baggageStr));

                ttf.updateTicketType(updatedType);
                loadTicketTypeTable();
                lastSelectedTable = null;
                selectedTicketTypeId = -1;
                tableTicketType.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket Type updated successfully!");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid number format!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to toggle status!");
            return;
        }

        try {
            PassengerTypeFunctions ptf = new PassengerTypeFunctions();
            TicketTypeFunctions ttf = new TicketTypeFunctions();

            if (lastSelectedTable == tablePassangerType) {
                int selectedRow = tablePassangerType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tablePassangerType, selectedRow, 0));
                PassengerType selectedType = ptf.getPassengerTypeById(typeId);

                if (selectedType != null) {
                    if (selectedType.isActive()) ptf.unactivatePassengerType(typeId);
                    else ptf.activatePassengerType(typeId);
                }
                loadPassengerTypeTable();
                lastSelectedTable = null;
                selectedPassengerTypeId = -1;

            } else if (lastSelectedTable == tableTicketType) {
                int selectedRow = tableTicketType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tableTicketType, selectedRow, 0));
                TicketType selectedType = ttf.getTicketTypeById(typeId);

                if (selectedType != null) {
                    if (selectedType.isActive()) ttf.unactivateTicketType(typeId);
                    else ttf.activateTicketType(typeId);
                }
                loadTicketTypeTable();
                lastSelectedTable = null;
                selectedTicketTypeId = -1;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtDiscountRateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDiscountRateKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!(Character.isDigit(c) || c == '.')) {
            evt.consume();
        } else if (c == '.' && txtDiscountRate.getText().contains(".")) {
            evt.consume();
        }
    }//GEN-LAST:event_txtDiscountRateKeyTyped

    private void txtPriceMultiplierKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPriceMultiplierKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!(Character.isDigit(c) || c == '.')) {
            evt.consume();
        } else if (c == '.' && txtPriceMultiplier.getText().contains(".")) {
            evt.consume();
        }
    }//GEN-LAST:event_txtPriceMultiplierKeyTyped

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
        java.awt.EventQueue.invokeLater(() -> new screenPassangerTicketType().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tablePassangerType;
    private javax.swing.JTable tableTicketType;
    private javax.swing.JTextField txtBaggage;
    private javax.swing.JTextField txtDiscountRate;
    private javax.swing.JTextField txtPassangerType;
    private javax.swing.JTextField txtPriceMultiplier;
    private javax.swing.JTextField txtTicketType;
    // End of variables declaration//GEN-END:variables
}
