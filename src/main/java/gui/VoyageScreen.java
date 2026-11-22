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
        Cabin booked = null;
        try {
            booked = viewTicket.getCabinId() != null
                    ? new CabinFunctions().getCabinById(viewTicket.getCabinId()) : null;
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        if (booked != null) {
            btnCabinNumber.addItem(booked.getDoorNumber());
            btnCabinNumber.setSelectedIndex(0);
        }
    }

    private void loadVoyageDetails(int voyageId) {
        try {
            Object[] d = database.selectAllMethodsCRUD.getVoyageDetails(voyageId);
            if (d == null) {
                JOptionPane.showMessageDialog(this, "Voyage not found!");
                return;
            }
            currentVoyageId = voyageId;
            currentShipId = ((Number) d[23]).intValue();
            int routeId = ((Number) d[22]).intValue();

            lblVoyageId.setText(String.valueOf(d[0]));
            lblVoyageStatus.setText(str(d[2]));
            lblVoyageType.setText(str(d[1]));
            lblDepartureDate.setText(str(d[3]));
            lblEstimatedArrival.setText(str(d[4]));
            lblDurationHour.setText(d[5] != null ? d[5] + " h" : "-");
            lblRouteName.setText(str(d[6]));
            lblShipName.setText(str(d[14]));
            lblShipModel.setText(str(d[15]));
            lblProductionYear.setText(d[16] != null ? d[16].toString() : "-");
            lblPassangerCapacity.setText(d[17] != null ? d[17].toString() : "-");
            lblAvailableCabins.setText(d[18] != null ? d[18].toString() : "-");
            lblStartingPrice.setText(d[19] != null ? d[19].toString() : "-");
            lblMaxPrice.setText(d[20] != null ? d[20].toString() : "-");

            loadRouteStops(routeId);
            loadCabinAndPriceInfo(currentShipId, voyageId);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading voyage details: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private String str(Object o) {
        return o != null ? o.toString() : "-";
    }

    private void loadRouteStops(int routeId) {
        try {
            List<Object[]> stops = database.selectAllMethodsCRUD.getRouteItinerary(routeId);

            lblTotalStops.setText(String.valueOf(stops.size()));

            StringBuilder itinerary = new StringBuilder();
            int order = 1;
            for (Object[] row : stops) {
                String portName = row[2] != null ? row[2].toString() : "Unknown Port";
                String city = row[3] != null ? row[3].toString() : null;
                String countryName = row[4] != null ? row[4].toString() : null;
                String location = "";
                if (city != null && !city.isEmpty()) {
                    location = " — " + city + (countryName != null ? ", " + countryName : "");
                } else if (countryName != null) {
                    location = " — " + countryName;
                }
                itinerary.append(order++).append(". ").append(portName).append(location).append("\n");

                if (order == 2) {
                    fillPortLabels(row, true);
                }
                if (order == stops.size() + 1) {
                    fillPortLabels(row, false);
                }
            }
            txtAreaDescription.setText(itinerary.length() > 0 ? itinerary.toString() : "No stops defined for this route.");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading route stops: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void fillPortLabels(Object[] row, boolean departure) {
        javax.swing.JLabel loc = departure ? lblDepartureLocation : lblDestinationLocation;
        javax.swing.JLabel type = departure ? lblDeparturePortType : lblDestinationPortType;
        javax.swing.JLabel region = departure ? lblDepartureRegion : lblDestinationRegion;

        String portName = row[2] != null ? row[2].toString() : "-";
        String city = row[3] != null ? row[3].toString() : null;
        String countryName = row[4] != null ? row[4].toString() : null;
        String regionName = row[5] != null ? row[5].toString() : null;

        loc.setText(portName + (city != null && !city.isEmpty() ? " — " + city : ""));
        type.setText(row[6] != null ? row[6].toString() : "-");
        region.setText(regionName != null ? regionName : (countryName != null ? countryName : "-"));
    }

    private void loadCabinAndPriceInfo(int shipId, int voyageId) {
        try {
        loadCabinAndPriceInfoInternal(shipId, voyageId);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading cabin and price info: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private void loadCabinAndPriceInfoInternal(int shipId, int voyageId) throws java.sql.SQLException {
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
        jPanel4 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        lblAvailableCabins = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        lblStartingPrice = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        lblMaxPrice = new javax.swing.JLabel();
        lblShipName = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lblShipModel = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblProductionYear = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblPassangerCapacity = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblDepartureDate = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblVoyageStatus = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        lblDurationHour = new javax.swing.JLabel();
        lblEstimatedArrival = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblRouteName = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        lblVoyageId = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        lblVoyageType = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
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
        jLabel30 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtAreaDescription = new javax.swing.JTextArea();
        jPanel7 = new javax.swing.JPanel();
        cBoxTicketType = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        labelBaggage = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnCabinNumber = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        labelBedCount = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        lblPrice = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        cBoxCabinType = new javax.swing.JComboBox<>();
        cBoxPassangerType = new javax.swing.JComboBox<>();
        jLabel31 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setSize(new java.awt.Dimension(1200, 700));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setMaximumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setMinimumSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setMaximumSize(new java.awt.Dimension(200, 700));
        jPanel2.setMinimumSize(new java.awt.Dimension(200, 700));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnLogout.setBackground(new java.awt.Color(165, 42, 52));
        btnLogout.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnLogout.setForeground(new java.awt.Color(255, 255, 255));
        btnLogout.setText("🚪 Logout");
        btnLogout.addActionListener(this::btnLogoutActionPerformed);

        btnProfile.setBackground(new java.awt.Color(19, 41, 61));
        btnProfile.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnProfile.setForeground(new java.awt.Color(255, 255, 255));
        btnProfile.setText("👤 Profile");
        btnProfile.addActionListener(this::btnProfileActionPerformed);

        btnHome.setBackground(new java.awt.Color(0, 100, 148));
        btnHome.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 255, 255));
        btnHome.setText("🏠 Home");
        btnHome.addActionListener(this::btnHomeActionPerformed);

        btnTicket.setBackground(new java.awt.Color(0, 100, 148));
        btnTicket.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnTicket.setForeground(new java.awt.Color(255, 255, 255));
        btnTicket.setText("🎟 Tickets");
        btnTicket.addActionListener(this::btnTicketActionPerformed);

        btnCart.setBackground(new java.awt.Color(0, 100, 148));
        btnCart.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnCart.setForeground(new java.awt.Color(255, 255, 255));
        btnCart.setText("🛒 Cart");
        btnCart.addActionListener(this::btnCartActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnHome, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnTicket, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnCart, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnProfile, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(41, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(btnHome)
                .addGap(18, 18, 18)
                .addComponent(btnTicket)
                .addGap(18, 18, 18)
                .addComponent(btnCart)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 445, Short.MAX_VALUE)
                .addComponent(btnProfile)
                .addGap(18, 18, 18)
                .addComponent(btnLogout)
                .addGap(27, 27, 27))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 200, 710));

        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setMinimumSize(new java.awt.Dimension(1003, 2300));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 1440));

        jPanel4.setBackground(new java.awt.Color(218, 227, 233));
        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(36, 123, 160));
        jLabel27.setText("Available Cabins :");

        lblAvailableCabins.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblAvailableCabins.setForeground(new java.awt.Color(19, 41, 61));
        lblAvailableCabins.setText("jLabel7");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(36, 123, 160));
        jLabel28.setText("Starting Price :");

        lblStartingPrice.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblStartingPrice.setForeground(new java.awt.Color(19, 41, 61));
        lblStartingPrice.setText("jLabel7");

        jLabel29.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel29.setForeground(new java.awt.Color(36, 123, 160));
        jLabel29.setText("Max Price :");

        lblMaxPrice.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblMaxPrice.setForeground(new java.awt.Color(19, 41, 61));
        lblMaxPrice.setText("jLabel7");

        lblShipName.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblShipName.setForeground(new java.awt.Color(19, 41, 61));
        lblShipName.setText("jLabel1");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(36, 123, 160));
        jLabel1.setText("Ship Name :");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(36, 123, 160));
        jLabel2.setText("Ship Model :");

        lblShipModel.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblShipModel.setForeground(new java.awt.Color(19, 41, 61));
        lblShipModel.setText("jLabel3");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(36, 123, 160));
        jLabel3.setText("Production Year :");

        lblProductionYear.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblProductionYear.setForeground(new java.awt.Color(19, 41, 61));
        lblProductionYear.setText("jLabel4");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(36, 123, 160));
        jLabel5.setText("Passanger Capacity :");

        lblPassangerCapacity.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPassangerCapacity.setForeground(new java.awt.Color(19, 41, 61));
        lblPassangerCapacity.setText("jLabel4");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(19, 41, 61));
        jLabel10.setText("Ship");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel1)
                            .addComponent(jLabel3)
                            .addComponent(jLabel5)
                            .addComponent(jLabel27)
                            .addComponent(jLabel28)
                            .addComponent(jLabel29))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 2, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblAvailableCabins, javax.swing.GroupLayout.PREFERRED_SIZE, 671, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createSequentialGroup()
                                .addGap(4, 4, 4)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lblShipName, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblShipModel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblProductionYear, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lblPassangerCapacity, javax.swing.GroupLayout.PREFERRED_SIZE, 669, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(lblMaxPrice, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lblStartingPrice, javax.swing.GroupLayout.PREFERRED_SIZE, 673, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(61, 61, 61))))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(lblShipName))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(lblShipModel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(lblProductionYear))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(lblPassangerCapacity))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel27)
                    .addComponent(lblAvailableCabins))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel28)
                    .addComponent(lblStartingPrice))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29)
                    .addComponent(lblMaxPrice))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(218, 227, 233));
        jPanel5.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));

        lblDepartureDate.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDepartureDate.setForeground(new java.awt.Color(19, 41, 61));
        lblDepartureDate.setText("jLabel4");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(36, 123, 160));
        jLabel4.setText("Estimated Arrival :");

        lblVoyageStatus.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblVoyageStatus.setForeground(new java.awt.Color(19, 41, 61));
        lblVoyageStatus.setText("jLabel7");

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(36, 123, 160));
        jLabel19.setText("Duration Hour :");

        lblDurationHour.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDurationHour.setForeground(new java.awt.Color(19, 41, 61));
        lblDurationHour.setText("jLabel7");

        lblEstimatedArrival.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblEstimatedArrival.setForeground(new java.awt.Color(19, 41, 61));
        lblEstimatedArrival.setText("jLabel7");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(36, 123, 160));
        jLabel7.setText("Route Name :");

        lblRouteName.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblRouteName.setForeground(new java.awt.Color(19, 41, 61));
        lblRouteName.setText("jLabel7");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(36, 123, 160));
        jLabel14.setText("Voyage Id :");

        lblVoyageId.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblVoyageId.setForeground(new java.awt.Color(19, 41, 61));
        lblVoyageId.setText("jLabel7");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(36, 123, 160));
        jLabel15.setText("Voyage Type :");

        lblVoyageType.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblVoyageType.setForeground(new java.awt.Color(19, 41, 61));
        lblVoyageType.setText("jLabel7");

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(36, 123, 160));
        jLabel16.setText("Voyage Status :");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(36, 123, 160));
        jLabel6.setText("Departure Date :");

        jLabel18.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel18.setForeground(new java.awt.Color(19, 41, 61));
        jLabel18.setText("Voyage");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel18)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel14)
                            .addComponent(jLabel15)
                            .addComponent(jLabel16)
                            .addComponent(jLabel7)
                            .addComponent(jLabel6)
                            .addComponent(jLabel4)
                            .addComponent(jLabel19))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblEstimatedArrival, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDepartureDate, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblRouteName, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblVoyageStatus, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblVoyageType, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblVoyageId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDurationHour, javax.swing.GroupLayout.PREFERRED_SIZE, 626, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(101, 101, 101))))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel15)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel16)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel6)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel19))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addComponent(lblVoyageId)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblVoyageType)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblVoyageStatus)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblRouteName)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblDepartureDate)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblEstimatedArrival)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lblDurationHour)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(218, 227, 233));
        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(36, 123, 160));
        jLabel20.setText("Departure Location :");

        lblDepartureLocation.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDepartureLocation.setForeground(new java.awt.Color(19, 41, 61));
        lblDepartureLocation.setText("jLabel7");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(36, 123, 160));
        jLabel21.setText("Departure Port Type :");

        lblDeparturePortType.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDeparturePortType.setForeground(new java.awt.Color(19, 41, 61));
        lblDeparturePortType.setText("jLabel7");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(36, 123, 160));
        jLabel22.setText("Departure Region :");

        lblDepartureRegion.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDepartureRegion.setForeground(new java.awt.Color(19, 41, 61));
        lblDepartureRegion.setText("jLabel7");

        lblDestinationLocation.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDestinationLocation.setForeground(new java.awt.Color(19, 41, 61));
        lblDestinationLocation.setText("jLabel7");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(36, 123, 160));
        jLabel23.setText("Destination Location :");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(36, 123, 160));
        jLabel24.setText("Destination Port Type :");

        lblDestinationPortType.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDestinationPortType.setForeground(new java.awt.Color(19, 41, 61));
        lblDestinationPortType.setText("jLabel7");

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(36, 123, 160));
        jLabel25.setText("Destination Region :");

        lblDestinationRegion.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblDestinationRegion.setForeground(new java.awt.Color(19, 41, 61));
        lblDestinationRegion.setText("jLabel7");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(36, 123, 160));
        jLabel26.setText("Total Stops :");

        lblTotalStops.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblTotalStops.setForeground(new java.awt.Color(19, 41, 61));
        lblTotalStops.setText("jLabel7");

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel30.setForeground(new java.awt.Color(19, 41, 61));
        jLabel30.setText("Port");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(36, 123, 160));
        jLabel8.setText("Description :");

        txtAreaDescription.setColumns(20);
        txtAreaDescription.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        txtAreaDescription.setForeground(new java.awt.Color(19, 41, 61));
        txtAreaDescription.setLineWrap(true);
        txtAreaDescription.setRows(5);
        txtAreaDescription.setWrapStyleWord(true);
        jScrollPane3.setViewportView(txtAreaDescription);

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel30)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20)
                            .addComponent(jLabel21)
                            .addComponent(jLabel22)
                            .addComponent(jLabel23)
                            .addComponent(jLabel24)
                            .addComponent(jLabel25)
                            .addComponent(jLabel26)
                            .addComponent(jLabel8))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(lblTotalStops, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDestinationRegion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDestinationPortType, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDestinationLocation, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDepartureRegion, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDeparturePortType, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lblDepartureLocation, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 688, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel30)
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel20)
                    .addComponent(lblDepartureLocation))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(lblDeparturePortType))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel22)
                    .addComponent(lblDepartureRegion))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel23)
                    .addComponent(lblDestinationLocation))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel24)
                    .addComponent(lblDestinationPortType))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel25)
                    .addComponent(lblDestinationRegion))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(lblTotalStops))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(218, 227, 233));
        jPanel7.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(135, 165, 188)));
        jPanel7.setPreferredSize(new java.awt.Dimension(961, 330));

        cBoxTicketType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxTicketType.setForeground(new java.awt.Color(255, 255, 255));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(36, 123, 160));
        jLabel17.setText("Cabin Type :");

        labelBaggage.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelBaggage.setForeground(new java.awt.Color(36, 123, 160));
        labelBaggage.setText("Baggage: ");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(36, 123, 160));
        jLabel9.setText("Cabin Number :");

        btnCabinNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        btnCabinNumber.setForeground(new java.awt.Color(255, 255, 255));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(36, 123, 160));
        jLabel11.setText("Passanger Type :");

        labelBedCount.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labelBedCount.setForeground(new java.awt.Color(36, 123, 160));
        labelBedCount.setText("Bed Count :");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(36, 123, 160));
        jLabel12.setText("Ticket Type :");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(36, 123, 160));
        jLabel13.setText("Price :");

        lblPrice.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        lblPrice.setForeground(new java.awt.Color(0, 100, 148));
        lblPrice.setText("Price :");

        jButton1.setBackground(new java.awt.Color(16, 145, 105));
        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("Add to Cart");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        cBoxCabinType.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        cBoxCabinType.setForeground(new java.awt.Color(255, 255, 255));

        cBoxPassangerType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxPassangerType.setForeground(new java.awt.Color(255, 255, 255));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 20)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(19, 41, 61));
        jLabel31.setText("Booking");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(14, 14, 14)
                        .addComponent(cBoxCabinType, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(21, 21, 21)
                        .addComponent(labelBedCount, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel31))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addComponent(jLabel11)
                                .addGap(324, 324, 324))
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(14, 14, 14)
                                        .addComponent(cBoxTicketType, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel7Layout.createSequentialGroup()
                                        .addGap(160, 160, 160)
                                        .addComponent(cBoxPassangerType, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(21, 21, 21)))
                        .addComponent(labelBaggage, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel7Layout.createSequentialGroup()
                                .addGap(160, 160, 160)
                                .addComponent(btnCabinNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel13)
                .addGap(24, 24, 24)
                .addComponent(lblPrice)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel31)
                .addGap(18, 18, 18)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(2, 2, 2)
                        .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(cBoxCabinType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelBedCount))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11)
                    .addComponent(cBoxPassangerType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(cBoxTicketType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelBaggage))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCabinNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13)
                    .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblPrice)
                        .addComponent(jButton1)))
                .addGap(111, 111, 111))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, 934, Short.MAX_VALUE))
                .addContainerGap(53, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(849, Short.MAX_VALUE))
        );

        jScrollPane1.setViewportView(jPanel3);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 0, 1000, 710));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 700, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        MainScreen.currentUserId = -1;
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

            classes.Voyage voyage = new VoyageFunctions().getVoyageById(currentVoyageId);
            if (voyage == null || !voyage.isActive()
                    || !"Scheduled".equalsIgnoreCase(voyage.getStatus())
                    || voyage.getDepartureTime() == null
                    || voyage.getDepartureTime().isBefore(java.time.LocalDateTime.now())) {
                JOptionPane.showMessageDialog(this, "This voyage is not available for booking!");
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
            cartItem.setPassengerTypeId(paxType.getPassengerTypeId());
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
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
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
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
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
