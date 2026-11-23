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
        this.setLocationRelativeTo(null);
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
                if (matchesStatusFilter(pt.isActive())) {
                    model.addRow(new Object[]{
                        pt.getPassengerTypeId(), pt.getTypeName(),
                        pt.getDiscountRate() != null ? pt.getDiscountRate().toString() : "",
                        pt.isActive() ? "Active" : "Inactive"
                    });
                }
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
                if (matchesStatusFilter(tt.isActive())) {
                    model.addRow(new Object[]{
                        tt.getTicketTypeId(), tt.getTypeName(),
                        tt.getPriceMultiplier() != null ? tt.getPriceMultiplier().toString() : "",
                        tt.getBaggageAllowanceKg(),
                        tt.isActive() ? "Active" : "Inactive"
                    });
                }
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

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jLabel8 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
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
        jLabel7 = new javax.swing.JLabel();
        txtBaggage = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnAdd.setBackground(new java.awt.Color(32, 150, 95));
        btnAdd.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("✚ Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(36, 123, 160));
        btnUpdate.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("✎ Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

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

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("FILTER");

        jButton1.setBackground(new java.awt.Color(19, 41, 61));
        jButton1.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("↩");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAdd, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnUpdate)))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jButton1)
                .addGap(61, 61, 61)
                .addComponent(jLabel8)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(63, 63, 63)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(btnDelete)
                .addContainerGap(178, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        tableTicketType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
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

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 70, -1, 490));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Ticket Type");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Passanger Type");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        tablePassangerType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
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

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, 490));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Passanger Type");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 580, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Discount Rate");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 630, 130, -1));

        txtDiscountRate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtDiscountRate.setForeground(new java.awt.Color(19, 41, 61));
        txtDiscountRate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtDiscountRateKeyTyped(evt);
            }
        });
        jPanel3.add(txtDiscountRate, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 620, 120, -1));

        txtPassangerType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassangerType.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtPassangerType, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 580, 120, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Ticket Type");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 620, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Price Multiplier");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 660, 90, -1));

        txtTicketType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtTicketType.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtTicketType, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 620, 130, -1));

        txtPriceMultiplier.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPriceMultiplier.setForeground(new java.awt.Color(19, 41, 61));
        txtPriceMultiplier.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtPriceMultiplierKeyTyped(evt);
            }
        });
        jPanel3.add(txtPriceMultiplier, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 660, 130, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(19, 41, 61));
        jLabel7.setText("Baggage");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 580, -1, -1));

        txtBaggage.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtBaggage.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtBaggage, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 580, 130, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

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
            logger.log(java.util.logging.Level.SEVERE, null, e);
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
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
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
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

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
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to delete!");
            return;
        }

        try {
            PassengerTypeFunctions ptf = new PassengerTypeFunctions();
            TicketTypeFunctions ttf = new TicketTypeFunctions();

            if (lastSelectedTable == tablePassangerType) {
                int selectedRow = tablePassangerType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tablePassangerType, selectedRow, 0));

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this passenger type?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                java.util.List<classes.Passenger> passengers = new functions.PassengerFunctions().getAllPassenger();
                for (classes.Passenger p : passengers) {
                    if (p.getPassengerTypeId() == typeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This passenger type is used by one or more passengers.");
                        return;
                    }
                }

                ptf.deletePassengerType(typeId);
                loadPassengerTypeTable();
                lastSelectedTable = null;
                selectedPassengerTypeId = -1;
                clearPassengerFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Passenger type deleted successfully!");

            } else if (lastSelectedTable == tableTicketType) {
                int selectedRow = tableTicketType.getSelectedRow();
                if (selectedRow == -1) return;

                int typeId = Integer.parseInt(cell(tableTicketType, selectedRow, 0));

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this ticket type?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                java.util.List<classes.Ticket> tickets = new functions.TicketFunctions().getAllTicket();
                for (classes.Ticket t : tickets) {
                    if (t.getTicketTypeId() == typeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ticket type is used by one or more tickets.");
                        return;
                    }
                }

                java.util.List<classes.VoyageTicketQuota> quotas = new functions.VoyageTicketQuotaFunctions().getAllVoyageTicketQuota();
                for (classes.VoyageTicketQuota q : quotas) {
                    if (q.getTicketTypeId() == typeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ticket type has voyage quotas.");
                        return;
                    }
                }

                java.util.List<classes.CartItem> cartItems = new functions.CartItemFunctions().getAllCartItem();
                for (classes.CartItem ci : cartItems) {
                    if (ci.getTicketTypeId() == typeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This ticket type is in one or more carts.");
                        return;
                    }
                }

                ttf.deleteTicketType(typeId);
                loadTicketTypeTable();
                lastSelectedTable = null;
                selectedTicketTypeId = -1;
                clearTicketFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Ticket type deleted successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadTables();
    }//GEN-LAST:event_checkInactiveActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAllActionPerformed
        checkAll.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        loadTables();
    }//GEN-LAST:event_checkAllActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        screenAdmin screen = new screenAdmin();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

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
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JButton jButton1;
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
    private javax.swing.JTable tablePassangerType;
    private javax.swing.JTable tableTicketType;
    private javax.swing.JTextField txtBaggage;
    private javax.swing.JTextField txtDiscountRate;
    private javax.swing.JTextField txtPassangerType;
    private javax.swing.JTextField txtPriceMultiplier;
    private javax.swing.JTextField txtTicketType;
    // End of variables declaration//GEN-END:variables
}
