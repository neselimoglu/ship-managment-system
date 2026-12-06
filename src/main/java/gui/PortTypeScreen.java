
package gui;

import classes.Port;
import classes.PortType;
import classes.Country;
import functions.PortFunctions;
import functions.PortTypeFunctions;
import functions.CountryFunctions;
import java.util.List;

public class PortTypeScreen extends javax.swing.JFrame {

    private javax.swing.JTable lastSelectedTable = null;
    private String selectedPortTypeName = null;

    List<Port> ports;
    List<PortType> portTypes;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PortTypeScreen.class.getName());

    
    public PortTypeScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        loadPortAndPortTypeTables();

        tablePortType.setDefaultEditor(Object.class, null);
        tablePort.setDefaultEditor(Object.class, null);

        try {
            comboCountry.removeAllItems();

            functions.CountryFunctions countryF = new functions.CountryFunctions();
            List<classes.Country> allCountries = countryF.getAllCountry();

            for (classes.Country c : allCountries) {
                comboCountry.addItem(c.getCountryName());
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading countries: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

        comboCountry.addActionListener(e -> loadCityCombo());
        loadCityCombo();

        tablePortType.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = tablePortType;
                int selectedRow = tablePortType.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    if (evt.getClickCount() == 2) {
                        selectedPortTypeName = null;
                        tablePortType.clearSelection();
                        txtPortType.setText("");
                        txtPort.setText("");
                        txtCapacity.setText("");
                        txtCity.setSelectedIndex(-1);
                        comboCountry.setSelectedIndex(-1);
                        tablePort.clearSelection();
                        lastSelectedTable = null;
                        loadPortTable();
                        return;
                    }

                    String portTypeName = tablePortType.getValueAt(selectedRow, 1).toString();

                    if (tablePortType.isRowSelected(selectedRow) && portTypeName.equals(txtPortType.getText())) {
                        tablePortType.clearSelection();
                        selectedPortTypeName = null;
                        txtPortType.setText("");
                        txtPort.setText("");
                        txtCapacity.setText("");
                        txtCity.setSelectedIndex(-1);
                        comboCountry.setSelectedIndex(-1);
                        tablePort.clearSelection();
                        lastSelectedTable = null;
                        loadPortTable();
                    } else {
                        txtPortType.setText(portTypeName);
                        txtPort.setText("");
                        txtCapacity.setText("");
                        txtCity.setSelectedIndex(-1);
                        comboCountry.setSelectedIndex(-1);

                        selectedPortTypeName = portTypeName;
                        tablePort.clearSelection();
                        loadPortTable();
                    }
                }
            }
        });

        tablePort.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lastSelectedTable = tablePort;
                int selectedRow = tablePort.rowAtPoint(evt.getPoint());

                if (selectedRow != -1) {
                    String portName = tablePort.getValueAt(selectedRow, 1).toString();
                    String countryName = tablePort.getValueAt(selectedRow, 2).toString();
                    String portTypeName = tablePort.getValueAt(selectedRow, 3).toString();
                    String capacityVal = tablePort.getValueAt(selectedRow, 4).toString();

                    Object cityObj = tablePort.getValueAt(selectedRow, 5);
                    String cityVal = cityObj != null ? cityObj.toString() : "";

                    if (tablePort.isRowSelected(selectedRow) && portName.equals(txtPort.getText())) {
                        tablePort.clearSelection();
                        txtPort.setText("");
                        txtPortType.setText("");
                        txtCapacity.setText("");

                        txtCity.setSelectedIndex(-1);
                        comboCountry.setSelectedIndex(-1);
                        tablePortType.clearSelection();
                        lastSelectedTable = null;
                    } else {
                        txtPort.setText(portName);
                        txtPortType.setText(portTypeName);
                        txtCapacity.setText(capacityVal);

                        comboCountry.setSelectedItem(countryName);
                        txtCity.setSelectedItem(cityVal);

                        for (int i = 0; i < tablePortType.getRowCount(); i++) {
                            Object ptVal = tablePortType.getValueAt(i, 1);
                            if (ptVal != null && ptVal.toString().equalsIgnoreCase(portTypeName)) {
                                tablePortType.setRowSelectionInterval(i, i);
                                tablePortType.scrollRectToVisible(tablePortType.getCellRect(i, 0, true));
                                break;
                            }
                        }
                    }
                }
            }
        });
    }

    private void loadCityCombo() {
        try {
            txtCity.removeAllItems();
            txtCity.addItem("");

            String selectedCountry = comboCountry.getSelectedItem() != null ? comboCountry.getSelectedItem().toString() : "";
            if (selectedCountry.isEmpty()) return;

            int countryId = -1;
            for (Country c : new CountryFunctions().getAllCountry()) {
                if (c.getCountryName().equalsIgnoreCase(selectedCountry)) {
                    countryId = c.getCountryId();
                    break;
                }
            }
            if (countryId == -1) return;

            for (classes.City city : new functions.CityFunctions().getAllCity()) {
                if (city.isActive() && city.getCountryId() != null && city.getCountryId() == countryId) {
                    txtCity.addItem(city.getCityName());
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private Integer findCityId() {
        String cityName = txtCity.getSelectedItem() != null ? txtCity.getSelectedItem().toString().trim() : "";
        String selectedCountry = comboCountry.getSelectedItem() != null ? comboCountry.getSelectedItem().toString() : "";
        if (cityName.isEmpty() || selectedCountry.isEmpty()) return null;

        try {
            int countryId = -1;
            for (Country c : new CountryFunctions().getAllCountry()) {
                if (c.getCountryName().equalsIgnoreCase(selectedCountry)) {
                    countryId = c.getCountryId();
                    break;
                }
            }
            if (countryId == -1) return null;

            for (classes.City city : new functions.CityFunctions().getAllCity()) {
                if (city.isActive() && city.getCountryId() != null && city.getCountryId() == countryId
                        && city.getCityName().equalsIgnoreCase(cityName)) {
                    return city.getCityId();
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private void loadPortAndPortTypeTables() {
        loadPortTypeTable();
        loadPortTable();
    }

    private void loadPortTypeTable() {
        try {
            javax.swing.table.DefaultTableModel portTypeModel = new javax.swing.table.DefaultTableModel();
            portTypeModel.setColumnIdentifiers(new String[]{"Port Type ID", "Port Type Name", "System Status"});

            PortTypeFunctions portTypeF = new PortTypeFunctions();
            portTypes = portTypeF.getAllPortType();

            for (PortType pt : portTypes) {
                if (matchesStatusFilter(pt.isActive())) {
                    portTypeModel.addRow(new Object[]{
                        pt.getPortTypeId(),
                        pt.getTypeName(),
                        pt.isActive() ? "Active" : "Inactive"
                    });
                }
            }

            tablePortType.setModel(portTypeModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading port types: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void loadPortTable() {
        try {
            javax.swing.table.DefaultTableModel portModel = new javax.swing.table.DefaultTableModel();
            portModel.setColumnIdentifiers(new String[]{"Port ID", "Port Name", "Country Name", "Port Type Name", "Capacity", "City", "System Status"});

            List<Object[]> portRows = database.SelectAllMethodsCRUD.screenPortType(activeFilter());
            for (Object[] row : portRows) {
                if (selectedPortTypeName != null
                        && (row[5] == null || !selectedPortTypeName.equalsIgnoreCase(row[5].toString()))) {
                    continue;
                }
                portModel.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[4],
                    row[5],
                    row[2],
                    row[6],
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Inactive"
                });
            }

            tablePort.setModel(portModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading ports: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablePortType = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tablePort = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtPortType = new javax.swing.JTextField();
        txtPort = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        comboCountry = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtCapacity = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtCity = new javax.swing.JComboBox<>();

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

        buttonGroup1.add(checkAll);
        checkAll.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll.setForeground(new java.awt.Color(255, 255, 255));
        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);

        buttonGroup1.add(checkActive);
        checkActive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive.setForeground(new java.awt.Color(255, 255, 255));
        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);

        buttonGroup1.add(checkInactive);
        checkInactive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive.setForeground(new java.awt.Color(255, 255, 255));
        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);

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
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(checkAll, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(checkInactive, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnSoftDelete)
                            .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(checkActive, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(btnBack)
                .addGap(54, 54, 54)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(14, 14, 14)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(61, 61, 61)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26)
                .addComponent(btnDelete)
                .addContainerGap(160, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        tablePortType.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tablePortType.setForeground(new java.awt.Color(19, 41, 61));
        tablePortType.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablePortType);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 930, 200));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        tablePort.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tablePort.setForeground(new java.awt.Color(19, 41, 61));
        tablePort.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tablePort);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 320, 920, 200));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Port Type");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 261, 41));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Port");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 730, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Port Type:");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 550, 90, 35));

        txtPortType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPortType.setForeground(new java.awt.Color(19, 41, 61));
        txtPortType.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPortTypeKeyReleased(evt);
            }
        });
        jPanel3.add(txtPortType, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 550, 340, -1));

        txtPort.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPort.setForeground(new java.awt.Color(19, 41, 61));
        txtPort.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPortKeyReleased(evt);
            }
        });
        jPanel3.add(txtPort, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 540, 310, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Port:");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 540, 100, 30));

        comboCountry.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboCountry.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 580, 310, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Country");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 580, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("City");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 660, 80, -1));

        txtCapacity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCapacity.setForeground(new java.awt.Color(19, 41, 61));
        txtCapacity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCapacityKeyTyped(evt);
            }
        });
        jPanel3.add(txtCapacity, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 620, 310, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(19, 41, 61));
        jLabel8.setText("Capacity");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 620, -1, -1));

        txtCity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCity.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtCity, new org.netbeans.lib.awtextra.AbsoluteConstraints(640, 660, 310, -1));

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

        String typeText = txtPortType.getText().trim();
        String portText = txtPort.getText().trim();
        String capText = txtCapacity.getText().trim();
        String selectedCountry = comboCountry.getSelectedItem() != null ? comboCountry.getSelectedItem().toString() : "";

        if (typeText.isEmpty() && portText.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a port type or port name!");
            return;
        }

        if (typeText.isEmpty() && !portText.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Port cannot be added alone! Please select or enter a port type.");
            return;
        }

        int capacity = 0;
        if (!capText.isEmpty()) {
            capacity = Integer.parseInt(capText);
        }

        try {
            PortTypeFunctions portTypeF = new PortTypeFunctions();
            PortFunctions portF = new PortFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (!typeText.isEmpty() && portText.isEmpty()) {
                portTypes = portTypeF.getAllPortType();
                boolean typeExists = false;
                for (PortType pt : portTypes) {
                    if (pt.getTypeName().equalsIgnoreCase(typeText)) {
                        typeExists = true;
                        break;
                    }
                }

                if (typeExists) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Port type already exists!");
                    return;
                }

                PortType newType = new PortType();
                newType.setTypeName(typeText);
                portTypeF.addPortType(newType);
                loadPortAndPortTypeTables();
                txtPortType.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Port type added successfully!");

            } else if (!typeText.isEmpty() && !portText.isEmpty()) {
                if (capacity <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid capacity (greater than 0)!");
                    return;
                }
                if (selectedCountry.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a country for the port!");
                    return;
                }

                ports = portF.getAllPort();
                boolean portExists = false;
                for (Port p : ports) {
                    if (p.getPortName().equalsIgnoreCase(portText)) {
                        portExists = true;
                        break;
                    }
                }

                if (portExists) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Port already exists!");
                    return;
                }

                portTypes = portTypeF.getAllPortType();
                PortType targetType = null;
                for (PortType pt : portTypes) {
                    if (pt.getTypeName().equalsIgnoreCase(typeText)) {
                        targetType = pt;
                        break;
                    }
                }

                if (targetType == null) {
                    targetType = new PortType();
                    targetType.setTypeName(typeText);
                    portTypeF.addPortType(targetType);
                    portTypes = portTypeF.getAllPortType();
                    for (PortType pt : portTypes) {
                        if (pt.getTypeName().equalsIgnoreCase(typeText)) {
                            targetType = pt;
                            break;
                        }
                    }
                }

                List<Country> allCountries = countryF.getAllCountry();
                int countryId = -1;
                for (Country c : allCountries) {
                    if (c.getCountryName().equalsIgnoreCase(selectedCountry)) {
                        countryId = c.getCountryId();
                        break;
                    }
                }

                if (countryId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Invalid country selected!");
                    return;
                }

                Integer cityId = findCityId();
                if (cityId == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a valid city for the selected country!");
                    return;
                }

                Port newPort = new Port();
                newPort.setPortName(portText);
                newPort.setCityId(cityId);
                newPort.setPortTypeId(targetType.getPortTypeId());
                newPort.setCountryId(countryId);
                newPort.setCapacity(capacity);

                portF.addPort(newPort);

                loadPortAndPortTypeTables();
                txtPortType.setText("");
                txtPort.setText("");
                txtCity.setSelectedIndex(-1);
                txtCapacity.setText("");
                comboCountry.setSelectedIndex(-1);
                javax.swing.JOptionPane.showMessageDialog(this, "Port added successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type or port to update!");
            return;
        }

        try {
            PortTypeFunctions portTypeF = new PortTypeFunctions();
            PortFunctions portF = new PortFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (lastSelectedTable == tablePort) {
                int selectedRow = tablePort.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port to update!");
                    return;
                }

                String newPortName = txtPort.getText().trim();
                String typeNameText = txtPortType.getText().trim();
                String capText = txtCapacity.getText().trim();
                String selectedCountry = comboCountry.getSelectedItem() != null ? comboCountry.getSelectedItem().toString() : "";

                if (newPortName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Port name cannot be empty!");
                    return;
                }
                if (selectedCountry.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a country!");
                    return;
                }

                int capacity = 0;
                if (!capText.isEmpty()) {
                    capacity = Integer.parseInt(capText);
                }
                if (capacity <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid capacity (greater than 0)!");
                    return;
                }

                int portId = Integer.parseInt(tablePort.getValueAt(selectedRow, 0).toString());

                portTypes = portTypeF.getAllPortType();
                PortType targetType = null;
                for (PortType pt : portTypes) {
                    if (pt.getTypeName().equalsIgnoreCase(typeNameText)) {
                        targetType = pt;
                        break;
                    }
                }

                if (targetType == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select or enter a valid port type!");
                    return;
                }

                List<Country> allCountries = countryF.getAllCountry();
                int countryId = -1;
                for (Country c : allCountries) {
                    if (c.getCountryName().equalsIgnoreCase(selectedCountry)) {
                        countryId = c.getCountryId();
                        break;
                    }
                }

                Integer cityId = findCityId();
                if (cityId == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a valid city for the selected country!");
                    return;
                }

                Port updatedPort = portF.getPortById(portId);
                if (updatedPort == null) {
                    updatedPort = new Port();
                    updatedPort.setPortId(portId);
                }

                updatedPort.setPortName(newPortName);
                updatedPort.setCityId(cityId);
                updatedPort.setPortTypeId(targetType.getPortTypeId());
                updatedPort.setCountryId(countryId);
                updatedPort.setCapacity(capacity);

                portF.updatePort(updatedPort);
                loadPortAndPortTypeTables();
                txtPort.setText("");
                txtPortType.setText("");
                txtCity.setSelectedIndex(-1);
                txtCapacity.setText("");
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                tablePortType.clearSelection();
                tablePort.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Port updated successfully!");

            } else if (lastSelectedTable == tablePortType) {
                int selectedRow = tablePortType.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type to update!");
                    return;
                }

                String newTypeName = txtPortType.getText().trim();
                if (newTypeName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Port type name cannot be empty!");
                    return;
                }

                int portTypeId = Integer.parseInt(tablePortType.getValueAt(selectedRow, 0).toString());

                PortType updatedType = new PortType();
                updatedType.setPortTypeId(portTypeId);
                updatedType.setTypeName(newTypeName);

                portTypeF.updatePortType(updatedType);
                loadPortAndPortTypeTables();
                txtPortType.setText("");
                txtPort.setText("");
                txtCapacity.setText("");
                txtCity.setSelectedIndex(-1);
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                tablePortType.clearSelection();
                tablePort.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Port type updated successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type or port to deactivate!");
            return;
        }

        try {
            PortTypeFunctions portTypeF = new PortTypeFunctions();
            PortFunctions portF = new PortFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (lastSelectedTable == tablePort) {
                int selectedRow = tablePort.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port to deactivate!");
                    return;
                }

                int portId = Integer.parseInt(tablePort.getValueAt(selectedRow, 0).toString());
                Port selectedPort = portF.getPortById(portId);
                if (selectedPort != null) {
                    if (selectedPort.isActive()) {
                        portF.unactivatePort(portId);
                    } else {
                        PortType parentType = selectedPort.getPortTypeId() != null
                                ? portTypeF.getPortTypeById(selectedPort.getPortTypeId()) : null;
                        Country parentCountry = selectedPort.getCountryId() != null
                                ? countryF.getCountryById(selectedPort.getCountryId()) : null;
                        if ((parentType != null && !parentType.isActive())
                                || (parentCountry != null && !parentCountry.isActive())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent port type or country is inactive.");
                            return;
                        }
                        portF.activatePort(portId);
                    }
                }
                loadPortAndPortTypeTables();
                txtPort.setText("");
                txtPortType.setText("");
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Port status updated!");

            } else if (lastSelectedTable == tablePortType) {
                int selectedRow = tablePortType.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type to deactivate!");
                    return;
                }

                int portTypeId = Integer.parseInt(tablePortType.getValueAt(selectedRow, 0).toString());
                PortType selectedType = portTypeF.getPortTypeById(portTypeId);
                boolean activating = selectedType != null && !selectedType.isActive();

                ports = portF.getAllPort();
                for (Port p : ports) {
                    if (p.getPortTypeId() != null && p.getPortTypeId().intValue() == portTypeId) {
                        if (activating) {
                            Country parentCountry = p.getCountryId() != null
                                    ? countryF.getCountryById(p.getCountryId()) : null;
                            if (parentCountry == null || parentCountry.isActive()) {
                                portF.activatePort(p.getPortId());
                            }
                        } else {
                            portF.unactivatePort(p.getPortId());
                        }
                    }
                }

                if (activating) portTypeF.activatePortType(portTypeId);
                else portTypeF.unactivatePortType(portTypeId);
                loadPortAndPortTypeTables();
                txtPortType.setText("");
                txtPort.setText("");
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, activating
                        ? "Port type and its ports activated successfully!"
                        : "Port type and its ports deactivated successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void txtPortTypeKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPortTypeKeyReleased

        String text = txtPortType.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tablePortType.clearSelection();
            tablePort.clearSelection();
            txtPort.setText("");
            txtCapacity.setText("");
            txtCity.setSelectedIndex(-1);
            comboCountry.setSelectedIndex(-1);
            lastSelectedTable = null;
            selectedPortTypeName = null;
            loadPortTable();
            return;
        }

        boolean found = false;
        for (int i = 0; i < tablePortType.getRowCount(); i++) {
            Object value = tablePortType.getValueAt(i, 1);

            if (value != null && value.toString().toLowerCase().startsWith(text)) {
                tablePortType.setRowSelectionInterval(i, i);
                tablePortType.scrollRectToVisible(tablePortType.getCellRect(i, 0, true));
                lastSelectedTable = tablePortType;

                txtPort.setText("");
                txtCapacity.setText("");
                txtCity.setSelectedIndex(-1);
                comboCountry.setSelectedIndex(-1);
                tablePort.clearSelection();

                String portTypeName = value.toString();
                selectedPortTypeName = portTypeName;
                tablePort.clearSelection();
                loadPortTable();

                found = true;
                break;
            }
        }

        if (!found) {
            tablePortType.clearSelection();
            tablePort.clearSelection();
            txtPort.setText("");
            txtCapacity.setText("");
            txtCity.setSelectedIndex(-1);
            comboCountry.setSelectedIndex(-1);
            lastSelectedTable = null;
            selectedPortTypeName = null;
            loadPortTable();
        }

    }//GEN-LAST:event_txtPortTypeKeyReleased

    private void txtPortKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPortKeyReleased
        String text = txtPort.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tablePort.clearSelection();
            tablePortType.clearSelection();
            comboCountry.setSelectedIndex(-1);
            txtCapacity.setText("");
            txtCity.setSelectedIndex(-1);
            txtPortType.setText("");
            lastSelectedTable = null;
            return;
        }

        boolean found = false;
        for (int i = 0; i < tablePort.getRowCount(); i++) {
            Object value = tablePort.getValueAt(i, 1);

            if (value != null && value.toString().toLowerCase().startsWith(text)) {
                tablePort.setRowSelectionInterval(i, i);
                tablePort.scrollRectToVisible(tablePort.getCellRect(i, 0, true));
                lastSelectedTable = tablePort;

                String countryName = tablePort.getValueAt(i, 2).toString();
                String portTypeName = tablePort.getValueAt(i, 3).toString();
                String capacityVal = tablePort.getValueAt(i, 4).toString();

                comboCountry.setSelectedItem(countryName);
                txtCapacity.setText(capacityVal);
                txtPortType.setText(portTypeName);

                for (int j = 0; j < tablePortType.getRowCount(); j++) {
                    Object typeVal = tablePortType.getValueAt(j, 1);
                    if (typeVal != null && typeVal.toString().equalsIgnoreCase(portTypeName)) {
                        tablePortType.setRowSelectionInterval(j, j);
                        tablePortType.scrollRectToVisible(tablePortType.getCellRect(j, 0, true));
                        break;
                    }
                }

                found = true;
                break;
            }
        }

        if (!found) {
            tablePort.clearSelection();
            tablePortType.clearSelection();
            comboCountry.setSelectedIndex(-1);
            txtCapacity.setText("");
            txtCity.setSelectedIndex(-1);
            lastSelectedTable = null;
        }

    }//GEN-LAST:event_txtPortKeyReleased

    private void txtCapacityKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCapacityKeyTyped
        char c = evt.getKeyChar();

        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }
    }//GEN-LAST:event_txtCapacityKeyTyped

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
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type or port to delete!");
            return;
        }

        try {
            PortTypeFunctions portTypeF = new PortTypeFunctions();
            PortFunctions portF = new PortFunctions();

            if (lastSelectedTable == tablePort) {
                int selectedRow = tablePort.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port to delete!");
                    return;
                }

                int portId = Integer.parseInt(tablePort.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this port?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                List<classes.RouteStop> routeStops = new functions.RouteStopFunctions().getAllRouteStop();
                for (classes.RouteStop rs : routeStops) {
                    if (rs.getPortId() == portId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This port is used in one or more route stops.");
                        return;
                    }
                }

                portF.deletePort(portId);
                loadPortAndPortTypeTables();
                txtPort.setText("");
                txtPortType.setText("");
                txtCapacity.setText("");
                txtCity.setSelectedIndex(-1);
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Port deleted successfully!");

            } else if (lastSelectedTable == tablePortType) {
                int selectedRow = tablePortType.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a port type to delete!");
                    return;
                }

                int portTypeId = Integer.parseInt(tablePortType.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this port type?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                ports = portF.getAllPort();
                for (Port p : ports) {
                    if (p.getPortTypeId() == portTypeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This port type is used by one or more ports.");
                        return;
                    }
                }

                portTypeF.deletePortType(portTypeId);
                loadPortAndPortTypeTables();
                txtPortType.setText("");
                txtPort.setText("");
                txtCapacity.setText("");
                txtCity.setSelectedIndex(-1);
                comboCountry.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Port type deleted successfully!");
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
        loadPortAndPortTypeTables();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadPortAndPortTypeTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadPortAndPortTypeTables();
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
        } catch (Exception ex) {
            java.util.logging.Logger.getLogger(PortTypeScreen.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PortTypeScreen().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JComboBox<String> comboCountry;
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
    private javax.swing.JTable tablePort;
    private javax.swing.JTable tablePortType;
    private javax.swing.JTextField txtCapacity;
    private javax.swing.JComboBox<String> txtCity;
    private javax.swing.JTextField txtPort;
    private javax.swing.JTextField txtPortType;
    // End of variables declaration//GEN-END:variables
}
