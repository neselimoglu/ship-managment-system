/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Port;
import classes.Route;
import classes.RouteStop;
import functions.RouteFunctions;
import functions.RouteStopFunctions;
import functions.PortFunctions;
import java.util.List;

/**
 *
 * @author erens
 */
public class screenRoute extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenRoute.class.getName());
    private List<Route> routes;
    private List<RouteStop> routeStops;
    private List<Port> ports;
    private int selectedRouteFilterId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    /**
     * Creates new form screenRoute
     */
    public screenRoute() {
        initComponents();
        loadComboBoxes();
        loadTables();
        setupListeners();

        tableRouteStop.setDefaultEditor(Object.class, null);
        tableRoute.setDefaultEditor(Object.class, null);

    }

    private void loadComboBoxes() {
        try {
            PortFunctions portF = new PortFunctions();
            ports = portF.getAllPort();
            comboPort.removeAllItems();
            for (Port p : ports) {
                if (p.isActive()) {
                    comboPort.addItem(p.getPortName());
                }
            }
            comboPort.setSelectedIndex(-1);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading ports: " + e.getMessage());
        }
    }

    private void loadTables() {
        loadRouteTable();
        loadRouteStopTable(-1);
    }

    private void loadRouteTable() {
        try {
            javax.swing.table.DefaultTableModel routeModel = new javax.swing.table.DefaultTableModel();
            routeModel.setColumnIdentifiers(new String[]{"Route ID", "Route Name", "Status"});

            RouteFunctions routeF = new RouteFunctions();
            routes = routeF.getAllRoute();

            for (Route r : routes) {
                if (matchesStatusFilter(r.isActive())) {
                    routeModel.addRow(new Object[]{
                        r.getRouteId(),
                        r.getRouteName(),
                        r.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tableRoute.setModel(routeModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading routes: " + e.getMessage());
        }
    }

    private void loadRouteStopTable(int filterRouteId) {
        try {
            javax.swing.table.DefaultTableModel stopModel = new javax.swing.table.DefaultTableModel();
            stopModel.setColumnIdentifiers(new String[]{"Route Stop ID", "Route Name", "Port Name", "Stop Order", "Real Order", "Status", "City"});

            List<Object[]> stopRows = database.selectAllMethodsCRUD.screenRoute(activeFilter());
            List<Object[]> filtered = new java.util.ArrayList<>();
            for (Object[] row : stopRows) {
                if (filterRouteId == -1 || ((Number) row[5]).intValue() == filterRouteId) {
                    filtered.add(row);
                }
            }

            filtered.sort((a, b) -> {
                int c = Integer.compare(((Number) a[5]).intValue(), ((Number) b[5]).intValue());
                if (c == 0) {
                    return Integer.compare(((Number) a[1]).intValue(), ((Number) b[1]).intValue());
                }
                return c;
            });

            int currentRouteIdForCounter = -1;
            int realOrderCounter = 1;

            for (Object[] rs : filtered) {
                int rowRouteId = ((Number) rs[5]).intValue();
                if (rowRouteId != currentRouteIdForCounter) {
                    currentRouteIdForCounter = rowRouteId;
                    realOrderCounter = 1;
                }

                boolean active = Boolean.TRUE.equals(rs[2]);
                String realOrderDisplay = "-";
                if (active) {
                    realOrderDisplay = String.valueOf(realOrderCounter);
                    realOrderCounter++;
                }

                stopModel.addRow(new Object[]{
                    rs[0],
                    rs[3],
                    rs[4],
                    rs[1],
                    realOrderDisplay,
                    active ? "Active" : "Inactive",
                    rs[6]
                });
            }
            tableRouteStop.setModel(stopModel);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading route stops: " + e.getMessage());
        }
    }

    private void setupListeners() {
        tableRoute.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableRoute.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedRouteId = Integer.parseInt(tableRoute.getValueAt(selectedRow, 0).toString());
                    String clickedRouteName = tableRoute.getValueAt(selectedRow, 1).toString();

                    if (selectedRouteFilterId == clickedRouteId) {
                        selectedRouteFilterId = -1;
                        tableRoute.clearSelection();
                        txtRouteName.setText("");
                        loadRouteStopTable(-1);
                    } else {
                        selectedRouteFilterId = clickedRouteId;
                        txtRouteName.setText(clickedRouteName);
                        loadRouteStopTable(selectedRouteFilterId);
                    }

                    tableRouteStop.clearSelection();
                    txtStopOrder.setText("");
                    comboPort.setSelectedIndex(-1);
                    lastSelectedTable = tableRoute;
                }
            }
        });

        tableRouteStop.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableRouteStop.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    String stopOrder = tableRouteStop.getValueAt(selectedRow, 3).toString();

                    if (tableRouteStop.isRowSelected(selectedRow) && stopOrder.equals(txtStopOrder.getText())) {
                        tableRouteStop.clearSelection();
                        txtStopOrder.setText("");
                        comboPort.setSelectedIndex(-1);
                        lastSelectedTable = null;
                    } else {
                        String routeName = tableRouteStop.getValueAt(selectedRow, 1).toString();
                        String portName = tableRouteStop.getValueAt(selectedRow, 2).toString();

                        txtRouteName.setText(routeName);
                        comboPort.setSelectedItem(portName);
                        txtStopOrder.setText(stopOrder);

                        for (int i = 0; i < tableRoute.getRowCount(); i++) {
                            if (tableRoute.getValueAt(i, 1).toString().equals(routeName)) {
                                tableRoute.setRowSelectionInterval(i, i);
                                tableRoute.scrollRectToVisible(tableRoute.getCellRect(i, 0, true));
                                selectedRouteFilterId = Integer.parseInt(tableRoute.getValueAt(i, 0).toString());
                                break;
                            }
                        }
                        lastSelectedTable = tableRouteStop;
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
        tableRoute = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableRouteStop = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        comboPort = new javax.swing.JComboBox<>();
        txtStopOrder = new javax.swing.JTextField();
        txtRouteName = new javax.swing.JTextField();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        checkInactive = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkAll1 = new javax.swing.JCheckBox();
        jLabel7 = new javax.swing.JLabel();
        btnDelete = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Route");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 40, -1, -1));

        jLabel2.setText("Route Stop");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 40, -1, -1));

        tableRoute.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableRoute);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, -1, -1));

        tableRouteStop.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableRouteStop);

        getContentPane().add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 110, -1, -1));

        jLabel3.setText("Route Name:");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 620, -1, -1));

        jLabel4.setText("Stop Order");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 620, 80, 30));

        jLabel5.setText("Route Name");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 570, -1, -1));

        getContentPane().add(comboPort, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 570, 230, -1));

        txtStopOrder.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtStopOrderKeyTyped(evt);
            }
        });
        getContentPane().add(txtStopOrder, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 630, 90, -1));
        getContentPane().add(txtRouteName, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 620, 200, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 510, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 580, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 650, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        getContentPane().add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 290, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        getContentPane().add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 250, -1, -1));

        checkAll1.setText("ALL");
        checkAll1.addActionListener(this::checkAll1ActionPerformed);
        getContentPane().add(checkAll1, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 210, -1, -1));

        jLabel7.setText("FILTER");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 180, 90, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 650, -1, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtStopOrderKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtStopOrderKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c) && c != java.awt.event.KeyEvent.VK_BACK_SPACE) {
            evt.consume();
        }    }//GEN-LAST:event_txtStopOrderKeyTyped

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        String routeName = txtRouteName.getText().trim();
        String stopOrderStr = txtStopOrder.getText().trim();
        String selectedPort = comboPort.getSelectedItem() != null ? comboPort.getSelectedItem().toString() : "";

        if (routeName.isEmpty() && stopOrderStr.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a Route Name or Stop Details!");
            return;
        }

        try {
            RouteFunctions routeF = new RouteFunctions();
            RouteStopFunctions stopF = new RouteStopFunctions();

            if (!routeName.isEmpty() && stopOrderStr.isEmpty()) {
                routes = routeF.getAllRoute();
                if (routes == null) {
                    routes = new java.util.ArrayList<>();
                }

                for (Route r : routes) {
                    if (r.getRouteName().equalsIgnoreCase(routeName)) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Route already exists!");
                        return;
                    }
                }

                Route newRoute = new Route();
                newRoute.setRouteName(routeName);
                newRoute.setIsActive(false);

                routeF.addRoute(newRoute);
                loadRouteTable();
                txtRouteName.setText("");
                javax.swing.JOptionPane.showMessageDialog(this, "Route added successfully!");

            } else if (!stopOrderStr.isEmpty()) {
                int selectedRouteRow = tableRoute.getSelectedRow();
                if (selectedRouteRow == -1 || selectedPort.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Route from the table and a Port!");
                    return;
                }

                int routeId = Integer.parseInt(tableRoute.getValueAt(selectedRouteRow, 0).toString());

                boolean isRouteActive = true;
                for (Route r : routes) {
                    if (r.getRouteId() == routeId) {
                        isRouteActive = r.isActive();
                        break;
                    }
                }

                int portId = -1;
                for (Port p : ports) {
                    if (p.getPortName().equalsIgnoreCase(selectedPort)) {
                        portId = p.getPortId();
                        break;
                    }
                }

                int stopOrder = Integer.parseInt(stopOrderStr);
                routeStops = stopF.getAllRouteStop();
                if (routeStops == null) {
                    routeStops = new java.util.ArrayList<>();
                }

                for (RouteStop rs : routeStops) {
                    if (rs.getRouteId() == routeId && rs.getStopOrder() == stopOrder) {
                        javax.swing.JOptionPane.showMessageDialog(this, "A stop with this order number already exists in this route!");
                        return;
                    }
                }

                RouteStop newStop = new RouteStop();
                newStop.setRouteId(routeId);
                newStop.setPortId(portId);
                newStop.setStopOrder(stopOrder);
                newStop.setIsActive(isRouteActive);

                stopF.addRouteStop(newStop);

                loadRouteTable();
                selectedRouteFilterId = routeId;
                loadRouteStopTable(selectedRouteFilterId);

                for (int i = 0; i < tableRoute.getRowCount(); i++) {
                    if (Integer.parseInt(tableRoute.getValueAt(i, 0).toString()) == routeId) {
                        tableRoute.setRowSelectionInterval(i, i);
                        break;
                    }
                }

                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);

                if (isRouteActive) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Route stop added successfully!");
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Route stop added as Inactive because the parent route is inactive!");
                }
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();

        }    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a route or stop to update!");
            return;
        }

        try {
            RouteFunctions routeF = new RouteFunctions();
            RouteStopFunctions stopF = new RouteStopFunctions();

            if (lastSelectedTable == tableRoute) {
                int selectedRow = tableRoute.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int routeId = Integer.parseInt(tableRoute.getValueAt(selectedRow, 0).toString());
                String routeName = txtRouteName.getText().trim();

                if (routeName.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a route name!");
                    return;
                }

                Route updatedRoute = routeF.getRouteById(routeId);
                if (updatedRoute == null) {
                    updatedRoute = new Route();
                    updatedRoute.setRouteId(routeId);
                }
                updatedRoute.setRouteName(routeName);

                routeF.updateRoute(updatedRoute);
                loadRouteTable();
                loadRouteStopTable(selectedRouteFilterId);

                txtRouteName.setText("");
                lastSelectedTable = null;
                tableRoute.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Route updated successfully!");

            } else if (lastSelectedTable == tableRouteStop) {
                int selectedRow = tableRouteStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int routeId = selectedRouteFilterId;

                boolean isRouteActive = false;
                for (Route r : routes) {
                    if (r.getRouteId() == routeId) {
                        isRouteActive = r.isActive();
                        break;
                    }
                }
                if (!isRouteActive) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Cannot update stop! The parent route is inactive.");
                    return;
                }

                int stopId = Integer.parseInt(tableRouteStop.getValueAt(selectedRow, 0).toString());
                String stopOrderStr = txtStopOrder.getText().trim();
                String selectedPort = comboPort.getSelectedItem() != null ? comboPort.getSelectedItem().toString() : "";

                if (stopOrderStr.isEmpty() || selectedPort.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill stop order and port!");
                    return;
                }

                int portId = -1;
                for (Port p : ports) {
                    if (p.getPortName().equalsIgnoreCase(selectedPort)) {
                        portId = p.getPortId();
                        break;
                    }
                }

                int newStopOrder = Integer.parseInt(stopOrderStr);
                routeStops = stopF.getAllRouteStop();
                for (RouteStop rs : routeStops) {
                    if (rs.getRouteId() == routeId && rs.getStopOrder() == newStopOrder && rs.getRouteStopId() != stopId) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Another stop already uses this order number!");
                        return;
                    }
                }

                RouteStop updatedStop = stopF.getRouteStopById(stopId);
                if (updatedStop == null) {
                    updatedStop = new RouteStop();
                    updatedStop.setRouteStopId(stopId);
                }

                updatedStop.setRouteId(routeId);
                updatedStop.setPortId(portId);
                updatedStop.setStopOrder(newStopOrder);

                stopF.updateRouteStop(updatedStop);

                loadRouteTable();
                loadRouteStopTable(selectedRouteFilterId);

                for (int i = 0; i < tableRoute.getRowCount(); i++) {
                    if (Integer.parseInt(tableRoute.getValueAt(i, 0).toString()) == routeId) {
                        tableRoute.setRowSelectionInterval(i, i);
                        break;
                    }
                }

                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);
                lastSelectedTable = null;
                tableRouteStop.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Route stop updated successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();

        }    }//GEN-LAST:event_btnUpdateActionPerformed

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
        loadRouteTable();
        loadRouteStopTable(selectedRouteFilterId);
    }

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a route or stop to toggle status!");
            return;
        }

        try {
            RouteFunctions routeF = new RouteFunctions();
            RouteStopFunctions stopF = new RouteStopFunctions();

            if (lastSelectedTable == tableRoute) {
                int selectedRow = tableRoute.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int routeId = Integer.parseInt(tableRoute.getValueAt(selectedRow, 0).toString());
                Route selectedRoute = routeF.getRouteById(routeId);

                if (selectedRoute != null) {
                    if (selectedRoute.isActive()) {
                        routeF.unactivateRoute(routeId);
                        routeStops = stopF.getAllRouteStop();
                        if (routeStops != null) {
                            for (RouteStop rs : routeStops) {
                                if (rs.getRouteId() == routeId) {
                                    stopF.unactivateRouteStop(rs.getRouteStopId());
                                }
                            }
                        }
                    } else {
                        routeF.activateRoute(routeId);
                        routeStops = stopF.getAllRouteStop();
                        if (routeStops != null) {
                            for (RouteStop rs : routeStops) {
                                if (rs.getRouteId() == routeId) {
                                    stopF.activateRouteStop(rs.getRouteStopId());
                                }
                            }
                        }
                    }
                }

                selectedRouteFilterId = -1;
                loadTables();

                txtRouteName.setText("");
                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);
                lastSelectedTable = null;

            } else if (lastSelectedTable == tableRouteStop) {
                int selectedRow = tableRouteStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int stopId = Integer.parseInt(tableRouteStop.getValueAt(selectedRow, 0).toString());
                RouteStop selectedStop = stopF.getRouteStopById(stopId);

                if (selectedStop != null) {
                    Route parentRoute = routeF.getRouteById(selectedStop.getRouteId());
                    if (parentRoute != null && !parentRoute.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle stop status! The parent route is inactive.");
                        return;
                    }

                    if (selectedStop.isActive()) {
                        stopF.unactivateRouteStop(stopId);
                    } else {
                        stopF.activateRouteStop(stopId);
                    }
                }

                int currentFilter = selectedRouteFilterId;
                loadRouteTable();
                loadRouteStopTable(currentFilter);

                if (currentFilter != -1) {
                    for (int i = 0; i < tableRoute.getRowCount(); i++) {
                        if (Integer.parseInt(tableRoute.getValueAt(i, 0).toString()) == currentFilter) {
                            tableRoute.setRowSelectionInterval(i, i);
                            break;
                        }
                    }
                }

                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);
                lastSelectedTable = null;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();

        }    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void checkAll1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAll1ActionPerformed
        checkAll1.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkAll1ActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll1.setSelected(false);
        checkInactive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll1.setSelected(false);
        checkActive.setSelected(false);
        reloadFilteredTables();
    }//GEN-LAST:event_checkInactiveActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a route or stop to delete!");
            return;
        }

        try {
            RouteFunctions routeF = new RouteFunctions();
            RouteStopFunctions stopF = new RouteStopFunctions();

            if (lastSelectedTable == tableRoute) {
                int selectedRow = tableRoute.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int routeId = Integer.parseInt(tableRoute.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this route?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                routeStops = stopF.getAllRouteStop();
                for (RouteStop rs : routeStops) {
                    if (rs.getRouteId() == routeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This route has stops.");
                        return;
                    }
                }

                java.util.List<classes.Voyage> voyages = new functions.VoyageFunctions().getAllVoyage();
                for (classes.Voyage v : voyages) {
                    if (v.getRouteId() == routeId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This route is used by one or more voyages.");
                        return;
                    }
                }

                routeF.deleteRoute(routeId);
                selectedRouteFilterId = -1;
                loadTables();

                txtRouteName.setText("");
                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Route deleted successfully!");

            } else if (lastSelectedTable == tableRouteStop) {
                int selectedRow = tableRouteStop.getSelectedRow();
                if (selectedRow == -1) {
                    return;
                }

                int stopId = Integer.parseInt(tableRouteStop.getValueAt(selectedRow, 0).toString());

                int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to permanently delete this route stop?",
                        "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                        javax.swing.JOptionPane.WARNING_MESSAGE);
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                java.util.List<classes.VoyageStop> voyageStops = new functions.VoyageStopFunctions().getAllVoyageStop();
                for (classes.VoyageStop vs : voyageStops) {
                    if (vs.getRouteStopId() == stopId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This stop is used in one or more voyages.");
                        return;
                    }
                }

                stopF.deleteRouteStop(stopId);
                int currentFilter = selectedRouteFilterId;
                loadRouteTable();
                loadRouteStopTable(currentFilter);

                if (currentFilter != -1) {
                    for (int i = 0; i < tableRoute.getRowCount(); i++) {
                        if (Integer.parseInt(tableRoute.getValueAt(i, 0).toString()) == currentFilter) {
                            tableRoute.setRowSelectionInterval(i, i);
                            break;
                        }
                    }
                }

                txtStopOrder.setText("");
                comboPort.setSelectedIndex(-1);
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Route stop deleted successfully!");
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            e.printStackTrace();

        }    }//GEN-LAST:event_btnDeleteActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new screenRoute().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkAll1;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JComboBox<String> comboPort;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable tableRoute;
    private javax.swing.JTable tableRouteStop;
    private javax.swing.JTextField txtRouteName;
    private javax.swing.JTextField txtStopOrder;
    // End of variables declaration//GEN-END:variables
}
