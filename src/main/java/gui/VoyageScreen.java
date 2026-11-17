/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Voyage;
import classes.VoyageType;
import classes.Ship;
import classes.ShipModel;
import classes.Route;
import classes.RouteStop;
import classes.Port;
import classes.PortType;
import classes.Region;
import classes.Country;
import classes.Cabin;
import classes.CabinType;
import classes.Agency;
import classes.PassengerType;
import classes.TicketType;
import classes.VoyageTicketQuota;
import classes.Ticket;
import classes.Cart;
import classes.CartItem;
import functions.VoyageFunctions;
import functions.VoyageTypeFunctions;
import functions.ShipFunctions;
import functions.ShipModelFunctions;
import functions.RouteFunctions;
import functions.RouteStopFunctions;
import functions.PortFunctions;
import functions.PortTypeFunctions;
import functions.RegionFunctions;
import functions.CountryFunctions;
import functions.CabinFunctions;
import functions.CabinTypeFunctions;
import functions.AgencyFunctions;
import functions.PassengerTypeFunctions;
import functions.TicketTypeFunctions;
import functions.VoyageTicketQuotaFunctions;
import functions.TicketFunctions;
import functions.CartFunctions;
import functions.CartItemFunctions;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author memin
 */
public class VoyageScreen extends javax.swing.JFrame {

