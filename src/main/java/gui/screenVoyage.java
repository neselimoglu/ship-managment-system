/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Voyage;
import classes.VoyageStop;
import classes.VoyageType;
import classes.Route;
import classes.Ship;
import functions.VoyageFunctions;
import functions.VoyageStopFunctions;
import functions.VoyageTypeFunctions;
import functions.TicketFunctions;
import classes.Ticket;
import functions.RouteFunctions;
import functions.ShipFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenVoyage extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenVoyage.class.getName());
    private List<Voyage> voyages;
    private List<VoyageStop> voyageStops;
    private List<VoyageType> voyageTypes;
    private List<Route> routes;
    private List<Ship> ships;
    private java.util.Map<Integer, Integer> routeStopIdByOrder = new java.util.HashMap<>();
    private int selectedVoyageFilterId = -1;
    private int currentSelectedRouteId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenVoyage
     */
    public screenVoyage() {
        initComponents();
        loadStaticComboBoxes();
        loadDynamicComboBoxes();
        loadTables();
        setupListeners();
        tableVoyage.setDefaultEditor(Object.class, null);
        tableVoyageStop.setDefaultEditor(Object.class, null);

    }

    private void loadStaticComboBoxes() {
        comboStatus.removeAllItems();
        comboStatus.addItem("Scheduled");
        comboStatus.addItem("Boarding");
        comboStatus.addItem("In Transit");
        comboStatus.addItem("Completed");
        comboStatus.addItem("Cancelled");
        comboStatus.setSelectedIndex(-1);
    }

    private void loadDynamicComboBoxes() {
        try {
            VoyageTypeFunctions vtf = new VoyageTypeFunctions();
            RouteFunctions rf = new RouteFunctions();
            ShipFunctions sf = new ShipFunctions();

            voyageTypes = vtf.getAllVoyageType();
            routes = rf.getAllRoute();
            ships = sf.getAllShip();

            comboVoyageType.removeAllItems();
            comboRoute.removeAllItems();
            comboShip.removeAllItems();

            if (voyageTypes != null) {
                for (VoyageType vt : voyageTypes) {
                    if (vt.isActive()) {
                        comboVoyageType.addItem(vt.getTypeName());
                    }
                }
            }
            if (routes != null) {
                for (Route r : routes) {
                    if (r.isActive()) {
                        comboRoute.addItem(r.getRouteName());
                    }
                }
            }
            if (ships != null) {
                for (Ship s : ships) {
                    if (s.isActive()) {
                        comboShip.addItem(s.getShipName());
                    }
                }
            }

            comboVoyageType.setSelectedIndex(-1);
            comboRoute.setSelectedIndex(-1);
            comboShip.setSelectedIndex(-1);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading combo boxes: " + e.getMessage());
        }
    }

    private void loadRouteStopComboBox(int routeId) {
        try {
            comboRouteStop.removeAllItems();
            routeStopIdByOrder.clear();

            List<Object[]> stops = database.selectAllMethodsCRUD.screenVoyageRouteStops(null, routeId);
            if (stops != null) {
                for (Object[] row : stops) {
                    int routeStopId = ((Number) row[0]).intValue();
                    int stopOrder = ((Number) row[1]).intValue();
                    String portName = row[2] != null ? row[2].toString() : "Unknown Port";
                    routeStopIdByOrder.put(stopOrder, routeStopId);
                    comboRouteStop.addItem(stopOrder + " - " + portName);
                }
            }
            comboRouteStop.setSelectedIndex(-1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadTables() {
        loadVoyageTable();
        loadVoyageStopTable(-1);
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
            model.setColumnIdentifiers(new String[]{"ID", "Type", "Route", "Ship", "Departure", "Arrival", "State", "System Status"});

            List<Object[]> voyageRows = database.selectAllMethodsCRUD.screenVoyageList(activeFilter());
            for (Object[] row : voyageRows) {
                model.addRow(new Object[]{
                    row[0], row[7], row[5], row[6],
                    fmtTs(row[1]), fmtTs(row[2]),
                    row[3], Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            tableVoyage.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading voyages: " + e.getMessage());
        }
    }

    private void loadVoyageStopTable(int filterVoyageId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Stop ID", "Voyage ID", "Stop Target", "Arrival", "Departure", "System Status", "City"});

            java.util.List<Integer> voyageIds = new java.util.ArrayList<>();
            if (filterVoyageId != -1) {
                voyageIds.add(filterVoyageId);
            } else if (tableVoyage.getModel() instanceof javax.swing.table.DefaultTableModel m) {
                for (int i = 0; i < m.getRowCount(); i++) {
                    try {
                        voyageIds.add(Integer.parseInt(String.valueOf(m.getValueAt(i, 0))));
                    } catch (NumberFormatException ignored) {}
                }
            }

            for (int vid : voyageIds) {
                List<Object[]> stopRows = database.selectAllMethodsCRUD.screenVoyageStops(activeFilter(), vid);
                for (Object[] rs : stopRows) {
                    model.addRow(new Object[]{
                        rs[0], vid,
                        rs[4] + " - " + rs[5],
                        fmtTs(rs[1]), fmtTs(rs[2]),
                        Boolean.TRUE.equals(rs[3]) ? "Active" : "Inactive",
                        rs[6]
                    });
                }
            }
            tableVoyageStop.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading voyage stops: " + e.getMessage());
        }
    }

    private void setupListeners() {
        tableVoyage.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableVoyage.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedVoyageId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());

                    if (selectedVoyageFilterId == clickedVoyageId) {
                        selectedVoyageFilterId = -1;
                        currentSelectedRouteId = -1;
                        tableVoyage.clearSelection();
                        comboVoyageType.setSelectedIndex(-1);
                        comboRoute.setSelectedIndex(-1);
                        comboShip.setSelectedIndex(-1);
                        comboStatus.setSelectedIndex(-1);
                        txtDepartureTime.setText("");
                        txtEstimatedArrival.setText("");
                        loadVoyageStopTable(-1);
                        comboRouteStop.removeAllItems();
                    } else {
                        selectedVoyageFilterId = clickedVoyageId;
                        comboVoyageType.setSelectedItem(tableVoyage.getValueAt(selectedRow, 1).toString());
                        String routeName = tableVoyage.getValueAt(selectedRow, 2).toString();
                        comboRoute.setSelectedItem(routeName);
                        comboShip.setSelectedItem(tableVoyage.getValueAt(selectedRow, 3).toString());
                        txtDepartureTime.setText(tableVoyage.getValueAt(selectedRow, 4).toString());
                        txtEstimatedArrival.setText(tableVoyage.getValueAt(selectedRow, 5).toString());
                        comboStatus.setSelectedItem(tableVoyage.getValueAt(selectedRow, 6).toString());

                        if (routes != null) {
                            for (Route r : routes) {
                                if (r.getRouteName().equals(routeName)) {
                                    currentSelectedRouteId = r.getRouteId();
                                    loadRouteStopComboBox(currentSelectedRouteId);
                                    break;
                                }
                            }
                        }
                        loadVoyageStopTable(selectedVoyageFilterId);
                    }
                    tableVoyageStop.clearSelection();
                    txtStopArrival.setText("");
                    txtStopDeparture.setText("");
                    comboRouteStop.setSelectedIndex(-1);
                    lastSelectedTable = tableVoyage;
                }
            }
        });

        tableVoyageStop.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableVoyageStop.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    String arrival = tableVoyageStop.getValueAt(selectedRow, 3).toString();

                    if (tableVoyageStop.isRowSelected(selectedRow) && arrival.equals(txtStopArrival.getText())) {
                        tableVoyageStop.clearSelection();
                        txtStopArrival.setText("");
                        txtStopDeparture.setText("");
                        comboRouteStop.setSelectedIndex(-1);
                        lastSelectedTable = null;
                    } else {
                        comboRouteStop.setSelectedItem(tableVoyageStop.getValueAt(selectedRow, 2).toString());
                        txtStopArrival.setText(tableVoyageStop.getValueAt(selectedRow, 3).toString());
                        txtStopDeparture.setText(tableVoyageStop.getValueAt(selectedRow, 4).toString());

                        int targetVoyageId = Integer.parseInt(tableVoyageStop.getValueAt(selectedRow, 1).toString());
                        for (int i = 0; i < tableVoyage.getRowCount(); i++) {
                            if (Integer.parseInt(tableVoyage.getValueAt(i, 0).toString()) == targetVoyageId) {
                                tableVoyage.setRowSelectionInterval(i, i);
                                tableVoyage.scrollRectToVisible(tableVoyage.getCellRect(i, 0, true));
                                selectedVoyageFilterId = targetVoyageId;
                                break;
                            }
                        }
                        lastSelectedTable = tableVoyageStop;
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
        tableVoyage = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableVoyageStop = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtEstimatedArrival = new javax.swing.JFormattedTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtDepartureTime = new javax.swing.JFormattedTextField();
        jLabel8 = new javax.swing.JLabel();
        comboRouteStop = new javax.swing.JComboBox<>();
        comboVoyageType = new javax.swing.JComboBox<>();
        comboRoute = new javax.swing.JComboBox<>();
        comboShip = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtStopArrival = new javax.swing.JFormattedTextField();
        jLabel11 = new javax.swing.JLabel();
        txtStopDeparture = new javax.swing.JFormattedTextField();
        comboStatus = new javax.swing.JComboBox<>();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Voyage");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 20, -1, -1));

        jLabel2.setText("Voyage Stop");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 20, -1, -1));

        tableVoyage.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableVoyage);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, -1, -1));

        tableVoyageStop.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableVoyageStop);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 80, -1, -1));

        jLabel3.setText("Voyage Type");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 540, -1, -1));

        jLabel4.setText("Route");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 580, -1, -1));

        jLabel5.setText("Ship");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 620, -1, -1));
        getContentPane().add(txtEstimatedArrival, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 580, 140, -1));

        jLabel6.setText("Departure Time");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 540, -1, -1));

        jLabel7.setText("Estimated Arrival");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 590, -1, -1));
        getContentPane().add(txtDepartureTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 530, 140, -1));

        jLabel8.setText("Status");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 630, -1, -1));

        getContentPane().add(comboRouteStop, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 540, 210, -1));

        getContentPane().add(comboVoyageType, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 540, 140, 20));

        getContentPane().add(comboRoute, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 580, 140, -1));

        getContentPane().add(comboShip, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 630, 140, -1));

        jLabel9.setText("Route Stop");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 550, -1, -1));

        jLabel10.setText("Stop Arrival");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 580, -1, -1));
        getContentPane().add(txtStopArrival, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 580, 200, -1));

        jLabel11.setText("Stop Departure");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 620, -1, -1));
        getContentPane().add(txtStopDeparture, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 620, 200, -1));

        getContentPane().add(comboStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 620, 140, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 480, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 550, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 610, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 650, -1, -1));

        jLabel12.setText("FILTER");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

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

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String typeSel = comboVoyageType.getSelectedItem() != null ? comboVoyageType.getSelectedItem().toString() : "";
        String routeSel = comboRoute.getSelectedItem() != null ? comboRoute.getSelectedItem().toString() : "";
        String stopSel = comboRouteStop.getSelectedItem() != null ? comboRouteStop.getSelectedItem().toString() : "";

        try {
            VoyageFunctions vf = new VoyageFunctions();
            VoyageStopFunctions vsf = new VoyageStopFunctions();
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            if (!typeSel.isEmpty() && !routeSel.isEmpty() && stopSel.isEmpty()) {
                String shipSel = comboShip.getSelectedItem() != null ? comboShip.getSelectedItem().toString() : "";
                String statusSel = comboStatus.getSelectedItem() != null ? comboStatus.getSelectedItem().toString() : "";
                String depStr = txtDepartureTime.getText().trim();
                String arrStr = txtEstimatedArrival.getText().trim();

                if (shipSel.isEmpty() || statusSel.isEmpty() || depStr.isEmpty() || arrStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Voyage fields!");
                    return;
                }

                int tId = -1, rId = -1, sId = -1;
                for (VoyageType vt : voyageTypes) {
                    if (vt.getTypeName().equals(typeSel)) {
                        tId = vt.getVoyageTypeId();
                    }
                }
                for (Route r : routes) {
                    if (r.getRouteName().equals(routeSel)) {
                        rId = r.getRouteId();
                    }
                }
                for (Ship s : ships) {
                    if (s.getShipName().equals(shipSel)) {
                        sId = s.getShipId();
                    }
                }
                if (tId <= 0 || rId <= 0 || sId <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select valid voyage type, route and ship!");
                    return;
                }

                java.time.LocalDateTime depDateTime = java.time.LocalDateTime.parse(depStr, formatter);
                java.time.LocalDateTime arrDateTime = java.time.LocalDateTime.parse(arrStr, formatter);
                if (!arrDateTime.isAfter(depDateTime)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Estimated arrival time must be after departure time!");
                    return;
                }
                if (!new ShipFunctions().isShipAvailableForVoyage(sId, depDateTime, arrDateTime, 0)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Selected ship is not available for this voyage schedule!");
                    return;
                }

                Voyage newV = new Voyage();
                newV.setVoyageTypeId(tId);
                newV.setRouteId(rId);
                newV.setShipId(sId);
                newV.setDepartureTime(depDateTime);
                newV.setEstimatedArrival(arrDateTime);
                newV.setStatus(statusSel);
                newV.setIsActive(true);

                vf.addVoyage(newV);
                loadVoyageTable();
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage added successfully!");

            } else if (!stopSel.isEmpty()) {
                int selectedVoyageRow = tableVoyage.getSelectedRow();
                if (selectedVoyageRow == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Voyage from the table!");
                    return;
                }

                int vId = Integer.parseInt(tableVoyage.getValueAt(selectedVoyageRow, 0).toString());
                String arrStr = txtStopArrival.getText().trim();
                String depStr = txtStopDeparture.getText().trim();

                if (arrStr.isEmpty() || depStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Arrival and Departure times!");
                    return;
                }

                int orderFilter = Integer.parseInt(stopSel.split("-")[0].trim());
                Integer resolvedId = routeStopIdByOrder.get(orderFilter);
                int targetRouteStopId = resolvedId != null ? resolvedId : -1;

                voyageStops = vsf.getAllVoyageStop();
                if (voyageStops == null) {
                    voyageStops = new java.util.ArrayList<>();
                }
                for (VoyageStop vs : voyageStops) {
                    if (vs.getVoyageId() == vId && vs.getRouteStopId() == targetRouteStopId) {
                        javax.swing.JOptionPane.showMessageDialog(this, "This stop already exists for this voyage!");
                        return;
                    }
                }

                VoyageStop newVs = new VoyageStop();
                newVs.setVoyageId(vId);
                newVs.setRouteStopId(targetRouteStopId);
                newVs.setArrivalTime(java.time.LocalDateTime.parse(arrStr, formatter));
                newVs.setDepartureTime(java.time.LocalDateTime.parse(depStr, formatter));
                newVs.setIsActive(false);

                vsf.addVoyageStop(newVs);
                loadVoyageStopTable(selectedVoyageFilterId);
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage stop added successfully as Inactive!");
            }
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD HH:mm:ss");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();

        }    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to update!");
            return;
        }

        try {
            VoyageFunctions vf = new VoyageFunctions();
            VoyageStopFunctions vsf = new VoyageStopFunctions();
            java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());

                Object typeObj = comboVoyageType.getSelectedItem();
                Object routeObj = comboRoute.getSelectedItem();
                Object shipObj = comboShip.getSelectedItem();
                Object statusObj = comboStatus.getSelectedItem();
                String typeSel = typeObj != null ? typeObj.toString() : "";
                String routeSel = routeObj != null ? routeObj.toString() : "";
                String shipSel = shipObj != null ? shipObj.toString() : "";
                String statusSel = statusObj != null ? statusObj.toString() : "";
                String depStr = txtDepartureTime.getText().trim();
                String arrStr = txtEstimatedArrival.getText().trim();

                if (typeSel.isEmpty() || routeSel.isEmpty() || shipSel.isEmpty()
                        || statusSel.isEmpty() || depStr.isEmpty() || arrStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Voyage fields!");
                    return;
                }

                int tId = -1, rId = -1, sId = -1;
                for (VoyageType vt : voyageTypes) {
                    if (vt.getTypeName().equals(typeSel)) {
                        tId = vt.getVoyageTypeId();
                    }
                }
                for (Route r : routes) {
                    if (r.getRouteName().equals(routeSel)) {
                        rId = r.getRouteId();
                    }
                }
                for (Ship s : ships) {
                    if (s.getShipName().equals(shipSel)) {
                        sId = s.getShipId();
                    }
                }
                if (tId <= 0 || rId <= 0 || sId <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select valid voyage type, route and ship!");
                    return;
                }

                java.time.LocalDateTime depDateTime = java.time.LocalDateTime.parse(depStr, formatter);
                java.time.LocalDateTime arrDateTime = java.time.LocalDateTime.parse(arrStr, formatter);
                if (!arrDateTime.isAfter(depDateTime)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Estimated arrival time must be after departure time!");
                    return;
                }

                Voyage updatedV = vf.getVoyageById(vId);
                if (updatedV == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Voyage not found!");
                    return;
                }
                if (updatedV.getShipId() != null && updatedV.getShipId().intValue() != sId) {
                    for (Ticket t : new TicketFunctions().getAllTicket()) {
                        if (t.isActive() && t.getVoyageId() != null && t.getVoyageId() == vId
                                && !"Cancelled".equalsIgnoreCase(t.getStatus())) {
                            javax.swing.JOptionPane.showMessageDialog(this,
                                    "Cannot change ship! This voyage already has active tickets.");
                            return;
                        }
                    }
                }
                if (!new ShipFunctions().isShipAvailableForVoyage(sId, depDateTime, arrDateTime, vId)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Selected ship is not available for this voyage schedule!");
                    return;
                }
                updatedV.setVoyageTypeId(tId);
                updatedV.setRouteId(rId);
                updatedV.setShipId(sId);
                updatedV.setDepartureTime(depDateTime);
                updatedV.setEstimatedArrival(arrDateTime);
                updatedV.setStatus(statusSel);

                vf.updateVoyage(updatedV);
                loadVoyageTable();
                lastSelectedTable = null;
                tableVoyage.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage updated successfully!");

            } else if (lastSelectedTable == tableVoyageStop) {
                int selectedRow = tableVoyageStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vsId = Integer.parseInt(tableVoyageStop.getValueAt(selectedRow, 0).toString());
                Object stopObj = comboRouteStop.getSelectedItem();
                String stopSel = stopObj != null ? stopObj.toString() : "";
                String arrStr = txtStopArrival.getText().trim();
                String depStr = txtStopDeparture.getText().trim();

                if (stopSel.isEmpty() || arrStr.isEmpty() || depStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a stop and fill Arrival and Departure times!");
                    return;
                }
                java.time.LocalDateTime stopArr = java.time.LocalDateTime.parse(arrStr, formatter);
                java.time.LocalDateTime stopDep = java.time.LocalDateTime.parse(depStr, formatter);
                if (stopDep.isBefore(stopArr)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Stop departure time must be after arrival time!");
                    return;
                }

                int orderFilter = Integer.parseInt(stopSel.split("-")[0].trim());
                Integer resolvedId = routeStopIdByOrder.get(orderFilter);
                int targetRouteStopId = resolvedId != null ? resolvedId : -1;

                voyageStops = vsf.getAllVoyageStop();
                for (VoyageStop vs : voyageStops) {
                    if (vs.getVoyageId() == selectedVoyageFilterId && vs.getRouteStopId() == targetRouteStopId && vs.getVoyageStopId() != vsId) {
                        javax.swing.JOptionPane.showMessageDialog(this, "This stop already exists for this voyage!");
                        return;
                    }
                }

                VoyageStop updatedVs = vsf.getVoyageStopById(vsId);
                updatedVs.setRouteStopId(targetRouteStopId);
                updatedVs.setArrivalTime(java.time.LocalDateTime.parse(arrStr, formatter));
                updatedVs.setDepartureTime(java.time.LocalDateTime.parse(depStr, formatter));

                vsf.updateVoyageStop(updatedVs);
                loadVoyageStopTable(selectedVoyageFilterId);
                lastSelectedTable = null;
                tableVoyageStop.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage stop updated successfully!");
            }
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD HH:mm:ss");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
        }    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to toggle status!");
            return;
        }

        try {
            VoyageFunctions vf = new VoyageFunctions();
            VoyageStopFunctions vsf = new VoyageStopFunctions();

            if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());
                Voyage selectedV = vf.getVoyageById(vId);

                if (selectedV != null) {
                    if (selectedV.isActive()) {
                        vf.unactivateVoyage(vId);
                        voyageStops = vsf.getAllVoyageStop();
                        if (voyageStops != null) {
                            for (VoyageStop vs : voyageStops) {
                                if (vs.getVoyageId() == vId) {
                                    vsf.unactivateVoyageStop(vs.getVoyageStopId());
                                }
                            }
                        }
                    } else {
                        vf.activateVoyage(vId);
                        voyageStops = vsf.getAllVoyageStop();
                        if (voyageStops != null) {
                            for (VoyageStop vs : voyageStops) {
                                if (vs.getVoyageId() == vId) {
                                    vsf.activateVoyageStop(vs.getVoyageStopId());
                                }
                            }
                        }
                    }
                }
                selectedVoyageFilterId = -1;
                loadTables();
                lastSelectedTable = null;

            } else if (lastSelectedTable == tableVoyageStop) {
                int selectedRow = tableVoyageStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vsId = Integer.parseInt(tableVoyageStop.getValueAt(selectedRow, 0).toString());
                VoyageStop selectedVs = vsf.getVoyageStopById(vsId);

                if (selectedVs != null) {
                    Voyage parentV = vf.getVoyageById(selectedVs.getVoyageId());
                    if (parentV != null && !parentV.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent voyage is inactive.");
                        return;
                    }

                    if (selectedVs.isActive()) {
                        vsf.unactivateVoyageStop(vsId);
                    } else {
                        vsf.activateVoyageStop(vsId);
                    }
                }
                loadVoyageStopTable(selectedVoyageFilterId);
                lastSelectedTable = null;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();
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

    private void reloadFilteredTables() {
        loadVoyageTable();
        loadVoyageStopTable(selectedVoyageFilterId);
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to delete!");
            return;
        }

        try {
            VoyageFunctions vf = new VoyageFunctions();
            VoyageStopFunctions vsf = new VoyageStopFunctions();

            if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this voyage?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                voyageStops = vsf.getAllVoyageStop();
                for (VoyageStop vs : voyageStops) {
                    if (vs.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has stops.");
                        return;
                    }
                }

                java.util.List<classes.Ticket> tickets = new functions.TicketFunctions().getAllTicket();
                for (classes.Ticket t : tickets) {
                    if (t.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has tickets.");
                        return;
                    }
                }

                java.util.List<classes.VoyageCrew> crews = new functions.VoyageCrewFunctions().getAllVoyageCrew();
                for (classes.VoyageCrew vc : crews) {
                    if (vc.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has crew assignments.");
                        return;
                    }
                }

                java.util.List<classes.VoyageTicketQuota> quotas = new functions.VoyageTicketQuotaFunctions().getAllVoyageTicketQuota();
                for (classes.VoyageTicketQuota q : quotas) {
                    if (q.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has ticket quotas.");
                        return;
                    }
                }

                java.util.List<classes.CartItem> cartItems = new functions.CartItemFunctions().getAllCartItem();
                for (classes.CartItem ci : cartItems) {
                    if (ci.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage is in one or more carts.");
                        return;
                    }
                }

                vf.deleteVoyage(vId);
                selectedVoyageFilterId = -1;
                loadTables();
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage deleted successfully!");

            } else if (lastSelectedTable == tableVoyageStop) {
                int selectedRow = tableVoyageStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int vsId = Integer.parseInt(tableVoyageStop.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this voyage stop?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_NO_OPTION) {
                    return;
                }

                vsf.deleteVoyageStop(vsId);
                loadVoyageStopTable(selectedVoyageFilterId);
                lastSelectedTable = null;
                tableVoyageStop.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage stop deleted successfully!");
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
        java.awt.EventQueue.invokeLater(() -> new screenVoyage().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JComboBox<String> comboRoute;
    private javax.swing.JComboBox<String> comboRouteStop;
    private javax.swing.JComboBox<String> comboShip;
    private javax.swing.JComboBox<String> comboStatus;
    private javax.swing.JComboBox<String> comboVoyageType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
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
    private javax.swing.JTable tableVoyage;
    private javax.swing.JTable tableVoyageStop;
    private javax.swing.JFormattedTextField txtDepartureTime;
    private javax.swing.JFormattedTextField txtEstimatedArrival;
    private javax.swing.JFormattedTextField txtStopArrival;
    private javax.swing.JFormattedTextField txtStopDeparture;
    // End of variables declaration//GEN-END:variables
}
