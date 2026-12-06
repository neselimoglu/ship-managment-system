
package gui;

import functions.CountryFunctions;
import functions.RegionFunctions;
import functions.CityFunctions;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import classes.Region;
import classes.Country;
import classes.City;
import database.SelectAllMethodsCRUD;

public class RegionCountryScreen extends javax.swing.JFrame {

    private javax.swing.JTable lastSelectedTable = null;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegionCountryScreen.class.getName());

    
    List<Region> regions;
    List<Country> countries;
    private String selectedRegionFilter = null;
    private String selectedCountryRegionFilter = null;
    private Integer selectedCityCountryId = null;
    private Integer selectedRegionId = null;
    private Integer selectedCountryFilterId = null;

    public RegionCountryScreen() {
        initComponents();
        this.setResizable(false);
        loadRegionAndCountryTables();

        tableCountry.setDefaultEditor(Object.class, null);
        tableRegion.setDefaultEditor(Object.class, null);

        tableRegion.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectedCountryFilterId = null;
                lastSelectedTable = tableRegion;
                int selectedRow = tableRegion.rowAtPoint(evt.getPoint());
                if (selectedRow == -1) return;
                String regionName = tableRegion.getValueAt(selectedRow, 1).toString();
                int clickedRegionId = Integer.parseInt(tableRegion.getValueAt(selectedRow, 0).toString());

                if (evt.getClickCount() == 2 || (selectedRegionId != null && selectedRegionId == clickedRegionId)) {
                    selectedRegionFilter = null;
                    selectedRegionId = null;
                    selectedCityCountryId = null;
                    txtRegion.setText("");
                    txtCity.setText("");
                    tableCountry.clearSelection();
                    tableCity.clearSelection();
                } else {
                    selectedRegionFilter = regionName;
                    selectedRegionId = clickedRegionId;
                    selectedCityCountryId = null;
                    txtRegion.setText(regionName);
                    txtCity.setText("");
                    tableCountry.clearSelection();
                }
                loadRegionAndCountryTables();
            }
        });

        tableCountry.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                selectedCountryFilterId = null;
                lastSelectedTable = tableCountry;
                int selectedRow = tableCountry.rowAtPoint(evt.getPoint());
                if (selectedRow == -1) return;
                String countryName = tableCountry.getValueAt(selectedRow, 1).toString();
                String regionName = tableCountry.getValueAt(selectedRow, 2).toString();
                int clickedCountryId = Integer.parseInt(tableCountry.getValueAt(selectedRow, 0).toString());

                if (evt.getClickCount() == 2
                        || (selectedCityCountryId != null && selectedCityCountryId == clickedCountryId)) {
                    selectedCountryRegionFilter = null;
                    selectedCityCountryId = null;
                    txtCountry.setText("");
                    txtRegion.setText("");
                    txtCity.setText("");
                    tableRegion.clearSelection();
                    tableCity.clearSelection();
                } else {
                    selectedCountryRegionFilter = regionName;
                    selectedCityCountryId = clickedCountryId;
                    txtCountry.setText(countryName);
                    txtRegion.setText(regionName);
                    txtCity.setText("");
                    tableRegion.clearSelection();
                    tableCity.clearSelection();
                }
                loadRegionAndCountryTables();
            }
        });

        tableCity.setDefaultEditor(Object.class, null);
        tableCity.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableCity.rowAtPoint(evt.getPoint());
                if (selectedRow == -1) return;
                String cityName = tableCity.getValueAt(selectedRow, 1).toString();

                if (evt.getClickCount() == 2 || (txtCity.getText() != null && txtCity.getText().equals(cityName))) {
                    txtCity.setText("");
                    tableCity.clearSelection();
                    lastSelectedTable = null;
                    selectedCountryFilterId = null;
                    if (selectedCityCountryId != null) {
                        fillCountryRegionFields(selectedCityCountryId);
                    } else {
                        txtCountry.setText("");
                        txtRegion.setText("");
                    }
                    loadRegionAndCountryTables();
                } else {
                    txtCity.setText(cityName);
                    lastSelectedTable = tableCity;
                    try {
                        Integer cityId = parseId(tableCity.getValueAt(selectedRow, 0));
                        City city = cityId != null ? new CityFunctions().getCityById(cityId) : null;
                        Integer countryId = city != null ? city.getCountryId() : null;
                        Region region = fillCountryRegionFields(countryId);
                        selectedCityCountryId = countryId;
                        selectedCountryFilterId = countryId;
                        if (region != null && region.getRegionId() != null) {
                            selectedRegionId = region.getRegionId();
                            selectedRegionFilter = region.getRegionName();
                            selectedCountryRegionFilter = region.getRegionName();
                        }
                        loadRegionAndCountryTables();
                        if (cityId != null) {
                            for (int i = 0; i < tableCity.getRowCount(); i++) {
                                if (cityId.equals(parseId(tableCity.getValueAt(i, 0)))) {
                                    tableCity.setRowSelectionInterval(i, i);
                                    tableCity.scrollRectToVisible(tableCity.getCellRect(i, 0, true));
                                    break;
                                }
                            }
                        }
                    } catch (Exception e) {
                        logger.log(java.util.logging.Level.SEVERE, null, e);
                    }
                }
            }
        });

    }

    private void loadCityTable() {
        javax.swing.table.DefaultTableModel cityModel = new javax.swing.table.DefaultTableModel();
        cityModel.setColumnIdentifiers(new String[]{"City ID", "City Name", "Country", "System Status"});

        try {
            Map<Integer, String> countryNames = new HashMap<>();
            List<Country> allCountries = new CountryFunctions().getAllCountry();
            for (Country c : allCountries) {
                countryNames.put(c.getCountryId(), c.getCountryName());
            }

            Set<Integer> allowedCountryIds = null;
            if (selectedCityCountryId != null) {
                allowedCountryIds = new HashSet<>();
                allowedCountryIds.add(selectedCityCountryId);
            } else if (selectedRegionFilter != null) {
                allowedCountryIds = new HashSet<>();
                List<Region> allRegions = new RegionFunctions().getAllRegion();
                for (Country c : allCountries) {
                    if (c.getRegionId() == null) continue;
                    for (Region r : allRegions) {
                        if (r.getRegionId() != null && r.getRegionId().intValue() == c.getRegionId().intValue()
                                && r.getRegionName() != null && r.getRegionName().equalsIgnoreCase(selectedRegionFilter)) {
                            allowedCountryIds.add(c.getCountryId());
                            break;
                        }
                    }
                }
            }

            for (City c : new CityFunctions().getAllCity()) {
                if (!matchesStatusFilter(c.isActive())) continue;
                if (allowedCountryIds != null
                        && (c.getCountryId() == null || !allowedCountryIds.contains(c.getCountryId()))) {
                    continue;
                }
                cityModel.addRow(new Object[]{
                    c.getCityId(),
                    c.getCityName(),
                    c.getCountryId() != null ? countryNames.get(c.getCountryId()) : "",
                    c.isActive() ? "Active" : "Inactive"
                });
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        tableCity.setModel(cityModel);
    }

    private void loadRegionAndCountryTables() {
        try {
            javax.swing.table.DefaultTableModel regionModel = new javax.swing.table.DefaultTableModel();
            regionModel.setColumnIdentifiers(new String[]{"Region ID", "Region Name", "System Status"});

            RegionFunctions regionF = new RegionFunctions();
            regions = regionF.getAllRegion();

            for (Region r : regions) {
                if (matchesStatusFilter(r.isActive())
                        && (selectedCountryRegionFilter == null
                            || (r.getRegionName() != null && r.getRegionName().equalsIgnoreCase(selectedCountryRegionFilter)))) {
                    regionModel.addRow(new Object[]{
                        r.getRegionId(),
                        r.getRegionName(),
                        r.isActive() ? "Active" : "Inactive"
                    });
                }
            }

            tableRegion.setModel(regionModel);

            javax.swing.table.DefaultTableModel countryModel = new javax.swing.table.DefaultTableModel();
            countryModel.setColumnIdentifiers(new String[]{"Country ID", "Country Name", "Region", "System Status"});

            List<Object[]> countryRows = SelectAllMethodsCRUD.screenRegionCountry(activeFilter());
            for (Object[] row : countryRows) {
                if (selectedRegionFilter != null
                        && (row[3] == null || !row[3].toString().equalsIgnoreCase(selectedRegionFilter))) {
                    continue;
                }
                if (selectedCountryFilterId != null
                        && !selectedCountryFilterId.equals(parseId(row[0]))) {
                    continue;
                }
                countryModel.addRow(new Object[]{
                    row[0],
                    row[1],
                    row[3],
                    Boolean.TRUE.equals(row[2]) ? "Active" : "Inactive"
                });
            }

            tableCountry.setModel(countryModel);

            loadCityTable();
            restoreTableSelections();

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private Region fillCountryRegionFields(Integer countryId) {
        txtCountry.setText("");
        txtRegion.setText("");
        if (countryId == null) return null;
        try {
            Country country = new CountryFunctions().getCountryById(countryId);
            if (country == null) return null;
            if (country.getCountryName() != null) {
                txtCountry.setText(country.getCountryName());
            }
            if (country.getRegionId() != null) {
                Region region = new RegionFunctions().getRegionById(country.getRegionId());
                if (region != null) {
                    if (region.getRegionName() != null) {
                        txtRegion.setText(region.getRegionName());
                    }
                    return region;
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private void resetSelectionAndFilters() {
        selectedRegionFilter = null;
        selectedCountryRegionFilter = null;
        selectedCityCountryId = null;
        selectedRegionId = null;
        selectedCountryFilterId = null;
        lastSelectedTable = null;
        txtRegion.setText("");
        txtCountry.setText("");
        txtCity.setText("");
        tableRegion.clearSelection();
        tableCountry.clearSelection();
        tableCity.clearSelection();
    }

    private void restoreTableSelections() {
        if (selectedRegionId != null) {
            for (int i = 0; i < tableRegion.getRowCount(); i++) {
                if (selectedRegionId.equals(parseId(tableRegion.getValueAt(i, 0)))) {
                    tableRegion.setRowSelectionInterval(i, i);
                    break;
                }
            }
        }
        if (selectedCityCountryId != null) {
            for (int i = 0; i < tableCountry.getRowCount(); i++) {
                if (selectedCityCountryId.equals(parseId(tableCountry.getValueAt(i, 0)))) {
                    tableCountry.setRowSelectionInterval(i, i);
                    break;
                }
            }
        }
    }

    private Integer parseId(Object value) {
        if (value == null) return null;
        try {
            return Integer.valueOf(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        txtCountry = new javax.swing.JTextField();
        labelCountry = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCountry = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        labelRegion = new javax.swing.JLabel();
        labelCountry1 = new javax.swing.JLabel();
        txtRegion = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableCity = new javax.swing.JTable();
        txtCity = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableRegion = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(19, 41, 61));
        jPanel3.setPreferredSize(new java.awt.Dimension(200, 700));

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

        btnUpdate.setBackground(new java.awt.Color(36, 123, 160));
        btnUpdate.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("✎ Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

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

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FILTER");

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnAdd, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(checkAll)
                        .addComponent(checkActive)
                        .addComponent(checkInactive)
                        .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(42, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(btnBack)
                .addGap(51, 51, 51)
                .addComponent(jLabel7)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(71, 71, 71)
                .addComponent(btnAdd)
                .addGap(8, 8, 8)
                .addComponent(btnUpdate)
                .addGap(8, 8, 8)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addComponent(btnDelete)
                .addContainerGap(194, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel4.setBackground(new java.awt.Color(232, 241, 242));
        jPanel4.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtCountry.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCountry.setForeground(new java.awt.Color(19, 41, 61));
        txtCountry.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCountryKeyReleased(evt);
            }
        });
        jPanel4.add(txtCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 610, 260, 30));

        labelCountry.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelCountry.setForeground(new java.awt.Color(19, 41, 61));
        labelCountry.setText("Country");
        jPanel4.add(labelCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 350, 20));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        tableCountry.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableCountry.setForeground(new java.awt.Color(19, 41, 61));
        tableCountry.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableCountry);

        jPanel4.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 260, 940, 140));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Country Name:");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 610, 160, -1));

        labelRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelRegion.setForeground(new java.awt.Color(19, 41, 61));
        labelRegion.setText("Region");
        jPanel4.add(labelRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 320, 30));

        labelCountry1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelCountry1.setForeground(new java.awt.Color(19, 41, 61));
        labelCountry1.setText("City");
        jPanel4.add(labelCountry1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 410, 350, 20));

        txtRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtRegion.setForeground(new java.awt.Color(19, 41, 61));
        txtRegion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRegionKeyReleased(evt);
            }
        });
        jPanel4.add(txtRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 620, 260, 40));

        jScrollPane3.setForeground(new java.awt.Color(19, 41, 61));

        tableCity.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableCity.setForeground(new java.awt.Color(19, 41, 61));
        tableCity.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tableCity);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, 940, 140));

        txtCity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCity.setForeground(new java.awt.Color(19, 41, 61));
        txtCity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCityKeyReleased(evt);
            }
        });
        jPanel4.add(txtCity, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 650, 260, 30));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("City Name:");
        jPanel4.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 650, 100, -1));

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        tableRegion.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableRegion.setForeground(new java.awt.Color(19, 41, 61));
        tableRegion.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableRegion);

        jPanel4.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 950, 130));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Region Name:");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 610, 140, 50));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCityKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCityKeyReleased
        String text = txtCity.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tableCity.clearSelection();
            return;
        }

        for (int i = 0; i < tableCity.getRowCount(); i++) {
            Object value = tableCity.getValueAt(i, 1);
            if (value != null && value.toString().toLowerCase().startsWith(text)) {
                tableCity.setRowSelectionInterval(i, i);
                tableCity.scrollRectToVisible(tableCity.getCellRect(i, 0, true));
                break;
            }
        }
    }//GEN-LAST:event_txtCityKeyReleased

    private void txtCountryKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCountryKeyReleased
        if (!txtRegion.getText().trim().isEmpty()) {
            return;
        }

        String text = txtCountry.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tableCountry.clearSelection();
            tableRegion.clearSelection();
            txtRegion.setText("");
            lastSelectedTable = null;
            return;
        }

        boolean found = false;
        for (int i = 0; i < tableCountry.getRowCount(); i++) {
            Object value = tableCountry.getValueAt(i, 1);

            if (value != null && value.toString().toLowerCase().startsWith(text)) {
                tableCountry.setRowSelectionInterval(i, i);
                tableCountry.scrollRectToVisible(tableCountry.getCellRect(i, 0, true));
                lastSelectedTable = tableCountry;

                String regionName = tableCountry.getValueAt(i, 2).toString();
                txtRegion.setText(regionName);

                for (int j = 0; j < tableRegion.getRowCount(); j++) {
                    Object regVal = tableRegion.getValueAt(j, 1);
                    if (regVal != null && regVal.toString().equalsIgnoreCase(regionName)) {
                        tableRegion.setRowSelectionInterval(j, j);
                        tableRegion.scrollRectToVisible(tableRegion.getCellRect(j, 0, true));
                        break;
                    }
                }

                found = true;
                break;
            }
        }

        if (!found) {
            tableCountry.clearSelection();
            tableRegion.clearSelection();
            txtRegion.setText("");
            lastSelectedTable = null;
        }
    }//GEN-LAST:event_txtCountryKeyReleased

    private void txtRegionKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRegionKeyReleased
        if (!txtCountry.getText().trim().isEmpty()) {
            return;
        }

        String text = txtRegion.getText().trim().toLowerCase();

        if (text.isEmpty()) {
            tableRegion.clearSelection();
            tableCountry.clearSelection();
            txtCountry.setText("");
            lastSelectedTable = null;
            return;
        }

        boolean found = false;
        for (int i = 0; i < tableRegion.getRowCount(); i++) {
            Object value = tableRegion.getValueAt(i, 1);

            if (value != null && value.toString().toLowerCase().startsWith(text)) {
                tableRegion.setRowSelectionInterval(i, i);
                tableRegion.scrollRectToVisible(tableRegion.getCellRect(i, 0, true));
                lastSelectedTable = tableRegion;

                txtCountry.setText("");
                tableCountry.clearSelection();

                String regionName = value.toString();
                for (int j = 0; j < tableCountry.getRowCount(); j++) {
                    Object regVal = tableCountry.getValueAt(j, 2);
                    if (regVal != null && regVal.toString().equalsIgnoreCase(regionName)) {
                        if (tableCountry.getSelectionModel().isSelectionEmpty()) {
                            tableCountry.setRowSelectionInterval(j, j);
                        } else {
                            tableCountry.addRowSelectionInterval(j, j);
                        }
                    }
                }

                found = true;
                break;
            }
        }

        if (!found) {
            tableRegion.clearSelection();
            tableCountry.clearSelection();
            txtCountry.setText("");
            lastSelectedTable = null;
        }
    }//GEN-LAST:event_txtRegionKeyReleased

    private void checkAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAllActionPerformed
        checkAll.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        loadRegionAndCountryTables();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadRegionAndCountryTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadRegionAndCountryTables();
    }//GEN-LAST:event_checkInactiveActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a region or country to delete!");
            return;
        }

        try {
            RegionFunctions regionF = new RegionFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (lastSelectedTable == tableCountry) {
                int selectedRow = tableCountry.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a country to delete!");
                    return;
                }

                int countryId = Integer.parseInt(tableCountry.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this country?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                List<classes.Port> ports = new functions.PortFunctions().getAllPort();
                for (classes.Port p : ports) {
                    if (p.getCountryId() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This country has ports.");
                        return;
                    }
                }

                List<classes.Person> persons = new functions.PersonFunctions().getAllPerson();
                for (classes.Person p : persons) {
                    if (p.getNationalityId() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This country is used as a nationality.");
                        return;
                    }
                }

                List<classes.PersonAddress> addresses = new functions.PersonAddressFunctions().getAllPersonAddress();
                for (classes.PersonAddress a : addresses) {
                    if (a.getCountryId() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This country is used in person addresses.");
                        return;
                    }
                }

                for (City ct : new CityFunctions().getAllCity()) {
                    if (ct.getCountryId() != null && ct.getCountryId() != null && ct.getCountryId().intValue() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This country has cities.");
                        return;
                    }
                }

                countryF.deleteCountry(countryId);
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                txtCountry.setText("");
                txtRegion.setText("");
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Country deleted successfully!");

            } else if (lastSelectedTable == tableRegion) {
                int selectedRow = tableRegion.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a region to delete!");
                    return;
                }

                int regionId = Integer.parseInt(tableRegion.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this region?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                countries = countryF.getAllCountry();
                for (Country c : countries) {
                    if (c.getRegionId() == regionId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This region has countries.");
                        return;
                    }
                }

                regionF.deleteRegion(regionId);
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                txtRegion.setText("");
                txtCountry.setText("");
                txtCity.setText("");
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Region deleted successfully!");
            } else if (lastSelectedTable == tableCity) {
                int selectedRow = tableCity.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a city to delete!");
                    return;
                }

                int cityId = Integer.parseInt(tableCity.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this city?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                List<classes.Port> ports = new functions.PortFunctions().getAllPort();
                for (classes.Port p : ports) {
                    if (p.getCityId() != null && p.getCityId() != null && p.getCityId().intValue() == cityId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                            "Cannot delete! This city has ports.");
                        return;
                    }
                }

                new CityFunctions().deleteCity(cityId);
                loadRegionAndCountryTables();
                txtCity.setText("");
                lastSelectedTable = null;
                tableCity.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "City deleted successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed

        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a region or country to update!");
            return;
        }

        try {
            RegionFunctions regionF = new RegionFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (lastSelectedTable == tableCountry) {
                int selectedRow = tableCountry.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a country to update!");
                    return;
                }

                String newCountryName = txtCountry.getText().trim();
                String regionNameText = txtRegion.getText().trim();

                if (newCountryName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Country name cannot be empty!");
                    return;
                }

                int countryId = Integer.parseInt(tableCountry.getValueAt(selectedRow, 0).toString());

                regions = regionF.getAllRegion();
                Region targetRegion = null;
                for (Region r : regions) {
                    if (r.getRegionName().equalsIgnoreCase(regionNameText)) {
                        targetRegion = r;
                        break;
                    }
                }

                if (targetRegion == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select or enter a valid region!");
                    return;
                }

                Country updatedCountry = new Country();
                updatedCountry.setCountryId(countryId);
                updatedCountry.setCountryName(newCountryName);
                updatedCountry.setRegionId(targetRegion.getRegionId());

                countryF.updateCountry(updatedCountry);
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                txtCountry.setText("");
                txtRegion.setText("");
                lastSelectedTable = null;
                tableRegion.clearSelection();
                tableCountry.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Country updated successfully!");

            } else if (lastSelectedTable == tableRegion) {
                int selectedRow = tableRegion.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a region to update!");
                    return;
                }

                String newRegionName = txtRegion.getText().trim();
                if (newRegionName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Region name cannot be empty!");
                    return;
                }

                int regionId = Integer.parseInt(tableRegion.getValueAt(selectedRow, 0).toString());

                Region updatedRegion = new Region();
                updatedRegion.setRegionId(regionId);
                updatedRegion.setRegionName(newRegionName);

                regionF.updateRegion(updatedRegion);
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                txtRegion.setText("");
                txtCountry.setText("");
                lastSelectedTable = null;
                tableRegion.clearSelection();
                tableCountry.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Region updated successfully!");
            } else if (lastSelectedTable == tableCity) {
                int selectedRow = tableCity.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a city to update!");
                    return;
                }

                String newCityName = txtCity.getText().trim();
                if (newCityName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "City name cannot be empty!");
                    return;
                }

                int cityId = Integer.parseInt(tableCity.getValueAt(selectedRow, 0).toString());
                CityFunctions cityF = new CityFunctions();

                for (City c : cityF.getAllCity()) {
                    if (c.getCityId() != cityId && c.getCountryId() != null
                        && selectedCityCountryId != null && c.getCountryId() != null && c.getCountryId().intValue() == selectedCityCountryId.intValue()
                        && c.getCityName() != null && c.getCityName().equalsIgnoreCase(newCityName)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "City already exists in this country!");
                        return;
                    }
                }

                City updatedCity = cityF.getCityById(cityId);
                if (updatedCity == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "City not found!");
                    return;
                }
                updatedCity.setCityName(newCityName);
                cityF.updateCity(updatedCity);

                loadRegionAndCountryTables();
                txtCity.setText("");
                lastSelectedTable = null;
                tableCity.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "City updated successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a region or country to deactivate!");
            return;
        }

        try {
            RegionFunctions regionF = new RegionFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (lastSelectedTable == tableCountry) {
                int selectedRow = tableCountry.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a country to deactivate!");
                    return;
                }

                int countryId = Integer.parseInt(tableCountry.getValueAt(selectedRow, 0).toString());
                Country selectedCountry = countryF.getCountryById(countryId);
                if (selectedCountry != null) {
                    CityFunctions cityF = new CityFunctions();
                    if (selectedCountry.isActive()) {
                        countryF.unactivateCountry(countryId);
                        for (City ct : cityF.getAllCity()) {
                            if (ct.getCountryId() != null && ct.getCountryId().intValue() == countryId) {
                                cityF.unactivateCity(ct.getCityId());
                            }
                        }
                    } else {
                        Region parentRegion = selectedCountry.getRegionId() != null
                                ? regionF.getRegionById(selectedCountry.getRegionId()) : null;
                        if (parentRegion != null && !parentRegion.isActive()) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent region is inactive.");
                            return;
                        }
                        countryF.activateCountry(countryId);
                        for (City ct : cityF.getAllCity()) {
                            if (ct.getCountryId() != null && ct.getCountryId().intValue() == countryId) {
                                cityF.activateCity(ct.getCityId());
                            }
                        }
                    }
                }
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                javax.swing.JOptionPane.showMessageDialog(this, "Country status updated!");

            } else if (lastSelectedTable == tableRegion) {
                int selectedRow = tableRegion.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a region to deactivate!");
                    return;
                }

                int regionId = Integer.parseInt(tableRegion.getValueAt(selectedRow, 0).toString());
                Region selectedRegion = regionF.getRegionById(regionId);
                boolean activating = selectedRegion != null && !selectedRegion.isActive();

                countries = countryF.getAllCountry();
                for (Country c : countries) {
                    if (c.getRegionId() != null && c.getRegionId().intValue() == regionId) {
                        if (activating) countryF.activateCountry(c.getCountryId());
                        else countryF.unactivateCountry(c.getCountryId());
                    }
                }

                if (activating) regionF.activateRegion(regionId);
                else regionF.unactivateRegion(regionId);

                CityFunctions cityF = new CityFunctions();
                for (Country c : countries) {
                    if (c.getRegionId() != null && c.getRegionId().intValue() == regionId) {
                        for (City ct : cityF.getAllCity()) {
                            if (ct.getCountryId() != null && c.getCountryId() != null && ct.getCountryId().intValue() == c.getCountryId().intValue()) {
                                if (activating) cityF.activateCity(ct.getCityId());
                                else cityF.unactivateCity(ct.getCityId());
                            }
                        }
                    }
                }
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                javax.swing.JOptionPane.showMessageDialog(this, activating
                        ? "Region and its countries activated successfully!"
                        : "Region and its countries deactivated successfully!");
            } else if (lastSelectedTable == tableCity) {
                int selectedRow = tableCity.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a city to deactivate!");
                    return;
                }

                int cityId = Integer.parseInt(tableCity.getValueAt(selectedRow, 0).toString());
                City selectedCity = new CityFunctions().getCityById(cityId);
                if (selectedCity != null) {
                    if (selectedCity.isActive()) {
                        new CityFunctions().unactivateCity(cityId);
                    } else {
                        Country parentCountry = selectedCity.getCountryId() != null
                                ? countryF.getCountryById(selectedCity.getCountryId()) : null;
                        if (parentCountry != null && !parentCountry.isActive()) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent country is inactive.");
                            return;
                        }
                        new CityFunctions().activateCity(cityId);
                    }
                }
                loadRegionAndCountryTables();
                txtCity.setText("");
                lastSelectedTable = null;
                tableCity.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "City status updated!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed

        String cityText = txtCity.getText().trim();
        String regionText = txtRegion.getText().trim();
        String countryText = txtCountry.getText().trim();

        if (!cityText.isEmpty()) {
            if (selectedCityCountryId == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Please select a country from the table first!");
                return;
            }
            try {
                CityFunctions cityF = new CityFunctions();
                for (City c : cityF.getAllCity()) {
                    if (c.getCountryId() != null && c.getCountryId().intValue() == selectedCityCountryId.intValue()
                        && c.getCityName() != null && c.getCityName().equalsIgnoreCase(cityText)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "City already exists in this country!");
                        return;
                    }
                }
                City newCity = new City();
                newCity.setCountryId(selectedCityCountryId);
                newCity.setCityName(cityText);
                cityF.addCity(newCity);
                loadRegionAndCountryTables();
                txtCity.setText("");
                tableCity.clearSelection();
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "City added successfully!");
            } catch (Exception e) {
                javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
                logger.log(java.util.logging.Level.SEVERE, null, e);
            }
            return;
        }

        if (regionText.isEmpty() && countryText.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a region or country name!");
            return;
        }

        if (regionText.isEmpty() && !countryText.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Country cannot be added alone! Please select or enter a region.");
            return;
        }

        try {
            RegionFunctions regionF = new RegionFunctions();
            CountryFunctions countryF = new CountryFunctions();

            if (!regionText.isEmpty() && countryText.isEmpty()) {
                regions = regionF.getAllRegion();
                boolean regionExists = false;
                for (Region r : regions) {
                    if (r.getRegionName().equalsIgnoreCase(regionText)) {
                        regionExists = true;
                        break;
                    }
                }

                if (regionExists) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Region already exists!");
                    return;
                }

                Region newRegion = new Region();
                newRegion.setRegionName(regionText);
                regionF.addRegion(newRegion);
                loadRegionAndCountryTables();
                txtRegion.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Region added successfully!");
            } else if (!regionText.isEmpty() && !countryText.isEmpty()) {
                countries = countryF.getAllCountry();
                boolean countryExists = false;
                for (Country c : countries) {
                    if (c.getCountryName().equalsIgnoreCase(countryText)) {
                        countryExists = true;
                        break;
                    }
                }

                if (countryExists) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Country already exists!");
                    return;
                }

                regions = regionF.getAllRegion();
                Region targetRegion = null;
                for (Region r : regions) {
                    if (r.getRegionName().equalsIgnoreCase(regionText)) {
                        targetRegion = r;
                        break;
                    }
                }

                if (targetRegion == null) {
                    targetRegion = new Region();
                    targetRegion.setRegionName(regionText);
                    regionF.addRegion(targetRegion);
                    regions = regionF.getAllRegion();
                    for (Region r : regions) {
                        if (r.getRegionName().equalsIgnoreCase(regionText)) {
                            targetRegion = r;
                            break;
                        }
                    }
                }

                Country newCountry = new Country();
                newCountry.setCountryName(countryText);
                newCountry.setRegionId(targetRegion.getRegionId());
                countryF.addCountry(newCountry);
                loadRegionAndCountryTables();
                txtRegion.setText("");
                txtCountry.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Country added successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }

    }//GEN-LAST:event_btnAddActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        AdminScreen screen = new AdminScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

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

        
        java.awt.EventQueue.invokeLater(() -> new RegionCountryScreen().setVisible(true));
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
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel labelCountry;
    private javax.swing.JLabel labelCountry1;
    private javax.swing.JLabel labelRegion;
    private javax.swing.JTable tableCity;
    private javax.swing.JTable tableCountry;
    private javax.swing.JTable tableRegion;
    private javax.swing.JTextField txtCity;
    private javax.swing.JTextField txtCountry;
    private javax.swing.JTextField txtRegion;
    // End of variables declaration//GEN-END:variables
}
