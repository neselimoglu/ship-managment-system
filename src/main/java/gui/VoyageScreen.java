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
    private Ticket viewTicket = null;
    private final java.util.Map<String, Cabin> cabinByDoor = new java.util.HashMap<>();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VoyageScreen.class.getName());

    /**
     * Creates new form VoyageScreen
     */
    public VoyageScreen() {
        this(-1);
    }

    public VoyageScreen(int voyageId) {
        this(voyageId, null);
    }

    public VoyageScreen(int voyageId, Ticket ticket) {
        this.viewTicket = ticket;
        initComponents();
        
        this.setLocationRelativeTo(null);
        
        txtAreaDescription.setEditable(false);
        
        cBoxCabinType.setSelectedIndex(-1);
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
        
        cBoxCabinType.addItem("");
        cBoxPassangerType.addItem("");
        cBoxTicketType.addItem("");

        loadBookingCombos();
        cBoxCabinType.addActionListener(e -> updatePrice());
        cBoxPassangerType.addActionListener(e -> updatePrice());
        cBoxTicketType.addActionListener(e -> updatePrice());

        if (voyageId > 0) {
            loadVoyageDetails(voyageId);
        }
        if (viewTicket != null) {
            applyViewMode();
        }
    }

    private void applyViewMode() {
        jLabel17.setVisible(false);
        cBoxCabinType.setVisible(false);
        jLabel11.setVisible(false);
        cBoxPassangerType.setVisible(false);
        jLabel12.setVisible(false);
        cBoxTicketType.setVisible(false);
        labelBedCount.setVisible(false);
        labelBaggage.setVisible(false);
        jLabel13.setVisible(false);
        lblPrice.setVisible(false);
        jButton1.setVisible(false);

        btnCabinNumber.removeAllItems();
        Cabin booked = viewTicket.getCabinId() != null
                ? new CabinFunctions().getCabinById(viewTicket.getCabinId()) : null;
        if (booked != null) {
            btnCabinNumber.addItem(booked.getDoorNumber());
            btnCabinNumber.setSelectedIndex(0);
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
            String location = "";
            if (port != null) {
                Country country = port.getCountryId() != null ? new CountryFunctions().getCountryById(port.getCountryId()) : null;
                if (country != null && country.getCountryName() != null) {
                    location = " — " + country.getCountryName();
                }
            }
            itinerary.append(order++).append(". ").append(portName).append(location).append("\n");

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
        List<Cabin> shipCabins = new ArrayList<>();
        for (Cabin cabin : new CabinFunctions().getAllCabin()) {
            if (cabin.isActive() && cabin.getShipId() != null && cabin.getShipId() == shipId) {
                cabinCount++;
                shipCabins.add(cabin);
                if (cabin.getCabinTypeId() != null) cabinTypeIds.add(cabin.getCabinTypeId());
            }
        }
        java.util.Set<Integer> occupied = occupiedCabinIds();
        int availableCount = 0;
        for (Cabin c : shipCabins) {
            if (!occupied.contains(c.getCabinId())) availableCount++;
        }
        lblAvailableCabins.setText(String.valueOf(availableCount));

        cBoxCabinType.removeAllItems();
        cBoxCabinType.addItem("");
        if (viewTicket == null) {
            java.util.Set<Integer> typeIds = new java.util.LinkedHashSet<>(cabinTypeIds);
            for (int ctId : typeIds) {
                CabinType ct = new CabinTypeFunctions().getCabinTypeById(ctId);
                if (ct == null || !ct.isActive()) continue;
                boolean hasAvailable = false;
                for (Cabin c : shipCabins) {
                    if (c.getCabinTypeId() != null && c.getCabinTypeId().intValue() == ctId
                            && !occupied.contains(c.getCabinId())) {
                        hasAvailable = true;
                        break;
                    }
                }
                if (hasAvailable) cBoxCabinType.addItem(ct.getTypeName());
            }
        }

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

            labelBedCount.setText(bedCountForCabinType(cabin));
            labelBaggage.setText(ticket != null && ticket.getBaggageAllowanceKg() > 0
                    ? "Baggage: " + ticket.getBaggageAllowanceKg() + " kg" : "Baggage: -");

            if (viewTicket == null) {
                refreshCabinNumberCombo(cabin);
            }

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

    private java.util.Set<Integer> occupiedCabinIds() {
        java.util.Set<Integer> occupied = new java.util.HashSet<>();
        java.util.Set<Integer> activeCartIds = new java.util.HashSet<>();
        try {
            for (Cart cart : new CartFunctions().getAllCart()) {
                if (cart.isActive() && "Active".equalsIgnoreCase(cart.getStatus())) {
                    activeCartIds.add(cart.getCartId());
                }
            }
            for (Ticket t : new TicketFunctions().getAllTicket()) {
                if (t.isActive() && t.getVoyageId() != null && t.getVoyageId() == currentVoyageId
                        && t.getCabinId() != null
                        && !"Cancelled".equalsIgnoreCase(t.getStatus())) {
                    occupied.add(t.getCabinId());
                }
            }
            for (CartItem item : new CartItemFunctions().getAllCartItem()) {
                if (item.isActive() && activeCartIds.contains(item.getCartId())
                        && item.getVoyageId() == currentVoyageId) {
                    occupied.add(item.getCabinId());
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.WARNING, null, ex);
        }
        return occupied;
    }

    private void refreshCabinNumberCombo(CabinType cabinType) {
        cabinByDoor.clear();
        btnCabinNumber.removeAllItems();
        if (cabinType == null || cabinType.getCabinTypeId() == null || currentShipId <= 0) {
            btnCabinNumber.addItem("");
            return;
        }
        java.util.Set<Integer> occupied = occupiedCabinIds();
        try {
            for (Cabin c : new CabinFunctions().getAllCabin()) {
                if (c.isActive() && c.getShipId() != null && c.getShipId() == currentShipId
                        && c.getCabinTypeId() != null
                        && c.getCabinTypeId().intValue() == cabinType.getCabinTypeId().intValue()
                        && c.getDoorNumber() != null && !occupied.contains(c.getCabinId())) {
                    cabinByDoor.put(c.getDoorNumber(), c);
                    btnCabinNumber.addItem(c.getDoorNumber());
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.WARNING, null, e);
        }
        if (btnCabinNumber.getItemCount() == 0) {
            btnCabinNumber.addItem("");
        }
    }

    private String bedCountForCabinType(CabinType cabinType) {
        if (cabinType == null || cabinType.getCabinTypeId() == null) return "Bed Count : -";
        try {
            for (Cabin c : new CabinFunctions().getAllCabin()) {
                if (c.isActive() && c.getCabinTypeId() != null
                        && c.getCabinTypeId().intValue() == cabinType.getCabinTypeId().intValue()
                        && (currentShipId <= 0 || (c.getShipId() != null && c.getShipId() == currentShipId))) {
                    return "Bed Count : " + (c.getBedCount() != null ? c.getBedCount() : "-");
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.WARNING, null, e);
        }
        return "Bed Count : -";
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
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        cBoxCabinType = new javax.swing.JComboBox<>();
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
        jLabel17 = new javax.swing.JLabel();
        labelBaggage = new javax.swing.JLabel();
        btnCabinNumber = new javax.swing.JComboBox<>();
        labelBedCount = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1200, 700));
        setMinimumSize(new java.awt.Dimension(1200, 700));
        setSize(new java.awt.Dimension(1200, 700));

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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 276, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(33, 33, 33)
                .addComponent(btnLogout)
                .addGap(48, 48, 48))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 700));

        jPanel3.setBackground(new java.awt.Color(51, 51, 51));
        jPanel3.setMinimumSize(new java.awt.Dimension(1003, 2300));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 2600));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblShipName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblShipName.setForeground(new java.awt.Color(255, 255, 255));
        lblShipName.setText("jLabel1");
        jPanel3.add(lblShipName, new org.netbeans.lib.awtextra.AbsoluteConstraints(127, 13, 870, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Ship Name :");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 13, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Ship Model :");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 41, -1, -1));

        lblShipModel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblShipModel.setForeground(new java.awt.Color(255, 255, 255));
        lblShipModel.setText("jLabel3");
        jPanel3.add(lblShipModel, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 41, 867, -1));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Production Year :");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 69, -1, -1));

        lblProductionYear.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblProductionYear.setForeground(new java.awt.Color(255, 255, 255));
        lblProductionYear.setText("jLabel4");
        jPanel3.add(lblProductionYear, new org.netbeans.lib.awtextra.AbsoluteConstraints(171, 69, 826, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Passanger Capacity :");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 97, -1, -1));

        lblPassangerCapacity.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPassangerCapacity.setForeground(new java.awt.Color(255, 255, 255));
        lblPassangerCapacity.setText("jLabel4");
        jPanel3.add(lblPassangerCapacity, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 97, 797, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Departure Date :");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 334, -1, -1));

        lblDepartureDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureDate.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureDate.setText("jLabel4");
        jPanel3.add(lblDepartureDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(166, 334, 831, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Estimated Arrival :");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 362, -1, -1));

        lblEstimatedArrival.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblEstimatedArrival.setForeground(new java.awt.Color(255, 255, 255));
        lblEstimatedArrival.setText("jLabel7");
        jPanel3.add(lblEstimatedArrival, new org.netbeans.lib.awtextra.AbsoluteConstraints(181, 362, 822, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Route Name :");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 418, -1, -1));

        lblRouteName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblRouteName.setForeground(new java.awt.Color(255, 255, 255));
        lblRouteName.setText("jLabel7");
        jPanel3.add(lblRouteName, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 418, 857, -1));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Description :");
        jPanel3.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 680, -1, -1));

        txtAreaDescription.setColumns(20);
        txtAreaDescription.setLineWrap(true);
        txtAreaDescription.setRows(5);
        txtAreaDescription.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtAreaDescription);

        jPanel3.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 680, 865, 127));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Cabin Number :");
        jPanel3.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 910, 180, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Passanger Type :");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 850, -1, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Ticket Type :");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 880, 146, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Price :");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 980, -1, -1));

        lblPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblPrice.setForeground(new java.awt.Color(102, 255, 102));
        lblPrice.setText("Price :");
        jPanel3.add(lblPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 980, -1, -1));

        jButton1.setBackground(new java.awt.Color(0, 153, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Buy");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 970, 175, -1));

        cBoxCabinType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxCabinType.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(cBoxCabinType, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 820, 289, -1));

        cBoxPassangerType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxPassangerType.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(cBoxPassangerType, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 850, 289, -1));

        cBoxTicketType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxTicketType.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(cBoxTicketType, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 880, 289, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Voyage Id :");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 250, -1, -1));

        lblVoyageId.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageId.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageId.setText("jLabel7");
        jPanel3.add(lblVoyageId, new org.netbeans.lib.awtextra.AbsoluteConstraints(119, 250, 878, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(255, 255, 255));
        jLabel15.setText("Voyage Type :");
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 278, -1, -1));

        lblVoyageType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageType.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageType.setText("jLabel7");
        jPanel3.add(lblVoyageType, new org.netbeans.lib.awtextra.AbsoluteConstraints(144, 278, 561, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Voyage Status :");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 306, -1, -1));

        lblVoyageStatus.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblVoyageStatus.setForeground(new java.awt.Color(255, 255, 255));
        lblVoyageStatus.setText("jLabel7");
        jPanel3.add(lblVoyageStatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(157, 306, 561, -1));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Duration Hour :");
        jPanel3.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 390, -1, -1));

        lblDurationHour.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDurationHour.setForeground(new java.awt.Color(255, 255, 255));
        lblDurationHour.setText("jLabel7");
        jPanel3.add(lblDurationHour, new org.netbeans.lib.awtextra.AbsoluteConstraints(157, 390, 561, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Departure Location :");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 446, -1, -1));

        lblDepartureLocation.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureLocation.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureLocation.setText("jLabel7");
        jPanel3.add(lblDepartureLocation, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 446, 561, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Departure Port Type :");
        jPanel3.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 474, -1, -1));

        lblDeparturePortType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDeparturePortType.setForeground(new java.awt.Color(255, 255, 255));
        lblDeparturePortType.setText("jLabel7");
        jPanel3.add(lblDeparturePortType, new org.netbeans.lib.awtextra.AbsoluteConstraints(208, 474, 561, -1));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("Departure Region :");
        jPanel3.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 502, -1, -1));

        lblDepartureRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDepartureRegion.setForeground(new java.awt.Color(255, 255, 255));
        lblDepartureRegion.setText("jLabel7");
        jPanel3.add(lblDepartureRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(185, 502, 561, -1));

        lblDestinationLocation.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationLocation.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationLocation.setText("jLabel7");
        jPanel3.add(lblDestinationLocation, new org.netbeans.lib.awtextra.AbsoluteConstraints(213, 530, 561, -1));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Destination Location :");
        jPanel3.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 530, -1, -1));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Destination Port Type :");
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 558, -1, -1));

        lblDestinationPortType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationPortType.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationPortType.setText("jLabel7");
        jPanel3.add(lblDestinationPortType, new org.netbeans.lib.awtextra.AbsoluteConstraints(221, 558, 561, -1));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Destination Region :");
        jPanel3.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 586, -1, -1));

        lblDestinationRegion.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblDestinationRegion.setForeground(new java.awt.Color(255, 255, 255));
        lblDestinationRegion.setText("jLabel7");
        jPanel3.add(lblDestinationRegion, new org.netbeans.lib.awtextra.AbsoluteConstraints(198, 586, 561, -1));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Total Stops :");
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 614, -1, -1));

        lblTotalStops.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblTotalStops.setForeground(new java.awt.Color(255, 255, 255));
        lblTotalStops.setText("jLabel7");
        jPanel3.add(lblTotalStops, new org.netbeans.lib.awtextra.AbsoluteConstraints(132, 614, 561, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Available Cabins :");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(16, 125, -1, -1));

        lblAvailableCabins.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblAvailableCabins.setForeground(new java.awt.Color(255, 255, 255));
        lblAvailableCabins.setText("jLabel7");
        jPanel3.add(lblAvailableCabins, new org.netbeans.lib.awtextra.AbsoluteConstraints(175, 125, 561, -1));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(255, 255, 255));
        jLabel28.setText("Starting Price :");
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 153, -1, -1));

        lblStartingPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblStartingPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblStartingPrice.setText("jLabel7");
        jPanel3.add(lblStartingPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(151, 153, 561, -1));

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(255, 255, 255));
        jLabel29.setText("Max Price :");
        jPanel3.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 181, -1, -1));

        lblMaxPrice.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        lblMaxPrice.setForeground(new java.awt.Color(255, 255, 255));
        lblMaxPrice.setText("jLabel7");
        jPanel3.add(lblMaxPrice, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 181, 561, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(255, 255, 255));
        jLabel17.setText("Cabin Type :");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 822, 146, 20));

        labelBaggage.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelBaggage.setForeground(new java.awt.Color(255, 255, 255));
        labelBaggage.setText("Baggage: ");
        jPanel3.add(labelBaggage, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 880, 180, -1));

        btnCabinNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCabinNumber.setForeground(new java.awt.Color(255, 255, 255));
        jPanel3.add(btnCabinNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 910, 289, -1));

        labelBedCount.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelBedCount.setForeground(new java.awt.Color(255, 255, 255));
        labelBedCount.setText("Bed Count :");
        jPanel3.add(labelBedCount, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 820, 180, -1));

        jScrollPane1.setViewportView(jPanel3);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1000, 1240));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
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
            String paxName = cBoxPassangerType.getSelectedItem() != null ? cBoxPassangerType.getSelectedItem().toString() : null;
            String ticketName = cBoxTicketType.getSelectedItem() != null ? cBoxTicketType.getSelectedItem().toString() : null;

            if (cabinName == null || cabinName.isEmpty()
                    || paxName == null || paxName.isEmpty() || ticketName == null || ticketName.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please select cabin type, passenger type and ticket type!");
                return;
            }

            CabinType cabinType = findByName(new CabinTypeFunctions().getAllCabinType(), cabinName, CabinType::getTypeName);
            TicketType ticketType = findByName(new TicketTypeFunctions().getAllTicketType(), ticketName, TicketType::getTypeName);
            PassengerType paxType = findByName(new PassengerTypeFunctions().getAllPassengerType(), paxName, PassengerType::getTypeName);
            if (cabinType == null || cabinType.getCabinTypeId() == null || ticketType == null || ticketType.getTicketTypeId() == null
                    || paxType == null) {
                JOptionPane.showMessageDialog(this, "Invalid selection!");
                return;
            }

            VoyageTicketQuota quota = new VoyageTicketQuotaFunctions()
                    .getQuotaByVoyageAndTicketType(currentVoyageId, ticketType.getTicketTypeId());
            if (quota == null) {
                JOptionPane.showMessageDialog(this, "This ticket type is not available for this voyage!");
                return;
            }
            int quotaUsed = 0;
            java.util.Set<Integer> activeCartIds = new java.util.HashSet<>();
            for (Cart cart : new CartFunctions().getAllCart()) {
                if (cart.isActive() && "Active".equalsIgnoreCase(cart.getStatus())) {
                    activeCartIds.add(cart.getCartId());
                }
            }
            for (Ticket t : new TicketFunctions().getAllTicket()) {
                if (t.isActive() && t.getVoyageId() != null && t.getVoyageId() == currentVoyageId
                        && t.getTicketTypeId() != null
                        && t.getTicketTypeId().intValue() == ticketType.getTicketTypeId().intValue()
                        && !"Cancelled".equalsIgnoreCase(t.getStatus())) {
                    quotaUsed++;
                }
            }
            for (CartItem item : new CartItemFunctions().getAllCartItem()) {
                if (item.isActive() && activeCartIds.contains(item.getCartId())
                        && item.getVoyageId() == currentVoyageId
                        && item.getTicketTypeId() == ticketType.getTicketTypeId().intValue()) {
                    quotaUsed++;
                }
            }
            if (quotaUsed >= quota.getMaxQuantity()) {
                JOptionPane.showMessageDialog(this, "No quota left for this ticket type!");
                return;
            }

            java.util.Set<Integer> occupiedCabins = occupiedCabinIds();

            Cabin cabin = null;
            Object selectedDoor = btnCabinNumber.getSelectedItem();
            if (selectedDoor != null && !selectedDoor.toString().isEmpty()) {
                cabin = cabinByDoor.get(selectedDoor.toString());
                if (cabin == null || occupiedCabins.contains(cabin.getCabinId())) {
                    JOptionPane.showMessageDialog(this, "Selected cabin is no longer available!");
                    refreshCabinNumberCombo(cabinType);
                    return;
                }
            } else {
                for (Cabin c : new CabinFunctions().getAllCabin()) {
                    if (c.isActive() && c.getShipId() != null && c.getShipId() == currentShipId
                            && c.getCabinTypeId() != null && c.getCabinTypeId().intValue() == cabinType.getCabinTypeId().intValue()
                            && !occupiedCabins.contains(c.getCabinId())) {
                        cabin = c;
                        break;
                    }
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
    private javax.swing.JComboBox<String> btnCabinNumber;
    private javax.swing.JButton btnCart;
    private javax.swing.JButton btnHome;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProfile;
    private javax.swing.JButton btnTicket;
    private javax.swing.JComboBox<String> cBoxCabinType;
    private javax.swing.JComboBox<String> cBoxPassangerType;
    private javax.swing.JComboBox<String> cBoxTicketType;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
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
    private javax.swing.JLabel labelBaggage;
    private javax.swing.JLabel labelBedCount;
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