    private int currentVoyageId = -1;
    private int currentShipId = -1;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VoyageScreen.class.getName());

    /**
     * Creates new form VoyageScreen
     */
    public VoyageScreen() {
        this(-1);
    }

    public VoyageScreen(int voyageId) {
        initComponents();
        
        this.setLocationRelativeTo(null);
        
        txtAreaDescription.setEditable(false);
        
        cBoxCabinType.setSelectedIndex(-1);
        cBoxAgency.setSelectedIndex(-1);
        cBoxPassangerType.setSelectedIndex(-1);
        cBoxTicketType.setSelectedIndex(-1);
        
        
        // bilgileri doldurur
        lblShipName.setText("");
        lblShipModel.setText("");
        lblProductionYear.setText("");
        lblPassangerCapacity.setText("");
        lblAvailableCabins.setText("");
        lblStartingPrice.setText("");
        lblMaxPrice.setText("");
        lblMinBaggagekg.setText("");
        lblVoyageId.setText("");
        lblVoyageType.setText("");
        lblVoyageStatus.setText("");
        lblDepartureDate.setText("");
        lblEstimatedArrival.setText("");
        lblDurationHour.setText("");
        lblRouteName.setText("");
        lblDepartureLocation.setText("");
        lblDeparturePortType.setText("");
        lblDepartureRegion.setText("");
        lblDestinationLocation.setText("");
        lblDestinationPortType.setText("");
        lblDestinationRegion.setText("");
        lblTotalStops.setText("");
        
        txtAreaDescription.setText("");
        lblPrice.setText("");
        
        cBoxAgency.addItem("");
        cBoxCabinType.addItem("");
        cBoxPassangerType.addItem("");
        cBoxTicketType.addItem("");

        loadBookingCombos();
        cBoxCabinType.addActionListener(e -> updatePrice());
        cBoxAgency.addActionListener(e -> updatePrice());
        cBoxPassangerType.addActionListener(e -> updatePrice());
        cBoxTicketType.addActionListener(e -> updatePrice());

        if (voyageId > 0) {
            loadVoyageDetails(voyageId);
        }
    }

    private void loadVoyageDetails(int voyageId) {
        try {
            Voyage voyage = new VoyageFunctions().getVoyageById(voyageId);
            if (voyage == null) {
                JOptionPane.showMessageDialog(this, "Voyage not found!");
                return;
            }
            currentVoyageId = voyageId;
            currentShipId = voyage.getShipId() != null ? voyage.getShipId() : -1;

            lblVoyageId.setText(String.valueOf(voyage.getVoyageId()));
            lblVoyageStatus.setText(voyage.getStatus() != null ? voyage.getStatus() : "-");

            VoyageType voyageType = voyage.getVoyageTypeId() != null
                    ? new VoyageTypeFunctions().getVoyageTypeById(voyage.getVoyageTypeId()) : null;
            lblVoyageType.setText(voyageType != null ? voyageType.getTypeName() : "-");

            if (voyage.getDepartureTime() != null) {
                lblDepartureDate.setText(voyage.getDepartureTime().toString().replace('T', ' '));
            }
            if (voyage.getEstimatedArrival() != null) {
                lblEstimatedArrival.setText(voyage.getEstimatedArrival().toString().replace('T', ' '));
                if (voyage.getDepartureTime() != null) {
                    lblDurationHour.setText(ChronoUnit.HOURS.between(voyage.getDepartureTime(), voyage.getEstimatedArrival()) + " h");
                }
            }

            Route route = voyage.getRouteId() != null ? new RouteFunctions().getRouteById(voyage.getRouteId()) : null;
            if (route != null) {
                lblRouteName.setText(route.getRouteName());
                loadRouteStops(route.getRouteId());
            }

            Ship ship = voyage.getShipId() != null ? new ShipFunctions().getShipById(voyage.getShipId()) : null;
            if (ship != null) {
                lblShipName.setText(ship.getShipName());
                ShipModel model = ship.getShipModelId() != null ? new ShipModelFunctions().getShipModelById(ship.getShipModelId()) : null;
                if (model != null) {
                    lblShipModel.setText(model.getModelName());
                    lblProductionYear.setText(model.getProductionYear() != null ? model.getProductionYear().toString() : "-");
                    lblPassangerCapacity.setText(model.getMaxPassenger() != null ? model.getMaxPassenger().toString() : "-");
                }
                loadCabinAndPriceInfo(ship.getShipId(), voyageId);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading voyage details: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void loadRouteStops(int routeId) {
        List<RouteStop> stops = new ArrayList<>();
        for (RouteStop rs : new RouteStopFunctions().getAllRouteStop()) {
            if (rs.isActive() && rs.getRouteId() != null && rs.getRouteId() == routeId) {
                stops.add(rs);
            }
        }
        stops.sort(Comparator.comparing(rs -> rs.getStopOrder() != null ? rs.getStopOrder() : 0));

        lblTotalStops.setText(String.valueOf(stops.size()));

        StringBuilder itinerary = new StringBuilder();
        int order = 1;
        for (RouteStop rs : stops) {
            Port port = rs.getPortId() != null ? new PortFunctions().getPortById(rs.getPortId()) : null;
            String portName = port != null ? port.getPortName() : "Unknown Port";
            itinerary.append(order++).append(". ").append(portName).append("\n");

            if (order == 2) {
                fillPortLabels(port, true);
            }
            if (order == stops.size() + 1) {
                fillPortLabels(port, false);
            }
        }
        txtAreaDescription.setText(itinerary.length() > 0 ? itinerary.toString() : "No stops defined for this route.");
    }

    private void fillPortLabels(Port port, boolean departure) {
        if (port == null) return;
        javax.swing.JLabel loc = departure ? lblDepartureLocation : lblDestinationLocation;
        javax.swing.JLabel type = departure ? lblDeparturePortType : lblDestinationPortType;
        javax.swing.JLabel region = departure ? lblDepartureRegion : lblDestinationRegion;

        loc.setText(port.getPortName());

        PortType portType = port.getPortTypeId() != null ? new PortTypeFunctions().getPortTypeById(port.getPortTypeId()) : null;
        type.setText(portType != null ? portType.getTypeName() : "-");

        Country country = port.getCountryId() != null ? new CountryFunctions().getCountryById(port.getCountryId()) : null;
        String countryName = country != null ? country.getCountryName() : "-";
        Region regionObj = country != null && country.getRegionId() != null ? new RegionFunctions().getRegionById(country.getRegionId()) : null;
        region.setText(regionObj != null ? regionObj.getRegionName() : countryName);
    }

    private void loadCabinAndPriceInfo(int shipId, int voyageId) {
        int cabinCount = 0;
        List<Integer> cabinTypeIds = new ArrayList<>();
        for (Cabin cabin : new CabinFunctions().getAllCabin()) {
            if (cabin.isActive() && cabin.getShipId() != null && cabin.getShipId() == shipId) {
                cabinCount++;
                if (cabin.getCabinTypeId() != null) cabinTypeIds.add(cabin.getCabinTypeId());
            }
        }
        lblAvailableCabins.setText(String.valueOf(cabinCount));

        List<VoyageTicketQuota> quotas = new ArrayList<>();
        for (VoyageTicketQuota q : new VoyageTicketQuotaFunctions().getAllVoyageTicketQuota()) {
            if (q.isActive() && q.getVoyageId() == voyageId) {
                quotas.add(q);
            }
        }

        List<TicketType> quotaTicketTypes = new ArrayList<>();
        BigDecimal minMultiplier = null, maxMultiplier = null, minBaggage = null;
        for (VoyageTicketQuota q : quotas) {
            TicketType tt = new TicketTypeFunctions().getTicketTypeById(q.getTicketTypeId());
            if (tt == null || !tt.isActive()) continue;
            quotaTicketTypes.add(tt);
            if (tt.getPriceMultiplier() != null) {
                if (minMultiplier == null || tt.getPriceMultiplier().compareTo(minMultiplier) < 0) minMultiplier = tt.getPriceMultiplier();
                if (maxMultiplier == null || tt.getPriceMultiplier().compareTo(maxMultiplier) > 0) maxMultiplier = tt.getPriceMultiplier();
            }
            if (tt.getBaggageAllowanceKg() > 0) {
                BigDecimal bag = BigDecimal.valueOf(tt.getBaggageAllowanceKg());
                if (minBaggage == null || bag.compareTo(minBaggage) < 0) minBaggage = bag;
            }
        }

        List<BigDecimal> cabinPrices = new ArrayList<>();
        for (int ctId : cabinTypeIds) {
            CabinType ct = new CabinTypeFunctions().getCabinTypeById(ctId);
            if (ct != null && ct.isActive() && ct.getBasePrice() != null) {
                cabinPrices.add(ct.getBasePrice());
            }
        }

        if (!cabinPrices.isEmpty() && minMultiplier != null && maxMultiplier != null) {
            BigDecimal minCabin = cabinPrices.stream().min(BigDecimal::compareTo).get();
            BigDecimal maxCabin = cabinPrices.stream().max(BigDecimal::compareTo).get();
            lblStartingPrice.setText(minCabin.multiply(minMultiplier).setScale(2, RoundingMode.HALF_UP).toString());
            lblMaxPrice.setText(maxCabin.multiply(maxMultiplier).setScale(2, RoundingMode.HALF_UP).toString());
        } else {
            lblStartingPrice.setText("-");
            lblMaxPrice.setText("-");
        }
        lblMinBaggagekg.setText(minBaggage != null ? minBaggage.toPlainString() : "-");

        cBoxTicketType.removeAllItems();
        cBoxTicketType.addItem("");
        if (quotaTicketTypes.isEmpty()) {
            for (TicketType tt : new TicketTypeFunctions().getAllTicketType()) {
                if (tt.isActive()) cBoxTicketType.addItem(tt.getTypeName());
            }
        } else {
            for (TicketType tt : quotaTicketTypes) {
                cBoxTicketType.addItem(tt.getTypeName());
            }
        }
    }

    private void loadBookingCombos() {
        try {
            for (CabinType ct : new CabinTypeFunctions().getAllCabinType()) {
                if (ct.isActive()) cBoxCabinType.addItem(ct.getTypeName());
            }
            for (Agency a : new AgencyFunctions().getAllAgency()) {
                if (a.isActive()) cBoxAgency.addItem(a.getAgencyName());
            }
            for (PassengerType pt : new PassengerTypeFunctions().getAllPassengerType()) {
                if (pt.isActive()) cBoxPassangerType.addItem(pt.getTypeName());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading booking options: " + e.getMessage());
        }
    }

    private void updatePrice() {
        try {
            String cabinName = cBoxCabinType.getSelectedItem() != null ? cBoxCabinType.getSelectedItem().toString() : null;
            String ticketName = cBoxTicketType.getSelectedItem() != null ? cBoxTicketType.getSelectedItem().toString() : null;
            String paxName = cBoxPassangerType.getSelectedItem() != null ? cBoxPassangerType.getSelectedItem().toString() : null;

            CabinType cabin = findByName(new CabinTypeFunctions().getAllCabinType(), cabinName, CabinType::getTypeName);
            TicketType ticket = findByName(new TicketTypeFunctions().getAllTicketType(), ticketName, TicketType::getTypeName);
            PassengerType pax = findByName(new PassengerTypeFunctions().getAllPassengerType(), paxName, PassengerType::getTypeName);

            if (cabin == null || ticket == null || pax == null
                    || cabin.getBasePrice() == null || ticket.getPriceMultiplier() == null || pax.getDiscountRate() == null) {
                lblPrice.setText("");
                return;
            }

            BigDecimal price = computePrice(cabin, ticket, pax);
            lblPrice.setText(price != null ? price.toPlainString() : "");
        } catch (Exception e) {
            lblPrice.setText("");
        }
    }

    private <T> T findByName(List<T> list, String name, java.util.function.Function<T, String> getter) {
        if (name == null || name.isEmpty()) return null;
        for (T item : list) {
            String v = getter.apply(item);
            if (v != null && v.equalsIgnoreCase(name)) return item;
        }
        return null;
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
        btnLogout = new javax.swing.JButton();
        btnProfile = new javax.swing.JButton();
        btnHome = new javax.swing.JButton();
        btnTicket = new javax.swing.JButton();
        btnCart = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel3 = new javax.swing.JPanel();
        lblShipName = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblShipModel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblProductionYear = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblPassangerCapacity = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblDepartureDate = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblEstimatedArrival = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblRouteName = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtAreaDescription = new javax.swing.JTextArea();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        cBoxCabinType = new javax.swing.JComboBox<>();
        cBoxAgency = new javax.swing.JComboBox<>();
        cBoxPassangerType = new javax.swing.JComboBox<>();
        cBoxTicketType = new javax.swing.JComboBox<>();
        jLabel14 = new javax.swing.JLabel();
        lblVoyageId = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        lblVoyageType = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        lblVoyageStatus = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        lblDurationHour = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        lblDepartureLocation = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        lblDeparturePortType = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        lblDepartureRegion = new javax.swing.JLabel();
        lblDestinationLocation = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        lblDestinationPortType = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        lblDestinationRegion = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        lblTotalStops = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        lblAvailableCabins = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        lblStartingPrice = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lblMaxPrice = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        lblMinBaggagekg = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1200, 730));
        setMinimumSize(new java.awt.Dimension(1200, 730));
        setPreferredSize(new java.awt.Dimension(1200, 730));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setMaximumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(38, 38, 38));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 700));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnLogout.setBackground(new java.awt.Color(153, 0, 0));
        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnProfile.setBackground(new java.awt.Color(51, 51, 51));
        btnProfile.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnProfile.setForeground(new java.awt.Color(0, 102, 153));
        btnProfile.setText("Profile");
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnHome.setBackground(new java.awt.Color(0, 51, 153));
        btnHome.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 255, 255));
        btnHome.setText("Home");
        btnHome.addActionListener(this::btnHomeActionPerformed);

        btnTicket.setBackground(new java.awt.Color(0, 102, 153));
        btnTicket.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnTicket.setForeground(new java.awt.Color(255, 255, 255));
        btnTicket.setText("Ticket");
        btnTicket.addActionListener(this::btnTicketActionPerformed);

        btnCart.setBackground(new java.awt.Color(0, 153, 153));
        btnCart.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnCart.setForeground(new java.awt.Color(255, 255, 255));
        btnCart.setText("Cart");
        btnCart.addActionListener(this::btnCartActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTicket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.DEFAULT_SIZE, 128, Short.MAX_VALUE))
                .addContainerGap(37, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(132, 132, 132)
                .addComponent(btnHome)
                .addGap(37, 37, 37)
                .addComponent(btnTicket)
                .addGap(34, 34, 34)
                .addComponent(btnCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 256, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(33, 33, 33)
                .addComponent(btnLogout)
                .addGap(48, 48, 48))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 700));

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 1400));

        lblShipName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblShipName.setForeground(new java.awt.Color(255, 255, 255));
        lblShipName.setText("jLabel1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ship Name :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Ship Model :");

        lblShipModel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblShipModel.setForeground(new java.awt.Color(255, 255, 255));
        lblShipModel.setText("jLabel3");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Production Year :");

        lblProductionYear.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblProductionYear.setForeground(new java.awt.Color(255, 255, 255));
        lblProductionYear.setText("jLabel4");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Passanger Capacity :");

        lblPassangerCapacity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPassangerCapacity.setForeground(new java.awt.Color(255, 255, 255));
        lblPassangerCapacity.setText("jLabel4");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Departure Date :");

        lblDepartureDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureDate.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureDate.setText("jLabel4");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Estimated Arrival :");

        lblEstimatedArrival.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblEstimatedArrival.setForeground(new java.awt.Color(255, 255, 255));
        lblEstimatedArrival.setText("jLabel7");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Route Name :");

        lblRouteName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblRouteName.setForeground(new java.awt.Color(255, 255, 255));
        lblRouteName.setText("jLabel7");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Description :");

        txtAreaDescription.setColumns(20);
        txtAreaDescription.setLineWrap(true);
        txtAreaDescription.setRows(5);
        txtAreaDescription.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtAreaDescription);

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Cabin Type :");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Agency :");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Passanger Type :");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Ticket Type :");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Price :");

        lblPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPrice.setForeground(new java.awt.Color(102, 255, 102));
        lblPrice.setText("Price :");

        jButton1.setBackground(new java.awt.Color(0, 153, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Buy");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        cBoxCabinType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxCabinType.setForeground(new java.awt.Color(255, 255, 255));

        cBoxAgency.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxAgency.setForeground(new java.awt.Color(255, 255, 255));

        cBoxPassangerType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxPassangerType.setForeground(new java.awt.Color(255, 255, 255));

        cBoxTicketType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxTicketType.setForeground(new java.awt.Color(255, 255, 255));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Voyage Id :");

        lblVoyageId.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageId.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageId.setText("jLabel7");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Voyage Type :");

        lblVoyageType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageType.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageType.setText("jLabel7");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Voyage Status :");

        lblVoyageStatus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageStatus.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageStatus.setText("jLabel7");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Duration Hour :");

        lblDurationHour.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDurationHour.setForeground(new java.awt.Color(255, 255, 255));
        lblDurationHour.setText("jLabel7");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Departure Location :");

        lblDepartureLocation.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureLocation.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureLocation.setText("jLabel7");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Departure Port Type :");

        lblDeparturePortType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDeparturePortType.setForeground(new java.awt.Color(255, 255, 255));
        lblDeparturePortType.setText("jLabel7");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Departure Region :");

        lblDepartureRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureRegion.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureRegion.setText("jLabel7");

        lblDestinationLocation.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationLocation.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationLocation.setText("jLabel7");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Destination Location :");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Destination Port Type :");

        lblDestinationPortType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationPortType.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationPortType.setText("jLabel7");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Destination Region :");

        lblDestinationRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationRegion.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationRegion.setText("jLabel7");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Total Stops :");

        lblTotalStops.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTotalStops.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalStops.setText("jLabel7");

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Available Cabins :");

        lblAvailableCabins.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAvailableCabins.setForeground(new java.awt.Color(255, 255, 255));
        lblAvailableCabins.setText("jLabel7");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Starting Price :");

        lblStartingPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblStartingPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblStartingPrice.setText("jLabel7");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Max Price :");

        lblMaxPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMaxPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblMaxPrice.setText("jLabel7");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(255, 255, 255));
        jLabel30.setText("Min Baggage kg :");

        lblMinBaggagekg.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMinBaggagekg.setForeground(new java.awt.Color(255, 255, 255));
        lblMinBaggagekg.setText("jLabel7");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblEstimatedArrival, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel16)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblVoyageStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel14)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblVoyageId, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel15)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblVoyageType, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel6)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblDepartureDate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblPassangerCapacity, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel3)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblProductionYear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel2)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblShipModel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblShipName, javax.swing.GroupLayout.PREFERRED_SIZE, 870, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel7)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblRouteName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel8)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(jScrollPane3))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel13)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lblPrice)
                                    .addGap(288, 288, 288)
                                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel10, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGap(18, 18, 18)
                                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(cBoxCabinType, 0, 289, Short.MAX_VALUE)
                                        .addComponent(cBoxAgency, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cBoxPassangerType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(cBoxTicketType, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addContainerGap())
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDestinationPortType, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDeparturePortType, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel20)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDepartureLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel19)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDurationHour, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDestinationLocation, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel22)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDepartureRegion, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel25)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblDestinationRegion, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblTotalStops, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(jPanel3Layout.createSequentialGroup()
                                    .addComponent(jLabel27)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                    .addComponent(lblAvailableCabins, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel29)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblMaxPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel28)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblStartingPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel3Layout.createSequentialGroup()
                                        .addComponent(jLabel30)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblMinBaggagekg, javax.swing.GroupLayout.PREFERRED_SIZE, 561, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(13, 13, 13)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblShipName)
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblShipModel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblProductionYear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(lblPassangerCapacity))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(lblAvailableCabins))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(lblStartingPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29)
                    .addComponent(lblMaxPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30)
                    .addComponent(lblMinBaggagekg))
                .addGap(19, 19, 19)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(lblVoyageId))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel15)
                    .addComponent(lblVoyageType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(lblVoyageStatus))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(lblDepartureDate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(lblEstimatedArrival))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel19)
                    .addComponent(lblDurationHour))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(lblRouteName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(lblDepartureLocation))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(lblDeparturePortType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(lblDepartureRegion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(lblDestinationLocation))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(lblDestinationPortType))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(lblDestinationRegion))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(lblTotalStops))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(cBoxCabinType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(cBoxAgency, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(cBoxPassangerType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel12)
                    .addComponent(cBoxTicketType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(90, 90, 90)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(lblPrice)
                    .addComponent(jButton1))
                .addGap(212, 212, 212))
        );

        jScrollPane1.setViewportView(jPanel3);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1000, 790));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        // TODO add your handling code here:
        MainScreen screen = new MainScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnTicketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTicketActionPerformed
        // TODO add your handling code here:
        TicketScreen screen = new TicketScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnTicketActionPerformed

    private void btnCartActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCartActionPerformed
        // TODO add your handling code here:
        CartScreen screen = new CartScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnCartActionPerformed

    private void btnProfileActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfileActionPerformed
        // TODO add your handling code here:
        RegisterScreen screen = new RegisterScreen("Profile", "Main");
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnProfileActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        // TODO add your handling code here:
        LoginScreen screen = new LoginScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try {
            if (MainScreen.currentUserId <= 0) {
                JOptionPane.showMessageDialog(this, "Please log in first!");
                return;
            }
            if (currentVoyageId <= 0) {
                JOptionPane.showMessageDialog(this, "No voyage selected!");
                return;
            }

            String cabinName = cBoxCabinType.getSelectedItem() != null ? cBoxCabinType.getSelectedItem().toString() : null;
            String agencyName = cBoxAgency.getSelectedItem() != null ? cBoxAgency.getSelectedItem().toString() : null;
            String paxName = cBoxPassangerType.getSelectedItem() != null ? cBoxPassangerType.getSelectedItem().toString() : null;
            String ticketName = cBoxTicketType.getSelectedItem() != null ? cBoxTicketType.getSelectedItem().toString() : null;

            if (cabinName == null || cabinName.isEmpty() || agencyName == null || agencyName.isEmpty()
                    || paxName == null || paxName.isEmpty() || ticketName == null || ticketName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select cabin type, agency, passenger type and ticket type!");
                return;
            }

            CabinType cabinType = findByName(new CabinTypeFunctions().getAllCabinType(), cabinName, CabinType::getTypeName);
            TicketType ticketType = findByName(new TicketTypeFunctions().getAllTicketType(), ticketName, TicketType::getTypeName);
            PassengerType paxType = findByName(new PassengerTypeFunctions().getAllPassengerType(), paxName, PassengerType::getTypeName);
            Agency agency = findByName(new AgencyFunctions().getAllAgency(), agencyName, Agency::getAgencyName);

            if (cabinType == null || ticketType == null || paxType == null || agency == null) {
                JOptionPane.showMessageDialog(this, "Invalid selection!");
                return;
            }

            java.util.Set<Integer> occupiedCabins = new java.util.HashSet<>();
            try {
                for (Ticket t : new TicketFunctions().getAllTicket()) {
                    if (t.isActive() && t.getVoyageId() != null && t.getVoyageId() == currentVoyageId
                            && t.getCabinId() != null) {
                        occupiedCabins.add(t.getCabinId());
                    }
                }
                for (CartItem item : new CartItemFunctions().getAllCartItem()) {
                    if (item.isActive() && item.getVoyageId() == currentVoyageId) {
                        occupiedCabins.add(item.getCabinId());
                    }
                }
            } catch (Exception ex) {
                logger.log(java.util.logging.Level.WARNING, null, ex);
            }

            Cabin cabin = null;
            for (Cabin c : new CabinFunctions().getAllCabin()) {
                if (c.isActive() && c.getShipId() != null && c.getShipId() == currentShipId
                        && c.getCabinTypeId() != null && c.getCabinTypeId() == cabinType.getCabinTypeId()
                        && !occupiedCabins.contains(c.getCabinId())) {
                    cabin = c;
                    break;
                }
            }
            if (cabin == null) {
                JOptionPane.showMessageDialog(this, "No available cabin of this type on this ship!");
                return;
            }

            java.math.BigDecimal unitPrice = computePrice(cabinType, ticketType, paxType);
            if (unitPrice == null) {
                JOptionPane.showMessageDialog(this, "Could not calculate price!");
                return;
            }

            classes.Cart cart = findActiveCart(MainScreen.currentUserId);
            if (cart == null) {
                cart = new classes.Cart();
                cart.setPassengerId(MainScreen.currentUserId);
                cart.setStatus("Active");
                cart.setIsActive(true);
                new functions.CartFunctions().addCart(cart);
                cart = findActiveCart(MainScreen.currentUserId);
                if (cart == null) {
                    JOptionPane.showMessageDialog(this, "Could not create cart!");
                    return;
                }
            }

            int cartId = cart.getCartId();
            for (classes.CartItem item : new functions.CartItemFunctions().getAllCartItem()) {
                if (item.isActive() && item.getCartId() == cartId
                        && item.getVoyageId() == currentVoyageId && item.getCabinId() == cabin.getCabinId()
                        && item.getTicketTypeId() == ticketType.getTicketTypeId()) {
                    JOptionPane.showMessageDialog(this, "This ticket is already in your cart!");
                    return;
                }
            }

            classes.CartItem cartItem = new classes.CartItem();
            cartItem.setCartId(cartId);
            cartItem.setVoyageId(currentVoyageId);
            cartItem.setCabinId(cabin.getCabinId());
            cartItem.setTicketTypeId(ticketType.getTicketTypeId());
            cartItem.setUnitPrice(unitPrice);
            cartItem.setIsActive(true);
            new functions.CartItemFunctions().addCartItem(cartItem);

            JOptionPane.showMessageDialog(this, "Added to cart! Price: " + unitPrice.toPlainString());

            cBoxCabinType.setSelectedIndex(0);
            cBoxAgency.setSelectedIndex(0);
            cBoxPassangerType.setSelectedIndex(0);
            cBoxTicketType.setSelectedIndex(0);
            lblPrice.setText("");
            loadVoyageDetails(currentVoyageId);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Could not add to cart: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private classes.Cart findActiveCart(int passengerId) {
        try {
            for (classes.Cart cart : new functions.CartFunctions().getAllCart()) {
                if (cart.isActive() && "Active".equalsIgnoreCase(cart.getStatus())
                        && cart.getPassengerId() == passengerId) {
                    return cart;
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private java.math.BigDecimal computePrice(CabinType cabin, TicketType ticket, PassengerType pax) {
        if (cabin.getBasePrice() == null || ticket.getPriceMultiplier() == null || pax.getDiscountRate() == null) {
            return null;
        }
        return cabin.getBasePrice()
                .multiply(ticket.getPriceMultiplier())
                .multiply(BigDecimal.ONE.subtract(pax.getDiscountRate().divide(BigDecimal.valueOf(100))))
                .setScale(2, RoundingMode.HALF_UP);
    }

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
        java.awt.EventQueue.invokeLater(() -> new VoyageScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCart;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnTicket;
    private javax.swing.JComboBox<String> cBoxAgency;
    private javax.swing.JComboBox<String> cBoxCabinType;
    private javax.swing.JComboBox<String> cBoxPassangerType;
    private javax.swing.JComboBox<String> cBoxTicketType;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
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
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblAvailableCabins;
    private javax.swing.JLabel lblDepartureDate;
    private javax.swing.JLabel lblDepartureLocation;
    private javax.swing.JLabel lblDeparturePortType;
    private javax.swing.JLabel lblDepartureRegion;
    private javax.swing.JLabel lblDestinationLocation;
    private javax.swing.JLabel lblDestinationPortType;
    private javax.swing.JLabel lblDestinationRegion;
    private javax.swing.JLabel lblDurationHour;
    private javax.swing.JLabel lblEstimatedArrival;
    private javax.swing.JLabel lblMaxPrice;
    private javax.swing.JLabel lblMinBaggagekg;
    private javax.swing.JLabel lblPassangerCapacity;
    private javax.swing.JLabel lblPrice;
    private javax.swing.JLabel lblProductionYear;
    private javax.swing.JLabel lblRouteName;
    private javax.swing.JLabel lblShipModel;
    private javax.swing.JLabel lblShipName;
    private javax.swing.JLabel lblStartingPrice;
    private javax.swing.JLabel lblTotalStops;
    private javax.swing.JLabel lblVoyageId;
    private javax.swing.JLabel lblVoyageStatus;
    private javax.swing.JLabel lblVoyageType;
    private javax.swing.JTextArea txtAreaDescription;
    // End of variables declaration//GEN-END:variables
}
