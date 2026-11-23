/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Agency;
import classes.PaymentMethod;
import functions.AgencyFunctions;
import functions.PaymentMethodFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenAgencyPayment extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenAgencyPayment.class.getName());
    private List<Agency> agencies;
    private List<PaymentMethod> paymentMethods;
    private int selectedAgencyId = -1;
    private int selectedPaymentMethodId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenAgencyPayment
     */
    public screenAgencyPayment() {
        initComponents();
        this.setLocationRelativeTo(null);
        loadTables();
        setupListeners();
        btnAdd.addActionListener(this::btnAddActionPerformed);
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        tableAgency.setDefaultEditor(Object.class, null);
        tablePayment.setDefaultEditor(Object.class, null);
    }

    private void loadTables() {
        loadAgencyTable();
        loadPaymentTable();
    }

    private void loadAgencyTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Agency ID", "Agency Name", "Contact Person", "Commission Rate", "System Status"});

            AgencyFunctions af = new AgencyFunctions();
            agencies = af.getAllAgency();
            if (agencies == null) {
                agencies = new java.util.ArrayList<>();
            }

            for (Agency a : agencies) {
                if (matchesStatusFilter(a.isActive())) {
                    model.addRow(new Object[]{
                        a.getAgencyId(), a.getAgencyName(), a.getContactPerson(),
                        a.getCommissionRate() != null ? a.getCommissionRate().toString() : "",
                        a.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tableAgency.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading agencies: " + e.getMessage());
        }
    }

    private void loadPaymentTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Method ID", "Method Name", "System Status"});

            PaymentMethodFunctions pmf = new PaymentMethodFunctions();
            paymentMethods = pmf.getAllPaymentMethod();
            if (paymentMethods == null) {
                paymentMethods = new java.util.ArrayList<>();
            }

            for (PaymentMethod pm : paymentMethods) {
                if (matchesStatusFilter(pm.isActive())) {
                    model.addRow(new Object[]{
                        pm.getPaymentMethodId(), pm.getMethodName(),
                        pm.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tablePayment.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading payment methods: " + e.getMessage());
        }
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void clearAgencyFields() {
        txtAgencyName.setText("");
        txtCommsionRate.setText("");
        txtContactInfo.setText("");
    }

    private void setupListeners() {
        tableAgency.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableAgency.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedId = Integer.parseInt(cell(tableAgency, selectedRow, 0));

                    if (tableAgency.isRowSelected(selectedRow) && clickedId == selectedAgencyId) {
                        tableAgency.clearSelection();
                        selectedAgencyId = -1;
                        clearAgencyFields();
                        lastSelectedTable = null;
                    } else {
                        selectedAgencyId = clickedId;
                        txtAgencyName.setText(cell(tableAgency, selectedRow, 1));
                        txtContactInfo.setText(cell(tableAgency, selectedRow, 2));
                        txtCommsionRate.setText(cell(tableAgency, selectedRow, 3));
                        lastSelectedTable = tableAgency;
                    }
                }
            }
        });

        tablePayment.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tablePayment.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedId = Integer.parseInt(cell(tablePayment, selectedRow, 0));

                    if (tablePayment.isRowSelected(selectedRow) && clickedId == selectedPaymentMethodId) {
                        tablePayment.clearSelection();
                        selectedPaymentMethodId = -1;
                        txtPayment.setText("");
                        lastSelectedTable = null;
                    } else {
                        selectedPaymentMethodId = clickedId;
                        txtPayment.setText(cell(tablePayment, selectedRow, 1));
                        lastSelectedTable = tablePayment;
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
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableAgency = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablePayment = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtContactInfo = new javax.swing.JTextField();
        txtAgencyName = new javax.swing.JTextField();
        txtCommsionRate = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtPayment = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel1.setMinimumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(232, 241, 242));
        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(232, 241, 242)));
        jPanel2.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.setMinimumSize(new java.awt.Dimension(100, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(1000, 700));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Agecny");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Payment");

        tableAgency.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        tableAgency.setForeground(new java.awt.Color(19, 41, 61));
        tableAgency.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableAgency);

        tablePayment.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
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

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Contact Info");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Agency Name");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Commsion Rate");

        txtContactInfo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtContactInfo.setForeground(new java.awt.Color(19, 41, 61));

        txtAgencyName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtAgencyName.setForeground(new java.awt.Color(19, 41, 61));

        txtCommsionRate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCommsionRate.setForeground(new java.awt.Color(19, 41, 61));
        txtCommsionRate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCommsionRateKeyTyped(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Method Name");

        txtPayment.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPayment.setForeground(new java.awt.Color(19, 41, 61));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(49, 49, 49)
                        .addComponent(txtAgencyName, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(33, 33, 33)
                        .addComponent(txtCommsionRate, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addGap(62, 62, 62)
                        .addComponent(txtContactInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 516, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtPayment, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(23, 23, 23))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(36, 36, 36)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(jLabel2))
                .addGap(18, 18, 18)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtAgencyName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(txtPayment, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(txtCommsionRate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtContactInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(57, 57, 57))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 0, 1050, 700));

        jPanel3.setBackground(new java.awt.Color(19, 41, 61));
        jPanel3.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(19, 41, 61)));
        jPanel3.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel3.setPreferredSize(new java.awt.Dimension(200, 700));

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FILTER");

        checkAll.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll.setForeground(new java.awt.Color(255, 255, 255));
        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);

        checkActive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive.setForeground(new java.awt.Color(255, 255, 255));
        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);

        checkInactive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive.setForeground(new java.awt.Color(255, 255, 255));
        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);

        btnAdd.setBackground(new java.awt.Color(32, 150, 95));
        btnAdd.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("✚ Add");

        btnUpdate.setBackground(new java.awt.Color(36, 123, 160));
        btnUpdate.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("✎ Update");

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

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addComponent(btnSoftDelete)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(68, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(btnBack)
                .addGap(41, 41, 41)
                .addComponent(jLabel7)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(18, 18, 18)
                .addComponent(checkActive)
                .addGap(18, 18, 18)
                .addComponent(checkInactive)
                .addGap(55, 55, 55)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(195, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 150, 700));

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

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            AgencyFunctions af = new AgencyFunctions();
            PaymentMethodFunctions pmf = new PaymentMethodFunctions();

            String agencyName = txtAgencyName.getText().trim();
            String commissionRate = txtCommsionRate.getText().trim();
            String contactInfo = txtContactInfo.getText().trim();
            String methodName = txtPayment.getText().trim();

            boolean aFilled = !agencyName.isEmpty() || !commissionRate.isEmpty() || !contactInfo.isEmpty();
            boolean pFilled = !methodName.isEmpty();

            if (aFilled && pFilled) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please fill only one side (Agency or Payment Method)!");
                return;
            }
            if (!aFilled && !pFilled) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please fill the fields!");
                return;
            }

            if (aFilled) {
                if (agencyName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Agency Name!");
                    return;
                }

                agencies = af.getAllAgency();
                if (agencies != null) {
                    for (Agency a : agencies) {
                        if (agencyName.equalsIgnoreCase(a.getAgencyName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Agency already exists in the database!");
                            return;
                        }
                    }
                }

                Agency newAgency = new Agency();
                newAgency.setAgencyName(agencyName);
                newAgency.setContactPerson(contactInfo.isEmpty() ? null : contactInfo);
                newAgency.setCommissionRate(commissionRate.isEmpty() ? null : new java.math.BigDecimal(commissionRate));
                newAgency.setIsActive(true);

                af.addAgency(newAgency);
                loadAgencyTable();
                clearAgencyFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Agency added successfully!");

            } else {
                if (methodName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Method Name!");
                    return;
                }

                paymentMethods = pmf.getAllPaymentMethod();
                if (paymentMethods != null) {
                    for (PaymentMethod pm : paymentMethods) {
                        if (methodName.equalsIgnoreCase(pm.getMethodName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Payment Method already exists in the database!");
                            return;
                        }
                    }
                }

                PaymentMethod newMethod = new PaymentMethod();
                newMethod.setMethodName(methodName);
                newMethod.setIsActive(true);

                pmf.addPaymentMethod(newMethod);
                loadPaymentTable();
                txtPayment.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Payment Method added successfully!");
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
            AgencyFunctions af = new AgencyFunctions();
            PaymentMethodFunctions pmf = new PaymentMethodFunctions();

            if (lastSelectedTable == tableAgency) {
                int selectedRow = tableAgency.getSelectedRow();
                if (selectedRow == -1) return;

                int agencyId = Integer.parseInt(cell(tableAgency, selectedRow, 0));
                String agencyName = txtAgencyName.getText().trim();
                String commissionRate = txtCommsionRate.getText().trim();
                String contactInfo = txtContactInfo.getText().trim();

                if (agencyName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Agency Name!");
                    return;
                }

                agencies = af.getAllAgency();
                if (agencies != null) {
                    for (Agency a : agencies) {
                        if (a.getAgencyId() != agencyId && agencyName.equalsIgnoreCase(a.getAgencyName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Agency already exists in the database!");
                            return;
                        }
                    }
                }

                Agency updatedAgency = af.getAgencyById(agencyId);
                updatedAgency.setAgencyName(agencyName);
                updatedAgency.setContactPerson(contactInfo.isEmpty() ? null : contactInfo);
                updatedAgency.setCommissionRate(commissionRate.isEmpty() ? null : new java.math.BigDecimal(commissionRate));

                af.updateAgency(updatedAgency);
                loadAgencyTable();
                lastSelectedTable = null;
                selectedAgencyId = -1;
                tableAgency.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Agency updated successfully!");

            } else if (lastSelectedTable == tablePayment) {
                int selectedRow = tablePayment.getSelectedRow();
                if (selectedRow == -1) return;

                int methodId = Integer.parseInt(cell(tablePayment, selectedRow, 0));
                String methodName = txtPayment.getText().trim();

                if (methodName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Method Name!");
                    return;
                }

                paymentMethods = pmf.getAllPaymentMethod();
                if (paymentMethods != null) {
                    for (PaymentMethod pm : paymentMethods) {
                        if (pm.getPaymentMethodId() != methodId && methodName.equalsIgnoreCase(pm.getMethodName())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Payment Method already exists in the database!");
                            return;
                        }
                    }
                }

                PaymentMethod updatedMethod = pmf.getPaymentMethodById(methodId);
                updatedMethod.setMethodName(methodName);

                pmf.updatePaymentMethod(updatedMethod);
                loadPaymentTable();
                lastSelectedTable = null;
                selectedPaymentMethodId = -1;
                tablePayment.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Payment Method updated successfully!");
            }
        } catch (NumberFormatException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Invalid number format!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to delete!");
            return;
        }

        try {
            AgencyFunctions af = new AgencyFunctions();
            PaymentMethodFunctions pmf = new PaymentMethodFunctions();

            if (lastSelectedTable == tableAgency) {
                int selectedRow = tableAgency.getSelectedRow();
                if (selectedRow == -1) return;

                int agencyId = Integer.parseInt(cell(tableAgency, selectedRow, 0));

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this agency?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                java.util.List<classes.Ticket> tickets = new functions.TicketFunctions().getAllTicket();
                for (classes.Ticket t : tickets) {
                    if (t.getAgencyId() != null && t.getAgencyId() == agencyId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This agency is used by one or more tickets.");
                        return;
                    }
                }

                af.deleteAgency(agencyId);
                loadAgencyTable();
                lastSelectedTable = null;
                selectedAgencyId = -1;
                clearAgencyFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Agency deleted successfully!");

            } else if (lastSelectedTable == tablePayment) {
                int selectedRow = tablePayment.getSelectedRow();
                if (selectedRow == -1) return;

                int methodId = Integer.parseInt(cell(tablePayment, selectedRow, 0));

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this payment method?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                java.util.List<classes.Payment> payments = new functions.PaymentFunctions().getAllPayment();
                for (classes.Payment p : payments) {
                    if (p.getPaymentMethodId() == methodId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This payment method is used by one or more payments.");
                        return;
                    }
                }

                pmf.deletePaymentMethod(methodId);
                loadPaymentTable();
                lastSelectedTable = null;
                selectedPaymentMethodId = -1;
                txtPayment.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Payment method deleted successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void txtCommsionRateKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCommsionRateKeyTyped
        char c = evt.getKeyChar();
        if (c == java.awt.event.KeyEvent.CHAR_UNDEFINED) return;
        if (!(Character.isDigit(c) || c == '.')) {
            evt.consume();
        } else if (c == '.' && txtCommsionRate.getText().contains(".")) {
            evt.consume();
        }
    }//GEN-LAST:event_txtCommsionRateKeyTyped

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to toggle status!");
            return;
        }

        try {
            AgencyFunctions af = new AgencyFunctions();
            PaymentMethodFunctions pmf = new PaymentMethodFunctions();

            if (lastSelectedTable == tableAgency) {
                int selectedRow = tableAgency.getSelectedRow();
                if (selectedRow == -1) return;

                int agencyId = Integer.parseInt(cell(tableAgency, selectedRow, 0));
                Agency selectedAgency = af.getAgencyById(agencyId);

                if (selectedAgency != null) {
                    if (selectedAgency.isActive()) af.unactivateAgency(agencyId);
                    else af.activateAgency(agencyId);
                }
                loadAgencyTable();
                lastSelectedTable = null;
                selectedAgencyId = -1;

            } else if (lastSelectedTable == tablePayment) {
                int selectedRow = tablePayment.getSelectedRow();
                if (selectedRow == -1) return;

                int methodId = Integer.parseInt(cell(tablePayment, selectedRow, 0));
                PaymentMethod selectedMethod = pmf.getPaymentMethodById(methodId);

                if (selectedMethod != null) {
                    if (selectedMethod.isActive()) pmf.unactivatePaymentMethod(methodId);
                    else pmf.activatePaymentMethod(methodId);
                }
                loadPaymentTable();
                lastSelectedTable = null;
                selectedPaymentMethodId = -1;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }    }//GEN-LAST:event_btnSoftDeleteActionPerformed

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
        // TODO add your handling code here:
        screenAdmin screen = new screenAdmin();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new screenAgencyPayment().setVisible(true));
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
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableAgency;
    private javax.swing.JTable tablePayment;
    private javax.swing.JTextField txtAgencyName;
    private javax.swing.JTextField txtCommsionRate;
    private javax.swing.JTextField txtContactInfo;
    private javax.swing.JTextField txtPayment;
    // End of variables declaration//GEN-END:variables
}
