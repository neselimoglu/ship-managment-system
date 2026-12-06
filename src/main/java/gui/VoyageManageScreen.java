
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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class VoyageManageScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VoyageManageScreen.class.getName());
    private List<Voyage> voyages;
    private List<VoyageStop> voyageStops;
    private List<VoyageType> voyageTypes;
    private List<Route> routes;
    private List<Ship> ships;
    private Map<Integer, Integer> routeStopIdByOrder = new HashMap<>();
    private int selectedVoyageFilterId = -1;
    private int currentSelectedRouteId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    
    public VoyageManageScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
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

            List<Object[]> stops = database.SelectAllMethodsCRUD.screenVoyageRouteStops(null, routeId);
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
            logger.log(java.util.logging.Level.SEVERE, null, e);
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading route stops: " + e.getMessage());
        }
    }

    private void loadTables() {
        loadVoyageTable();
        loadVoyageStopTable(-1);
    }

    private String fmtTs(Object o) {
        if (o == null) return "";
        java.time.LocalDateTime ldt = null;
        if (o instanceof java.sql.Timestamp ts) ldt = ts.toLocalDateTime();
        else if (o instanceof java.time.LocalDateTime l) ldt = l;
        if (ldt != null) return ldt.format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        return o.toString();
    }

    private void loadVoyageTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"ID", "Type", "Route", "Ship", "Departure", "Arrival", "State", "System Status"});

            List<Object[]> voyageRows = database.SelectAllMethodsCRUD.screenVoyageList(activeFilter());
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

            List<Integer> voyageIds = new ArrayList<>();
            if (filterVoyageId != -1) {
                voyageIds.add(filterVoyageId);
            } else if (tableVoyage.getModel() instanceof javax.swing.table.DefaultTableModel m) {
                for (int i = 0; i < m.getRowCount(); i++) {
                    try {
                        voyageIds.add(Integer.parseInt(String.valueOf(m.getValueAt(i, 0))));
                    } catch (NumberFormatException ignored) {
                        logger.log(java.util.logging.Level.FINE, "Invalid voyage id in table", ignored);
                    }
                }
            }

            for (int vid : voyageIds) {
                List<Object[]> stopRows = database.SelectAllMethodsCRUD.screenVoyageStops(activeFilter(), vid);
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

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel12 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
        btnBack = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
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

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("FILTER");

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

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(44, Short.MAX_VALUE)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSoftDelete)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(btnBack)
                .addGap(59, 59, 59)
                .addComponent(jLabel12)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(67, 67, 67)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(168, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Voyage");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Voyage Stop");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 270, -1, -1));

        jScrollPane1.setForeground(new java.awt.Color(19, 41, 61));

        tableVoyage.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableVoyage.setForeground(new java.awt.Color(19, 41, 61));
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

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 60, 950, 190));

        jScrollPane2.setForeground(new java.awt.Color(19, 41, 61));

        tableVoyageStop.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableVoyageStop.setForeground(new java.awt.Color(19, 41, 61));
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

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 310, 940, 200));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Voyage Type");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 550, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Route");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 590, -1, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Ship");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 630, -1, -1));

        txtEstimatedArrival.setForeground(new java.awt.Color(19, 41, 61));
        txtEstimatedArrival.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtEstimatedArrival.addActionListener(this::txtEstimatedArrivalActionPerformed);
        jPanel3.add(txtEstimatedArrival, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 590, 140, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Departure Time");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 550, -1, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(19, 41, 61));
        jLabel7.setText("Estimated Arrival");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 590, -1, -1));

        txtDepartureTime.setForeground(new java.awt.Color(19, 41, 61));
        txtDepartureTime.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel3.add(txtDepartureTime, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 550, 140, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(19, 41, 61));
        jLabel8.setText("Status");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 630, -1, -1));

        comboRouteStop.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboRouteStop.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboRouteStop, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 550, 210, 30));

        comboVoyageType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboVoyageType.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboVoyageType, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 550, 140, 30));

        comboRoute.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboRoute.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboRoute, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 590, 140, 30));

        comboShip.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboShip.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboShip, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 630, 140, 30));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(19, 41, 61));
        jLabel9.setText("Route Stop");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 550, -1, 20));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(19, 41, 61));
        jLabel10.setText("Stop Arrival");
        jPanel3.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 590, -1, 20));

        txtStopArrival.setForeground(new java.awt.Color(19, 41, 61));
        txtStopArrival.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel3.add(txtStopArrival, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 590, 210, 30));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(19, 41, 61));
        jLabel11.setText("Stop Departure");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 630, -1, 20));

        txtStopDeparture.setForeground(new java.awt.Color(19, 41, 61));
        txtStopDeparture.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel3.add(txtStopDeparture, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 630, 210, 30));

        comboStatus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboStatus.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 630, 140, -1));

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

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
                    voyageStops = new ArrayList<>();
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
                java.time.LocalDateTime stopArr = java.time.LocalDateTime.parse(arrStr, formatter);
                java.time.LocalDateTime stopDep = java.time.LocalDateTime.parse(depStr, formatter);
                if (stopDep.isBefore(stopArr)) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Stop departure time must be after arrival time!");
                    return;
                }
                newVs.setArrivalTime(stopArr);
                newVs.setDepartureTime(stopDep);
                newVs.setIsActive(false);

                vsf.addVoyageStop(newVs);
                loadVoyageStopTable(selectedVoyageFilterId);
                javax.swing.JOptionPane.showMessageDialog(this, "Voyage stop added successfully as Inactive!");
            }
        } catch (java.time.format.DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD HH:mm:ss");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);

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
            logger.log(java.util.logging.Level.SEVERE, null, e);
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
                        Route parentRoute = selectedV.getRouteId() != null
                                ? new RouteFunctions().getRouteById(selectedV.getRouteId()) : null;
                        Ship parentShip = selectedV.getShipId() != null
                                ? new ShipFunctions().getShipById(selectedV.getShipId()) : null;
                        if ((parentRoute != null && !parentRoute.isActive())
                                || (parentShip != null && !parentShip.isActive())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent route or ship is inactive.");
                            return;
                        }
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

                List<classes.Ticket> tickets = new functions.TicketFunctions().getAllTicket();
                for (classes.Ticket t : tickets) {
                    if (t.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has tickets.");
                        return;
                    }
                }

                List<classes.VoyageCrew> crews = new functions.VoyageCrewFunctions().getAllVoyageCrew();
                for (classes.VoyageCrew vc : crews) {
                    if (vc.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has crew assignments.");
                        return;
                    }
                }

                List<classes.VoyageTicketQuota> quotas = new functions.VoyageTicketQuotaFunctions().getAllVoyageTicketQuota();
                for (classes.VoyageTicketQuota q : quotas) {
                    if (q.getVoyageId() == vId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This voyage has ticket quotas.");
                        return;
                    }
                }

                List<classes.CartItem> cartItems = new functions.CartItemFunctions().getAllCartItem();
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
                if (confirm != javax.swing.JOptionPane.YES_OPTION) {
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
            logger.log(java.util.logging.Level.SEVERE, null, e);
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

    private void txtEstimatedArrivalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtEstimatedArrivalActionPerformed
    }//GEN-LAST:event_txtEstimatedArrivalActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        
        java.awt.EventQueue.invokeLater(() -> new VoyageManageScreen().setVisible(true));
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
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
