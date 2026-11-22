/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import functions.CountryFunctions;
import functions.RegionFunctions;
import functions.CityFunctions;
import java.util.List;
import classes.Region;
import classes.Country;
import classes.City;
import database.selectAllMethodsCRUD;

/**
 *
 * @author erens
 */
public class screenRegionCountry extends javax.swing.JFrame {

    private javax.swing.JTable lastSelectedTable = null;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenRegionCountry.class.getName());

    /**
     * Creates new form screenRegionCountry
     */
    List<Region> regions;
    List<Country> countries;
    private String selectedRegionFilter = null;
    private String selectedCountryRegionFilter = null;
    private Integer selectedCityCountryId = null;
    private Integer selectedRegionId = null;

    public screenRegionCountry() {
        initComponents();
        loadRegionAndCountryTables();

        tableCountry.setDefaultEditor(Object.class, null);
        tableRegion.setDefaultEditor(Object.class, null);

        tableRegion.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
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
                } else {
                    txtCity.setText(cityName);
                    lastSelectedTable = tableCity;
                }
            }
        });

    }

    private void loadCityTable() {
        javax.swing.table.DefaultTableModel cityModel = new javax.swing.table.DefaultTableModel();
        cityModel.setColumnIdentifiers(new String[]{"City ID", "City Name", "Country", "System Status"});

        try {
            java.util.Map<Integer, String> countryNames = new java.util.HashMap<>();
            List<Country> allCountries = new CountryFunctions().getAllCountry();
            for (Country c : allCountries) {
                countryNames.put(c.getCountryId(), c.getCountryName());
            }

            // Region seçiliyse o bölgedeki ülkelerin şehirlerini, ülke seçiliyse sadece onun şehirlerini göster
            java.util.Set<Integer> allowedCountryIds = null;
            if (selectedCityCountryId != null) {
                allowedCountryIds = new java.util.HashSet<>();
                allowedCountryIds.add(selectedCityCountryId);
            } else if (selectedRegionFilter != null) {
                allowedCountryIds = new java.util.HashSet<>();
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

            List<Object[]> countryRows = selectAllMethodsCRUD.screenRegionCountry(activeFilter());
            for (Object[] row : countryRows) {
                if (selectedRegionFilter != null
                        && (row[3] == null || !row[3].toString().equalsIgnoreCase(selectedRegionFilter))) {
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
            e.printStackTrace();
        }
    }

    private void resetSelectionAndFilters() {
        selectedRegionFilter = null;
        selectedCountryRegionFilter = null;
        selectedCityCountryId = null;
        selectedRegionId = null;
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

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableRegion = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableCountry = new javax.swing.JTable();
        labelRegion = new javax.swing.JLabel();
        labelCountry = new javax.swing.JLabel();
        txtRegion = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        txtCountry = new javax.swing.JTextField();
        btnDelete = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
        labelCountry1 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tableCity = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        txtCity = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, -1, -1));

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

        jPanel1.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 50, -1, 200));

        labelRegion.setText("Region");
        jPanel1.add(labelRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 320, 30));

        labelCountry.setText("Country");
        jPanel1.add(labelCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 20, 350, 20));

        txtRegion.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRegionKeyReleased(evt);
            }
        });
        jPanel1.add(txtRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 520, 260, 40));

        jLabel1.setText("Region Name:");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 520, 140, 50));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        jPanel1.add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 610, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        jPanel1.add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 610, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        jPanel1.add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 610, -1, -1));

        jLabel2.setText("Country Name:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 530, 100, -1));

        txtCountry.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCountryKeyReleased(evt);
            }
        });
        jPanel1.add(txtCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 523, 260, 30));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        jPanel1.add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 660, -1, -1));

        jLabel7.setText("FILTER");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        jPanel1.add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        jPanel1.add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 250, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        jPanel1.add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 290, -1, -1));

        labelCountry1.setText("City");
        jPanel1.add(labelCountry1, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 270, 350, 20));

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

        jPanel1.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 300, -1, 200));

        jLabel3.setText("City Name:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(740, 570, 100, -1));

        txtCity.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCityKeyReleased(evt);
            }
        });
        jPanel1.add(txtCity, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 560, 260, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, 700));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
                e.printStackTrace();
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
            e.printStackTrace();
        }


    }//GEN-LAST:event_btnAddActionPerformed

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
                countryF.unactivateCountry(countryId);
                CityFunctions cityF = new CityFunctions();
                for (City ct : cityF.getAllCity()) {
                    if (ct.getCountryId() != null && ct.getCountryId() != null && ct.getCountryId().intValue() == countryId) {
                        cityF.unactivateCity(ct.getCityId());
                    }
                }
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                javax.swing.JOptionPane.showMessageDialog(this, "Country deactivated successfully!");

            } else if (lastSelectedTable == tableRegion) {
                int selectedRow = tableRegion.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a region to deactivate!");
                    return;
                }

                int regionId = Integer.parseInt(tableRegion.getValueAt(selectedRow, 0).toString());

                countries = countryF.getAllCountry();
                for (Country c : countries) {
                    if (c.getRegionId() == regionId) {
                        countryF.unactivateCountry(c.getCountryId());
                    }
                }

                regionF.unactivateRegion(regionId);
                CityFunctions cityF = new CityFunctions();
                for (Country c : countries) {
                    if (c.getRegionId() == regionId) {
                        for (City ct : cityF.getAllCity()) {
                            if (ct.getCountryId() != null && ct.getCountryId() != null && c.getCountryId() != null && ct.getCountryId().intValue() == c.getCountryId().intValue()) {
                                cityF.unactivateCity(ct.getCityId());
                            }
                        }
                    }
                }
                resetSelectionAndFilters();
                loadRegionAndCountryTables();
                javax.swing.JOptionPane.showMessageDialog(this, "Region and its countries deactivated successfully!");
            } else if (lastSelectedTable == tableCity) {
                int selectedRow = tableCity.getSelectedRow();
                if (selectedRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a city to deactivate!");
                    return;
                }

                int cityId = Integer.parseInt(tableCity.getValueAt(selectedRow, 0).toString());
                new CityFunctions().unactivateCity(cityId);
                loadRegionAndCountryTables();
                txtCity.setText("");
                lastSelectedTable = null;
                tableCity.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "City deactivated successfully!");
            }

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }

    }//GEN-LAST:event_btnSoftDeleteActionPerformed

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

    private boolean matchesStatusFilter(boolean active) {
        Boolean filter = activeFilter();
        return filter == null || filter == active;
    }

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

                java.util.List<classes.Port> ports = new functions.PortFunctions().getAllPort();
                for (classes.Port p : ports) {
                    if (p.getCountryId() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This country has ports.");
                        return;
                    }
                }

                java.util.List<classes.Person> persons = new functions.PersonFunctions().getAllPerson();
                for (classes.Person p : persons) {
                    if (p.getNationalityId() == countryId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This country is used as a nationality.");
                        return;
                    }
                }

                java.util.List<classes.PersonAddress> addresses = new functions.PersonAddressFunctions().getAllPersonAddress();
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

                java.util.List<classes.Port> ports = new functions.PortFunctions().getAllPort();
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
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new screenRegionCountry().setVisible(true));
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
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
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
