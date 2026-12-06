
package gui;

import classes.Role;
import classes.Person;
import classes.PersonPhone;
import classes.PersonAddress;
import classes.Country;
import classes.Employee;
import classes.VoyageCrew;
import classes.Voyage;
import classes.Ship;
import functions.RoleFunctions;
import functions.PersonFunctions;
import functions.PersonPhoneFunctions;
import functions.PersonAddressFunctions;
import functions.CountryFunctions;
import functions.EmployeeFunctions;
import functions.VoyageCrewFunctions;
import functions.VoyageFunctions;
import functions.ShipFunctions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

public class HumanResourcesScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(HumanResourcesScreen.class.getName());
    private List<Role> roles;
    private List<Person> persons;
    private List<PersonPhone> personPhones;
    private List<PersonAddress> personAddresses;
    private List<Country> countries;
    private List<Employee> employees;
    private List<VoyageCrew> voyageCrews;
    private List<Voyage> voyages;
    private List<Ship> ships;
    private int selectedPersonFilterId = -1;
    private int selectedRoleId = -1;
    private int selectedPhoneId = -1;
    private int selectedAddressId = -1;
    private int selectedEmployeePersonId = -1;
    private int selectedCrewVoyageId = -1;
    private int selectedCrewId = -1;
    private javax.swing.JTable lastSelectedTable = null;

    
    public HumanResourcesScreen() {
        initComponents();
        this.setResizable(false);
        this.setLocationRelativeTo(null);
        loadStaticComboBoxes();
        loadDynamicComboBoxes();
        loadTables();
        setupListeners();
        
        tablePhone.setDefaultEditor(Object.class, null);
        tableRole.setDefaultEditor(Object.class, null);
        tableAdress.setDefaultEditor(Object.class, null);
        tablePerson.setDefaultEditor(Object.class, null);
        tableEmployee.setDefaultEditor(Object.class, null);
        tableCrewVoyage.setDefaultEditor(Object.class, null);
        tableVoyage.setDefaultEditor(Object.class, null);
        setupInputFilters();
    }

    private void loadStaticComboBoxes() {
        comboGender1.removeAllItems();
        comboLineType.removeAllItems();
    }

    private void loadDynamicComboBoxes() {
        try {
            CountryFunctions cf = new CountryFunctions();
            RoleFunctions rf = new RoleFunctions();
            PersonFunctions pf = new PersonFunctions();
            PersonPhoneFunctions ppf = new PersonPhoneFunctions();

            countries = cf.getAllCountry();
            roles = rf.getAllRole();

            comboNationality1.removeAllItems();
            comboAddressCountry.removeAllItems();
            comboGender1.removeAllItems();
            comboLineType.removeAllItems();
            comboRole.removeAllItems();

            if (roles != null) {
                for (Role r : roles) {
                    if (r.isActive()) {
                        comboRole.addItem(r.getRoleName());
                    }
                }
            }

            if (countries != null) {
                for (Country c : countries) {
                    comboNationality1.addItem(c.getCountryName());
                    comboAddressCountry.addItem(c.getCountryName());
                }
            }

            Set<String> genders = new LinkedHashSet<>();
            Set<String> lineTypes = new LinkedHashSet<>();

            persons = pf.getAllPerson();
            if (persons != null) {
                for (Person p : persons) {
                    if (p.getGender() != null && !p.getGender().isEmpty()) {
                        genders.add(p.getGender());
                    }
                }
            }
            personPhones = ppf.getAllPersonPhone();
            if (personPhones != null) {
                for (PersonPhone pp : personPhones) {
                    if (pp.getLineType() != null && !pp.getLineType().isEmpty()) {
                        lineTypes.add(pp.getLineType());
                    }
                }
            }

            if (genders.isEmpty()) {
                genders.add("M");
                genders.add("F");
            }
            for (String g : genders) {
                comboGender1.addItem(g);
            }
            if (lineTypes.isEmpty()) {
                lineTypes.add("Mobile");
                lineTypes.add("Home");
                lineTypes.add("Work");
            }
            for (String lt : lineTypes) {
                comboLineType.addItem(lt);
            }

            comboNationality1.setSelectedIndex(-1);
            comboAddressCountry.setSelectedIndex(-1);
            comboGender1.setSelectedIndex(-1);
            comboLineType.setSelectedIndex(-1);
            comboRole.setSelectedIndex(-1);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading combo boxes: " + e.getMessage());
        }
    }

    private void loadTables() {
        loadRoleTable();
        loadPhoneTable(-1);
        loadAddressTable(-1);
        loadPersonTable();
        loadEmployeeTable();
        loadCrewVoyageTable();
        loadCrewTable(-1);
    }

    private String fmtTs(Object o) {
        if (o == null) return "";
        if (o instanceof java.sql.Timestamp ts) return ts.toLocalDateTime().toString();
        if (o instanceof java.time.LocalDateTime ldt) return ldt.toString();
        return o.toString();
    }

    private Map<Integer, String> currentShipMap() {
        Map<Integer, String> map = new HashMap<>();
        try {
            List<Object[]> rows = database.SelectAllMethodsCRUD.screenHumanResourcesEmployeeCurrentShip(employeeFilter());
            for (Object[] row : rows) {
                int empId = ((Number) row[0]).intValue();
                map.putIfAbsent(empId, String.valueOf(row[1]));
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading employee ship info: " + e.getMessage());
        }
        return map;
    }

    private void loadCrewVoyageTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Voyage ID", "Ship", "Departure", "Arrival", "Status", "System Status"});

            List<Object[]> voyageRows = database.SelectAllMethodsCRUD.screenVoyageList(null);
            for (Object[] row : voyageRows) {
                if (!Boolean.TRUE.equals(row[4])) continue;
                String status = row[3] != null ? row[3].toString() : "";
                if (!("Scheduled".equals(status) || "Boarding".equals(status) || "In Transit".equals(status))) continue;

                model.addRow(new Object[]{
                    row[0], row[6], fmtTs(row[1]), fmtTs(row[2]), row[3], "Active"
                });
            }
            tableCrewVoyage.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading voyages: " + e.getMessage());
        }
    }

    private void loadCrewTable(int filterVoyageId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Crew ID", "Voyage ID", "Person ID", "Name", "Task", "System Status"});

            List<Object[]> crewRows = database.SelectAllMethodsCRUD.screenHumanResourcesCrew(crewFilter());
            for (Object[] row : crewRows) {
                int voyageId = ((Number) row[1]).intValue();
                if (filterVoyageId != -1 && voyageId != filterVoyageId) continue;

                model.addRow(new Object[]{
                    row[0], row[1], row[2],
                    row[5] + " " + row[6],
                    row[3],
                    Boolean.TRUE.equals(row[4]) ? "Active" : "Inactive"
                });
            }
            tableVoyage.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading crew: " + e.getMessage());
        }
    }

    private void loadEmployeeTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Person ID", "First Name", "Last Name", "Birth Date", "Hire Date", "Role", "Current Ship", "Salary", "System Status"});

            Map<Integer, String> shipMap = currentShipMap();

            List<Object[]> empRows = database.SelectAllMethodsCRUD.screenHumanResourcesEmployee(employeeFilter());
            for (Object[] row : empRows) {
                int personId = ((Number) row[0]).intValue();
                model.addRow(new Object[]{
                    row[0], row[1], row[2],
                    fmtTs(row[3]),
                    fmtTs(row[9]),
                    row[7],
                    shipMap.getOrDefault(personId, ""),
                    row[10],
                    Boolean.TRUE.equals(row[11]) ? "Active" : "Inactive"
                });
            }
            tableEmployee.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading employees: " + e.getMessage());
        }
    }

    private void loadRoleTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Role ID", "Role Name", "Department", "System Status"});

            RoleFunctions rf = new RoleFunctions();
            roles = rf.getAllRole();
            if (roles == null) {
                roles = new ArrayList<>();
            }

            for (Role r : roles) {
                if (matchesStatusFilter(r.isActive(), roleFilter())) {
                    model.addRow(new Object[]{
                        r.getRoleId(), r.getRoleName(), r.getDepartment(),
                        r.isActive() ? "Active" : "Inactive"
                    });
                }
            }
            tableRole.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading roles: " + e.getMessage());
        }
    }

    private void loadPersonTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Person ID", "First Name", "Last Name", "National ID", "Passport No", "Birth Date", "Gender", "Nationality", "Phone IDs", "Address IDs", "System Status"});

            List<Object[]> personRows = database.SelectAllMethodsCRUD.screenHumanResourcesPersonDetails(personFilter());
            for (Object[] row : personRows) {
                model.addRow(new Object[]{
                    row[0], row[1], row[2], row[3], row[4],
                    fmtTs(row[5]),
                    row[6], row[8],
                    row[9] != null ? row[9] : "",
                    row[10] != null ? row[10] : "",
                    Boolean.TRUE.equals(row[7]) ? "Active" : "Inactive"
                });
            }
            tablePerson.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading persons: " + e.getMessage());
        }
    }

    private void loadPhoneTable(int filterPersonId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Phone ID", "Person ID", "Phone Number", "Line Type", "System Status"});

            List<Object[]> phoneRows = database.SelectAllMethodsCRUD.screenHumanResourcesContactPhone(contactFilter());
            for (Object[] row : phoneRows) {
                int personId = ((Number) row[6]).intValue();
                if (filterPersonId != -1 && personId != filterPersonId) continue;

                model.addRow(new Object[]{
                    row[0], row[6], row[1], row[2],
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Inactive"
                });
            }
            tablePhone.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading phones: " + e.getMessage());
        }
    }

    private void loadAddressTable(int filterPersonId) {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"Address ID", "Person ID", "Country", "Postal Code", "Full Address", "System Status"});

            List<Object[]> addressRows = database.SelectAllMethodsCRUD.screenHumanResourcesContactAddress(contactFilter());
            for (Object[] row : addressRows) {
                int personId = ((Number) row[7]).intValue();
                if (filterPersonId != -1 && personId != filterPersonId) continue;

                model.addRow(new Object[]{
                    row[0], row[7], row[6], row[2], row[1],
                    Boolean.TRUE.equals(row[3]) ? "Active" : "Inactive"
                });
            }
            tableAdress.setModel(model);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading addresses: " + e.getMessage());
        }
    }

    private void setupInputFilters() {
        txtHireDate.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent evt) {
                keepOnlyDateChars(txtHireDate);
            }
        });
    }

    private void keepOnlyDigits(javax.swing.JTextField field) {
        String text = field.getText();
        String cleaned = text.replaceAll("[^0-9]", "");
        if (!cleaned.equals(text)) {
            int caret = field.getCaretPosition();
            field.setText(cleaned);
            field.setCaretPosition(Math.min(caret, cleaned.length()));
        }
    }

    private void keepOnlyDateChars(javax.swing.JTextField field) {
        String text = field.getText();
        String cleaned = text.replaceAll("[^0-9-]", "");
        if (!cleaned.equals(text)) {
            int caret = field.getCaretPosition();
            field.setText(cleaned);
            field.setCaretPosition(Math.min(caret, cleaned.length()));
        }
    }

    private void selectPersonRow(int personId) {
        for (int i = 0; i < tablePerson.getRowCount(); i++) {
            if (Integer.parseInt(tablePerson.getValueAt(i, 0).toString()) == personId) {
                tablePerson.setRowSelectionInterval(i, i);
                tablePerson.scrollRectToVisible(tablePerson.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private String datePart(String value) {
        if (value == null) return "";
        return value.length() > 10 ? value.substring(0, 10) : value;
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void selectRowById(javax.swing.JTable table, int idCol, int id) {
        for (int i = 0; i < table.getRowCount(); i++) {
            if (Integer.parseInt(cell(table, i, idCol)) == id) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(table.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private void clearPersonFields() {
        txtFirstName1.setText("");
        txtLastName1.setText("");
        txtNationalId1.setText("");
        txtPassportNumber1.setText("");
        txtBirthDate1.setText("");
        txtEmail.setText("");
        txtPassword.setText("");
        comboGender1.setSelectedIndex(-1);
        comboNationality1.setSelectedIndex(-1);
    }

    private void clearContactFields() {
        txtPhoneNumber.setText("");
        comboLineType.setSelectedIndex(-1);
        txtPassportNumber.setText("");
        comboAddressCountry.setSelectedIndex(-1);
        txtFullAddress.setText("");
        tablePhone.clearSelection();
        tableAdress.clearSelection();
    }

    private void setupListeners() {
        tableRole.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableRole.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedRoleId = Integer.parseInt(cell(tableRole, selectedRow, 0));

                    if (tableRole.isRowSelected(selectedRow) && clickedRoleId == selectedRoleId) {
                        tableRole.clearSelection();
                        selectedRoleId = -1;
                        txtRoleName.setText("");
                        txtDepartment.setText("");
                        lastSelectedTable = null;
                    } else {
                        selectedRoleId = clickedRoleId;
                        txtRoleName.setText(cell(tableRole, selectedRow, 1));
                        txtDepartment.setText(cell(tableRole, selectedRow, 2));
                        lastSelectedTable = tableRole;
                    }
                }
            }
        });

        tablePerson.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tablePerson.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedPersonId = Integer.parseInt(cell(tablePerson, selectedRow, 0));

                    if (tablePerson.isRowSelected(selectedRow) && clickedPersonId == selectedPersonFilterId) {
                        tablePerson.clearSelection();
                        selectedPersonFilterId = -1;
                        selectedPhoneId = -1;
                        selectedAddressId = -1;
                        clearPersonFields();
                        clearContactFields();
                        loadPhoneTable(-1);
                        loadAddressTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedPersonFilterId = clickedPersonId;
                        txtFirstName1.setText(cell(tablePerson, selectedRow, 1));
                        txtLastName1.setText(cell(tablePerson, selectedRow, 2));
                        txtNationalId1.setText(cell(tablePerson, selectedRow, 3));
                        txtPassportNumber1.setText(cell(tablePerson, selectedRow, 4));
                        txtBirthDate1.setText(datePart(cell(tablePerson, selectedRow, 5)));
                        comboGender1.setSelectedItem(cell(tablePerson, selectedRow, 6));
                        comboNationality1.setSelectedItem(cell(tablePerson, selectedRow, 7));
                        Person clickedPerson = null;
                        try {
                            clickedPerson = new PersonFunctions().getPersonById(clickedPersonId);
                        } catch (Exception ex) {
                            javax.swing.JOptionPane.showMessageDialog(HumanResourcesScreen.this, "Error loading person: " + ex.getMessage());
                        }
                        if (clickedPerson != null) {
                            txtEmail.setText(clickedPerson.getEmail() != null ? clickedPerson.getEmail() : "");
                            txtPassword.setText(clickedPerson.getPassword() != null ? clickedPerson.getPassword() : "");
                        }
                        loadPhoneTable(selectedPersonFilterId);
                        loadAddressTable(selectedPersonFilterId);
                        tablePhone.clearSelection();
                        tableAdress.clearSelection();
                        selectedPhoneId = -1;
                        selectedAddressId = -1;
                        lastSelectedTable = tablePerson;
                    }
                }
            }
        });

        tablePhone.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tablePhone.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedPhoneId = Integer.parseInt(cell(tablePhone, selectedRow, 0));
                    String phoneNumber = cell(tablePhone, selectedRow, 2);

                    if (tablePhone.isRowSelected(selectedRow) && clickedPhoneId == selectedPhoneId) {
                        tablePhone.clearSelection();
                        selectedPhoneId = -1;
                        selectedAddressId = -1;
                        txtPhoneNumber.setText("");
                        comboLineType.setSelectedIndex(-1);
                        selectedPersonFilterId = -1;
                        tablePerson.clearSelection();
                        clearPersonFields();
                        loadPhoneTable(-1);
                        loadAddressTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedPhoneId = clickedPhoneId;
                        txtPhoneNumber.setText(phoneNumber);
                        comboLineType.setSelectedItem(cell(tablePhone, selectedRow, 3));

                        int targetPersonId = Integer.parseInt(cell(tablePhone, selectedRow, 1));
                        selectPersonRow(targetPersonId);
                        selectedPersonFilterId = targetPersonId;
                        loadPhoneTable(selectedPersonFilterId);
                        loadAddressTable(selectedPersonFilterId);
                        selectRowById(tablePhone, 0, clickedPhoneId);
                        lastSelectedTable = tablePhone;
                    }
                }
            }
        });

        tableAdress.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableAdress.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedAddressId = Integer.parseInt(cell(tableAdress, selectedRow, 0));
                    String country = cell(tableAdress, selectedRow, 2);

                    if (tableAdress.isRowSelected(selectedRow) && clickedAddressId == selectedAddressId) {
                        tableAdress.clearSelection();
                        selectedAddressId = -1;
                        selectedPhoneId = -1;
                        txtPassportNumber.setText("");
                        comboAddressCountry.setSelectedIndex(-1);
                        txtFullAddress.setText("");
                        selectedPersonFilterId = -1;
                        tablePerson.clearSelection();
                        clearPersonFields();
                        loadPhoneTable(-1);
                        loadAddressTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedAddressId = clickedAddressId;
                        comboAddressCountry.setSelectedItem(country);
                        txtPassportNumber.setText(cell(tableAdress, selectedRow, 3));
                        txtFullAddress.setText(cell(tableAdress, selectedRow, 4));

                        int targetPersonId = Integer.parseInt(cell(tableAdress, selectedRow, 1));
                        selectPersonRow(targetPersonId);
                        selectedPersonFilterId = targetPersonId;
                        loadPhoneTable(selectedPersonFilterId);
                        loadAddressTable(selectedPersonFilterId);
                        selectRowById(tableAdress, 0, clickedAddressId);
                        lastSelectedTable = tableAdress;
                    }
                }
            }
        });

        tableEmployee.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableEmployee.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedPersonId = Integer.parseInt(cell(tableEmployee, selectedRow, 0));

                    if (tableEmployee.isRowSelected(selectedRow) && clickedPersonId == selectedEmployeePersonId) {
                        tableEmployee.clearSelection();
                        selectedEmployeePersonId = -1;
                        comboRole.setSelectedIndex(-1);
                        txtHireDate.setText("");
                        txtSalary.setText("");
                        selectedPersonFilterId = -1;
                        tablePerson.clearSelection();
                        clearPersonFields();
                        clearContactFields();
                        loadPhoneTable(-1);
                        loadAddressTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedEmployeePersonId = clickedPersonId;
                        comboRole.setSelectedItem(cell(tableEmployee, selectedRow, 5));
                        txtHireDate.setText(datePart(cell(tableEmployee, selectedRow, 4)));
                        txtSalary.setText(cell(tableEmployee, selectedRow, 7));

                        selectPersonRow(clickedPersonId);
                        selectedPersonFilterId = clickedPersonId;
                        loadPhoneTable(selectedPersonFilterId);
                        loadAddressTable(selectedPersonFilterId);
                        lastSelectedTable = tableEmployee;
                    }
                }
            }
        });

        tableCrewVoyage.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableCrewVoyage.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedVoyageId = Integer.parseInt(cell(tableCrewVoyage, selectedRow, 0));

                    if (tableCrewVoyage.isRowSelected(selectedRow) && clickedVoyageId == selectedCrewVoyageId) {
                        tableCrewVoyage.clearSelection();
                        selectedCrewVoyageId = -1;
                        tableVoyage.clearSelection();
                        selectedCrewId = -1;
                        jTextField1.setText("");
                        loadCrewTable(-1);
                        lastSelectedTable = null;
                    } else {
                        selectedCrewVoyageId = clickedVoyageId;
                        tableVoyage.clearSelection();
                        selectedCrewId = -1;
                        jTextField1.setText("");
                        loadCrewTable(selectedCrewVoyageId);
                        lastSelectedTable = null;
                    }
                }
            }
        });

        tableVoyage.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tableVoyage.rowAtPoint(evt.getPoint());
                if (selectedRow != -1) {
                    int clickedCrewId = Integer.parseInt(cell(tableVoyage, selectedRow, 0));

                    if (tableVoyage.isRowSelected(selectedRow) && clickedCrewId == selectedCrewId) {
                        tableVoyage.clearSelection();
                        selectedCrewId = -1;
                        jTextField1.setText("");
                        lastSelectedTable = null;
                    } else {
                        selectedCrewId = clickedCrewId;
                        jTextField1.setText(cell(tableVoyage, selectedRow, 4));

                        int voyageId = Integer.parseInt(cell(tableVoyage, selectedRow, 1));
                        selectRowById(tableCrewVoyage, 0, voyageId);
                        selectedCrewVoyageId = voyageId;
                        loadCrewTable(selectedCrewVoyageId);
                        selectRowById(tableVoyage, 0, clickedCrewId);
                        lastSelectedTable = tableVoyage;
                    }
                }
            }
        });

        tabbedPane.addChangeListener(e -> {
            lastSelectedTable = null;
            selectedRoleId = -1;
            selectedPhoneId = -1;
            selectedAddressId = -1;
            selectedEmployeePersonId = -1;
            selectedCrewId = -1;
            tableRole.clearSelection();
            tablePerson.clearSelection();
            tablePhone.clearSelection();
            tableAdress.clearSelection();
            tableEmployee.clearSelection();
            tableCrewVoyage.clearSelection();
            tableVoyage.clearSelection();
        });
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel9 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        btnSoftDelete = new javax.swing.JButton();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        tabbedPane = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableRole = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtRoleName = new javax.swing.JTextField();
        txtDepartment = new javax.swing.JTextField();
        checkInactive = new javax.swing.JCheckBox();
        jLabel21 = new javax.swing.JLabel();
        checkActive = new javax.swing.JCheckBox();
        checkAll = new javax.swing.JCheckBox();
        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tablePerson = new javax.swing.JTable();
        checkInactive1 = new javax.swing.JCheckBox();
        checkActive1 = new javax.swing.JCheckBox();
        checkAll1 = new javax.swing.JCheckBox();
        jLabel22 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtFirstName1 = new javax.swing.JTextField();
        txtLastName1 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtNationalId1 = new javax.swing.JTextField();
        txtPassportNumber1 = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        txtBirthDate1 = new javax.swing.JFormattedTextField();
        comboGender1 = new javax.swing.JComboBox<>();
        comboNationality1 = new javax.swing.JComboBox<>();
        jPanel5 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        tableEmployee = new javax.swing.JTable();
        jLabel8 = new javax.swing.JLabel();
        comboRole = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtHireDate = new javax.swing.JFormattedTextField();
        jLabel17 = new javax.swing.JLabel();
        txtSalary = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        checkAll4 = new javax.swing.JCheckBox();
        checkActive4 = new javax.swing.JCheckBox();
        checkInactive4 = new javax.swing.JCheckBox();
        jPanel6 = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tableCrewVoyage = new javax.swing.JTable();
        jScrollPane8 = new javax.swing.JScrollPane();
        tableVoyage = new javax.swing.JTable();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        checkAll2 = new javax.swing.JCheckBox();
        checkActive2 = new javax.swing.JCheckBox();
        checkInactive2 = new javax.swing.JCheckBox();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tableAdress = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        txtPhoneNumber = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtPassportNumber = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        comboLineType = new javax.swing.JComboBox<>();
        jScrollPane4 = new javax.swing.JScrollPane();
        tablePhone = new javax.swing.JTable();
        comboAddressCountry = new javax.swing.JComboBox<>();
        jScrollPane5 = new javax.swing.JScrollPane();
        txtFullAddress = new javax.swing.JTextArea();
        jLabel24 = new javax.swing.JLabel();
        checkAll3 = new javax.swing.JCheckBox();
        checkActive3 = new javax.swing.JCheckBox();
        checkInactive3 = new javax.swing.JCheckBox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel9.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(19, 41, 61));
        jPanel7.setPreferredSize(new java.awt.Dimension(200, 700));

        btnSoftDelete.setBackground(new java.awt.Color(210, 130, 40));
        btnSoftDelete.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnSoftDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnSoftDelete.setText("<html><center>⊘ Soft<br>Delete</center></html>");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);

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

        btnDelete.setBackground(new java.awt.Color(205, 65, 75));
        btnDelete.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("✖ Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 1, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.addActionListener(this::btnBackActionPerformed);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnSoftDelete)
                    .addComponent(btnDelete, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(48, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(btnBack)
                .addGap(68, 68, 68)
                .addComponent(btnAdd)
                .addGap(8, 8, 8)
                .addComponent(btnUpdate)
                .addGap(8, 8, 8)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13)
                .addComponent(btnDelete)
                .addContainerGap(387, Short.MAX_VALUE))
        );

        jPanel9.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel8.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tabbedPane.setBackground(new java.awt.Color(232, 241, 242));
        tabbedPane.setForeground(new java.awt.Color(19, 41, 61));

        jPanel1.setBackground(new java.awt.Color(232, 241, 242));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableRole.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableRole.setForeground(new java.awt.Color(19, 41, 61));
        tableRole.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableRole);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, 950, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Role Name");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 510, -1, -1));

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(19, 41, 61));
        jLabel2.setText("Department");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 580, -1, -1));

        txtRoleName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtRoleName.setForeground(new java.awt.Color(19, 41, 61));
        jPanel1.add(txtRoleName, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 510, 250, -1));

        txtDepartment.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtDepartment.setForeground(new java.awt.Color(19, 41, 61));
        jPanel1.add(txtDepartment, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 570, 250, -1));

        checkInactive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive.setForeground(new java.awt.Color(19, 41, 61));
        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        jPanel1.add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 610, -1, -1));

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(19, 41, 61));
        jLabel21.setText("FILTER");
        jPanel1.add(jLabel21, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 90, -1));

        checkActive.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive.setForeground(new java.awt.Color(19, 41, 61));
        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        jPanel1.add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, -1, -1));

        checkAll.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll.setForeground(new java.awt.Color(19, 41, 61));
        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        jPanel1.add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 530, -1, -1));

        tabbedPane.addTab("Role", jPanel1);

        jPanel2.setBackground(new java.awt.Color(232, 241, 242));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(232, 241, 242));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tablePerson.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tablePerson.setForeground(new java.awt.Color(19, 41, 61));
        tablePerson.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tablePerson);

        jPanel4.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 960, 450));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, -1));

        checkInactive1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive1.setForeground(new java.awt.Color(19, 41, 61));
        checkInactive1.setText("INACTIVE");
        checkInactive1.addActionListener(this::checkInactive1ActionPerformed);
        jPanel2.add(checkInactive1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 610, -1, -1));

        checkActive1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive1.setForeground(new java.awt.Color(19, 41, 61));
        checkActive1.setText("ACTIVE");
        checkActive1.addActionListener(this::checkActive1ActionPerformed);
        jPanel2.add(checkActive1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, -1, -1));

        checkAll1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll1.setForeground(new java.awt.Color(19, 41, 61));
        checkAll1.setText("ALL");
        checkAll1.addActionListener(this::checkAll1ActionPerformed);
        jPanel2.add(checkAll1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 530, -1, -1));

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(19, 41, 61));
        jLabel22.setText("FILTER");
        jPanel2.add(jLabel22, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 90, 20));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(19, 41, 61));
        jLabel10.setText("First Name");
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 490, -1, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(19, 41, 61));
        jLabel11.setText("Last Name");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 530, -1, -1));

        txtFirstName1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtFirstName1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(txtFirstName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 490, 170, -1));

        txtLastName1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtLastName1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(txtLastName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 530, 170, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(19, 41, 61));
        jLabel27.setText("Email");
        jPanel2.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 570, -1, -1));

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 570, 170, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(19, 41, 61));
        jLabel12.setText("National ID");
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 490, -1, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(19, 41, 61));
        jLabel13.setText("Password");
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 570, -1, -1));

        txtNationalId1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtNationalId1.setForeground(new java.awt.Color(19, 41, 61));
        txtNationalId1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNationalId1KeyReleased(evt);
            }
        });
        jPanel2.add(txtNationalId1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 490, 140, -1));

        txtPassportNumber1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassportNumber1.setForeground(new java.awt.Color(19, 41, 61));
        txtPassportNumber1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPassportNumber1KeyReleased(evt);
            }
        });
        jPanel2.add(txtPassportNumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 530, 140, -1));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(19, 41, 61));
        jLabel26.setText("Passaport ID");
        jPanel2.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 530, -1, -1));

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 570, 140, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(19, 41, 61));
        jLabel14.setText("Birth Date");
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 490, 80, -1));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(19, 41, 61));
        jLabel15.setText("Gender");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 570, 60, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(19, 41, 61));
        jLabel16.setText("Nationality");
        jPanel2.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 530, 90, -1));

        txtBirthDate1.setForeground(new java.awt.Color(19, 41, 61));
        txtBirthDate1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtBirthDate1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBirthDate1KeyReleased(evt);
            }
        });
        jPanel2.add(txtBirthDate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 490, 130, -1));

        comboGender1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboGender1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(comboGender1, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 570, 130, -1));

        comboNationality1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboNationality1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel2.add(comboNationality1, new org.netbeans.lib.awtextra.AbsoluteConstraints(850, 530, 130, -1));

        tabbedPane.addTab("Personal Informations", jPanel2);

        jPanel5.setBackground(new java.awt.Color(232, 241, 242));
        jPanel5.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableEmployee.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableEmployee.setForeground(new java.awt.Color(19, 41, 61));
        tableEmployee.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane6.setViewportView(tableEmployee);

        jPanel5.add(jScrollPane6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 950, 480));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(19, 41, 61));
        jLabel8.setText("Role");
        jPanel5.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 520, -1, -1));

        comboRole.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboRole.setForeground(new java.awt.Color(19, 41, 61));
        jPanel5.add(comboRole, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 520, 220, -1));

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(19, 41, 61));
        jLabel9.setText("Hire Date");
        jPanel5.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 560, -1, -1));

        txtHireDate.setForeground(new java.awt.Color(19, 41, 61));
        txtHireDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jPanel5.add(txtHireDate, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 560, 220, -1));

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(19, 41, 61));
        jLabel17.setText("Salary");
        jPanel5.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 600, -1, -1));

        txtSalary.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtSalary.setForeground(new java.awt.Color(19, 41, 61));
        txtSalary.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSalaryKeyReleased(evt);
            }
        });
        jPanel5.add(txtSalary, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 600, 220, -1));

        jLabel25.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(19, 41, 61));
        jLabel25.setText("FILTER");
        jPanel5.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 520, 90, -1));

        checkAll4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll4.setForeground(new java.awt.Color(19, 41, 61));
        checkAll4.setText("ALL");
        checkAll4.addActionListener(this::checkAll4ActionPerformed);
        jPanel5.add(checkAll4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 550, -1, -1));

        checkActive4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive4.setForeground(new java.awt.Color(19, 41, 61));
        checkActive4.setText("ACTIVE");
        checkActive4.addActionListener(this::checkActive4ActionPerformed);
        jPanel5.add(checkActive4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 590, -1, -1));

        checkInactive4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive4.setForeground(new java.awt.Color(19, 41, 61));
        checkInactive4.setText("INACTIVE");
        checkInactive4.addActionListener(this::checkInactive4ActionPerformed);
        jPanel5.add(checkInactive4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 630, -1, -1));

        tabbedPane.addTab("Employee", jPanel5);

        jPanel6.setBackground(new java.awt.Color(232, 241, 242));
        jPanel6.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane7.setForeground(new java.awt.Color(19, 41, 61));

        tableCrewVoyage.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableCrewVoyage.setForeground(new java.awt.Color(19, 41, 61));
        tableCrewVoyage.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane7.setViewportView(tableCrewVoyage);

        jPanel6.add(jScrollPane7, new org.netbeans.lib.awtextra.AbsoluteConstraints(22, 27, 950, 240));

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
        jScrollPane8.setViewportView(tableVoyage);

        jPanel6.add(jScrollPane8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 287, 960, 190));

        jLabel18.setText("Voyage");
        jPanel6.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        jLabel19.setText("Crew");
        jPanel6.add(jLabel19, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 30, -1, -1));

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(19, 41, 61));
        jLabel20.setText("Details");
        jPanel6.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 500, -1, -1));

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel6.add(jTextField1, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 500, 160, -1));

        jLabel23.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(19, 41, 61));
        jLabel23.setText("FILTER");
        jPanel6.add(jLabel23, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 500, 90, -1));

        checkAll2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll2.setForeground(new java.awt.Color(19, 41, 61));
        checkAll2.setText("ALL");
        checkAll2.addActionListener(this::checkAll2ActionPerformed);
        jPanel6.add(checkAll2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 530, -1, -1));

        checkActive2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive2.setForeground(new java.awt.Color(19, 41, 61));
        checkActive2.setText("ACTIVE");
        checkActive2.addActionListener(this::checkActive2ActionPerformed);
        jPanel6.add(checkActive2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 570, -1, -1));

        checkInactive2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive2.setForeground(new java.awt.Color(19, 41, 61));
        checkInactive2.setText("INACTIVE");
        checkInactive2.addActionListener(this::checkInactive2ActionPerformed);
        jPanel6.add(checkInactive2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 610, -1, -1));

        tabbedPane.addTab("Crew Managment", jPanel6);

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableAdress.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableAdress.setForeground(new java.awt.Color(19, 41, 61));
        tableAdress.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tableAdress);

        jPanel3.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 940, 210));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(19, 41, 61));
        jLabel3.setText("Phone Number");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 500, -1, -1));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(19, 41, 61));
        jLabel4.setText("Line");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 540, -1, -1));

        txtPhoneNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPhoneNumber.setForeground(new java.awt.Color(19, 41, 61));
        txtPhoneNumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPhoneNumberKeyReleased(evt);
            }
        });
        jPanel3.add(txtPhoneNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 500, 160, -1));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(19, 41, 61));
        jLabel5.setText("Country");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 490, -1, -1));

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(19, 41, 61));
        jLabel6.setText("Postal Code");
        jPanel3.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 530, -1, -1));

        txtPassportNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassportNumber.setForeground(new java.awt.Color(19, 41, 61));
        txtPassportNumber.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPassportNumberKeyReleased(evt);
            }
        });
        jPanel3.add(txtPassportNumber, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 530, 300, -1));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(19, 41, 61));
        jLabel7.setText("Full Address");
        jPanel3.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 570, -1, -1));

        comboLineType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboLineType.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboLineType, new org.netbeans.lib.awtextra.AbsoluteConstraints(320, 540, 160, -1));

        tablePhone.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tablePhone.setForeground(new java.awt.Color(19, 41, 61));
        tablePhone.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane4.setViewportView(tablePhone);

        jPanel3.add(jScrollPane4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 940, 220));

        comboAddressCountry.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboAddressCountry.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboAddressCountry, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 490, 300, -1));

        jScrollPane5.setForeground(new java.awt.Color(19, 41, 61));

        txtFullAddress.setColumns(20);
        txtFullAddress.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtFullAddress.setForeground(new java.awt.Color(19, 41, 61));
        txtFullAddress.setRows(5);
        jScrollPane5.setViewportView(txtFullAddress);

        jPanel3.add(jScrollPane5, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 570, 300, 80));

        jLabel24.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(19, 41, 61));
        jLabel24.setText("FILTER");
        jPanel3.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 510, 90, 20));

        checkAll3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkAll3.setForeground(new java.awt.Color(19, 41, 61));
        checkAll3.setText("ALL");
        checkAll3.addActionListener(this::checkAll3ActionPerformed);
        jPanel3.add(checkAll3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 540, -1, 20));

        checkActive3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkActive3.setForeground(new java.awt.Color(19, 41, 61));
        checkActive3.setText("ACTIVE");
        checkActive3.addActionListener(this::checkActive3ActionPerformed);
        jPanel3.add(checkActive3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 580, -1, 20));

        checkInactive3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        checkInactive3.setForeground(new java.awt.Color(19, 41, 61));
        checkInactive3.setText("INACTIVE");
        checkInactive3.addActionListener(this::checkInactive3ActionPerformed);
        jPanel3.add(checkInactive3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 620, -1, 20));

        tabbedPane.addTab("Contact", jPanel3);

        jPanel8.add(tabbedPane, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1000, 700));

        jPanel9.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        try {
            RoleFunctions rf = new RoleFunctions();
            PersonFunctions pf = new PersonFunctions();
            PersonPhoneFunctions ppf = new PersonPhoneFunctions();
            PersonAddressFunctions paf = new PersonAddressFunctions();
            EmployeeFunctions ef = new EmployeeFunctions();
            VoyageCrewFunctions vcf = new VoyageCrewFunctions();

            int tabIndex = tabbedPane.getSelectedIndex();

            if (tabIndex == 0) {
                String roleName = txtRoleName.getText().trim();
                String department = txtDepartment.getText().trim();

                if (roleName.isEmpty() || department.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Role fields!");
                    return;
                }

                roles = rf.getAllRole();
                if (roles != null) {
                    for (Role r : roles) {
                        if (roleName.equalsIgnoreCase(r.getRoleName()) && department.equalsIgnoreCase(r.getDepartment())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Role already exists in the database!");
                            return;
                        }
                    }
                }

                Role newRole = new Role();
                newRole.setRoleName(roleName);
                newRole.setDepartment(department);
                newRole.setIsActive(true);

                rf.addRole(newRole);
                loadRoleTable();
                javax.swing.JOptionPane.showMessageDialog(this, "Role added successfully!");

            } else if (tabIndex == 1) {
                String firstName = txtFirstName1.getText().trim();
                String lastName = txtLastName1.getText().trim();
                String nationalId = txtNationalId1.getText().trim();
                String passportNo = txtPassportNumber1.getText().trim();
                String birthStr = txtBirthDate1.getText().trim();
                String gender = comboGender1.getSelectedItem() != null ? comboGender1.getSelectedItem().toString() : "";
                String nationality = comboNationality1.getSelectedItem() != null ? comboNationality1.getSelectedItem().toString() : "";
                String email = txtEmail.getText().trim();
                String password = new String(txtPassword.getPassword()).trim();

                if (firstName.isEmpty() || lastName.isEmpty() || birthStr.isEmpty() || gender.isEmpty() || nationality.isEmpty()
                        || email.isEmpty() || password.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Person fields!");
                    return;
                }
                if (nationalId.isEmpty() && passportNo.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a passport number or a national ID!");
                    return;
                }
                if (!passportNo.isEmpty() && !passportNo.matches("\\d{11,50}")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Passport number must contain only digits (at least 11)!");
                    return;
                }
                if (!nationalId.isEmpty() && !nationalId.matches("\\d{11,50}")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "National ID must contain only digits (at least 11)!");
                    return;
                }
                if (!email.contains("@")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
                    return;
                }

                persons = pf.getAllPerson();
                if (persons == null) persons = new ArrayList<>();
                for (Person p : persons) {
                    boolean sameNationalId = !nationalId.isEmpty() && nationalId.equals(p.getNationalId());
                    boolean samePassport = !passportNo.isEmpty() && passportNo.equals(p.getPassportNumber());
                    boolean sameEmail = email.equalsIgnoreCase(p.getEmail());
                    boolean sameIdentity = firstName.equalsIgnoreCase(p.getFirstName())
                            && lastName.equalsIgnoreCase(p.getLastName())
                            && birthStr.equals(p.getBirthDate() != null ? p.getBirthDate().toString() : "");
                    if (sameNationalId || samePassport || sameEmail || sameIdentity) {
                        javax.swing.JOptionPane.showMessageDialog(this, "This person already exists in the database!");
                        return;
                    }
                }

                int nationalityId = -1;
                if (countries != null) {
                    for (Country c : countries) {
                        if (c.getCountryName().equals(nationality)) {
                            nationalityId = c.getCountryId();
                            break;
                        }
                    }
                }

                Person newPerson = new Person();
                newPerson.setFirstName(firstName);
                newPerson.setLastName(lastName);
                newPerson.setNationalId(nationalId.isEmpty() ? null : nationalId);
                newPerson.setPassportNumber(passportNo.isEmpty() ? null : passportNo);
                newPerson.setBirthDate(java.sql.Date.valueOf(birthStr));
                newPerson.setGender(gender);
                newPerson.setNationalityId(nationalityId);
                newPerson.setEmail(email);
                newPerson.setPassword(password);
                newPerson.setIsActive(true);

                pf.addPerson(newPerson);
                loadPersonTable();
                clearPersonFields();
                javax.swing.JOptionPane.showMessageDialog(this, "Person added successfully!");

            } else if (tabIndex == 4) {
                if (selectedPersonFilterId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Person from the Personal Informations tab!");
                    return;
                }

                String phoneNumber = txtPhoneNumber.getText().trim();
                String lineType = comboLineType.getSelectedItem() != null ? comboLineType.getSelectedItem().toString() : "";
                String country = comboAddressCountry.getSelectedItem() != null ? comboAddressCountry.getSelectedItem().toString() : "";
                String postalCode = txtPassportNumber.getText().trim();
                String fullAddress = txtFullAddress.getText().trim();

                if (!phoneNumber.isEmpty()) {
                    personPhones = ppf.getAllPersonPhone();
                    if (personPhones != null) {
                        for (PersonPhone pp : personPhones) {
                            if (pp.getPersonId() == selectedPersonFilterId && phoneNumber.equals(pp.getPhoneNumber())) {
                                javax.swing.JOptionPane.showMessageDialog(this, "This phone number already exists for this person!");
                                return;
                            }
                        }
                    }

                    PersonPhone newPhone = new PersonPhone();
                    newPhone.setPersonId(selectedPersonFilterId);
                    newPhone.setPhoneNumber(phoneNumber);
                    newPhone.setLineType(lineType.isEmpty() ? "Other" : lineType);
                    newPhone.setIsActive(true);

                    ppf.addPersonPhone(newPhone);
                    loadPhoneTable(selectedPersonFilterId);
                    loadPersonTable();
                    javax.swing.JOptionPane.showMessageDialog(this, "Phone added successfully!");

                } else if (!country.isEmpty() || !postalCode.isEmpty() || !fullAddress.isEmpty()) {
                    if (country.isEmpty() || fullAddress.isEmpty()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Please fill Country and Full Address!");
                        return;
                    }

                    int countryId = -1;
                    if (countries != null) {
                        for (Country c : countries) {
                            if (c.getCountryName().equals(country)) {
                                countryId = c.getCountryId();
                                break;
                            }
                        }
                    }

                    personAddresses = paf.getAllPersonAddress();
                    if (personAddresses != null) {
                        for (PersonAddress pa : personAddresses) {
                            boolean sameAddress = pa.getPersonId() == selectedPersonFilterId
                                    && pa.getCountryId() == countryId
                                    && Objects.equals(pa.getPostalCode(), postalCode.isEmpty() ? null : postalCode)
                                    && pa.getFullAddress().equalsIgnoreCase(fullAddress);
                            if (sameAddress) {
                                javax.swing.JOptionPane.showMessageDialog(this, "This address already exists for this person!");
                                return;
                            }
                        }
                    }

                    PersonAddress newAddress = new PersonAddress();
                    newAddress.setPersonId(selectedPersonFilterId);
                    newAddress.setCountryId(countryId);
                    newAddress.setPostalCode(postalCode.isEmpty() ? null : postalCode);
                    newAddress.setFullAddress(fullAddress);
                    newAddress.setIsActive(true);

                    paf.addPersonAddress(newAddress);
                    loadAddressTable(selectedPersonFilterId);
                    loadPersonTable();
                    javax.swing.JOptionPane.showMessageDialog(this, "Address added successfully!");

                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Phone or Address fields!");
                }

            } else if (tabIndex == 2) {
                if (selectedPersonFilterId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Person first!");
                    return;
                }

                String roleSel = comboRole.getSelectedItem() != null ? comboRole.getSelectedItem().toString() : "";
                String hireStr = txtHireDate.getText().trim();
                String salaryStr = txtSalary.getText().trim();

                if (roleSel.isEmpty() || hireStr.isEmpty() || salaryStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Role, Hire Date and Salary!");
                    return;
                }

                employees = ef.getAllEmployee();
                if (employees != null) {
                    for (Employee emp : employees) {
                        if (emp.getPersonId() == selectedPersonFilterId) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This person already has an Employee record! Please use UPDATE.");
                            return;
                        }
                    }
                }

                int roleId = -1;
                if (roles != null) {
                    for (Role r : roles) {
                        if (r.getRoleName().equals(roleSel)) {
                            roleId = r.getRoleId();
                            break;
                        }
                    }
                }

                java.math.BigDecimal salary;
                try {
                    salary = new java.math.BigDecimal(salaryStr);
                } catch (NumberFormatException ex) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Salary must be a valid number!");
                    return;
                }
                if (salary.compareTo(java.math.BigDecimal.ZERO) <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Salary must be greater than 0!");
                    return;
                }

                Employee newEmployee = new Employee();
                newEmployee.setPersonId(selectedPersonFilterId);
                newEmployee.setRoleId(roleId);
                newEmployee.setHireDate(java.sql.Date.valueOf(hireStr));
                newEmployee.setSalary(salary);
                newEmployee.setIsActive(true);

                ef.addEmployee(newEmployee);
                loadEmployeeTable();
                javax.swing.JOptionPane.showMessageDialog(this, "Employee added successfully!");

            } else if (tabIndex == 3) {
                if (selectedPersonFilterId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Person/Employee first!");
                    return;
                }
                if (selectedCrewVoyageId == -1) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please select a Voyage from the Voyage table!");
                    return;
                }

                employees = ef.getAllEmployee();
                boolean hasEmployeeRecord = false;
                if (employees != null) {
                    for (Employee emp : employees) {
                        if (emp.getPersonId() == selectedPersonFilterId) {
                            hasEmployeeRecord = true;
                            break;
                        }
                    }
                }
                if (!hasEmployeeRecord) {
                    javax.swing.JOptionPane.showMessageDialog(this, "This person has no Employee record! Please create one in the Employee tab first.");
                    return;
                }

                String taskDetails = jTextField1.getText().trim();
                if (taskDetails.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter Task Details!");
                    return;
                }

                voyageCrews = vcf.getAllVoyageCrew();
                if (voyageCrews != null) {
                    for (VoyageCrew vc : voyageCrews) {
                        if (vc.isActive()
                                && vc.getEmployeeId() != null
                                && vc.getEmployeeId() == selectedPersonFilterId
                                && vc.getVoyageId() == selectedCrewVoyageId) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This person is already assigned to this voyage!");
                            return;
                        }
                    }
                }

                VoyageCrew newCrew = new VoyageCrew();
                newCrew.setVoyageId(selectedCrewVoyageId);
                newCrew.setEmployeeId(selectedPersonFilterId);
                newCrew.setTaskDetails(taskDetails);
                newCrew.setIsActive(true);

                vcf.addVoyageCrew(newCrew);
                loadCrewTable(selectedCrewVoyageId);
                javax.swing.JOptionPane.showMessageDialog(this, "Crew member assigned successfully!");
            }
        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD");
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
            RoleFunctions rf = new RoleFunctions();
            PersonFunctions pf = new PersonFunctions();
            PersonPhoneFunctions ppf = new PersonPhoneFunctions();
            PersonAddressFunctions paf = new PersonAddressFunctions();
            EmployeeFunctions ef = new EmployeeFunctions();
            VoyageCrewFunctions vcf = new VoyageCrewFunctions();

            if (lastSelectedTable == tableRole) {
                int selectedRow = tableRole.getSelectedRow();
                if (selectedRow == -1) return;

                int roleId = Integer.parseInt(tableRole.getValueAt(selectedRow, 0).toString());
                String roleName = txtRoleName.getText().trim();
                String department = txtDepartment.getText().trim();

                if (roleName.isEmpty() || department.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Role fields!");
                    return;
                }

                roles = rf.getAllRole();
                if (roles != null) {
                    for (Role r : roles) {
                        if (r.getRoleId() != roleId
                                && roleName.equalsIgnoreCase(r.getRoleName())
                                && department.equalsIgnoreCase(r.getDepartment())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This Role already exists in the database!");
                            return;
                        }
                    }
                }

                Role updatedRole = rf.getRoleById(roleId);
                updatedRole.setRoleName(roleName);
                updatedRole.setDepartment(department);

                rf.updateRole(updatedRole);
                loadRoleTable();
                lastSelectedTable = null;
                selectedRoleId = -1;
                tableRole.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Role updated successfully!");

            } else if (lastSelectedTable == tablePerson) {
                int selectedRow = tablePerson.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tablePerson.getValueAt(selectedRow, 0).toString());
                String firstName = txtFirstName1.getText().trim();
                String lastName = txtLastName1.getText().trim();
                String nationalId = txtNationalId1.getText().trim();
                String passportNo = txtPassportNumber1.getText().trim();
                String birthStr = txtBirthDate1.getText().trim();
                String gender = comboGender1.getSelectedItem() != null ? comboGender1.getSelectedItem().toString() : "";
                String nationality = comboNationality1.getSelectedItem() != null ? comboNationality1.getSelectedItem().toString() : "";
                String email = txtEmail.getText().trim();
                String password = new String(txtPassword.getPassword()).trim();

                if (firstName.isEmpty() || lastName.isEmpty() || birthStr.isEmpty() || gender.isEmpty() || nationality.isEmpty()
                        || email.isEmpty() || password.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill all Person fields!");
                    return;
                }
                if (nationalId.isEmpty() && passportNo.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a passport number or a national ID!");
                    return;
                }
                if (!passportNo.isEmpty() && !passportNo.matches("\\d{11,50}")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Passport number must contain only digits (at least 11)!");
                    return;
                }
                if (!nationalId.isEmpty() && !nationalId.matches("\\d{11,50}")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "National ID must contain only digits (at least 11)!");
                    return;
                }
                if (!email.contains("@")) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
                    return;
                }

                persons = pf.getAllPerson();
                if (persons != null) {
                    for (Person p : persons) {
                        if (p.getPersonId() == personId) continue;
                        boolean sameNationalId = !nationalId.isEmpty() && nationalId.equals(p.getNationalId());
                        boolean samePassport = !passportNo.isEmpty() && passportNo.equals(p.getPassportNumber());
                        boolean sameEmail = email.equalsIgnoreCase(p.getEmail());
                        boolean sameIdentity = firstName.equalsIgnoreCase(p.getFirstName())
                                && lastName.equalsIgnoreCase(p.getLastName())
                                && birthStr.equals(p.getBirthDate() != null ? p.getBirthDate().toString() : "");
                        if (sameNationalId || samePassport || sameEmail || sameIdentity) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This person already exists in the database!");
                            return;
                        }
                    }
                }

                int nationalityId = -1;
                if (countries != null) {
                    for (Country c : countries) {
                        if (c.getCountryName().equals(nationality)) {
                            nationalityId = c.getCountryId();
                            break;
                        }
                    }
                }

                Person updatedPerson = pf.getPersonById(personId);
                updatedPerson.setFirstName(firstName);
                updatedPerson.setLastName(lastName);
                updatedPerson.setNationalId(nationalId.isEmpty() ? null : nationalId);
                updatedPerson.setPassportNumber(passportNo.isEmpty() ? null : passportNo);
                updatedPerson.setBirthDate(java.sql.Date.valueOf(birthStr));
                updatedPerson.setGender(gender);
                updatedPerson.setNationalityId(nationalityId);
                updatedPerson.setEmail(email);
                updatedPerson.setPassword(password);

                pf.updatePerson(updatedPerson);
                loadPersonTable();
                loadPhoneTable(selectedPersonFilterId);
                loadAddressTable(selectedPersonFilterId);
                lastSelectedTable = null;
                selectedPhoneId = -1;
                selectedAddressId = -1;
                tablePerson.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Person updated successfully!");

            } else if (lastSelectedTable == tablePhone) {
                int selectedRow = tablePhone.getSelectedRow();
                if (selectedRow == -1) return;

                int phoneId = Integer.parseInt(tablePhone.getValueAt(selectedRow, 0).toString());
                String phoneNumber = txtPhoneNumber.getText().trim();
                String lineType = comboLineType.getSelectedItem() != null ? comboLineType.getSelectedItem().toString() : "";

                if (phoneNumber.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Phone Number!");
                    return;
                }

                int ownerPersonId = Integer.parseInt(tablePhone.getValueAt(selectedRow, 1).toString());
                personPhones = ppf.getAllPersonPhone();
                if (personPhones != null) {
                    for (PersonPhone pp : personPhones) {
                        if (pp.getPersonPhoneId() != phoneId
                                && pp.getPersonId() == ownerPersonId
                                && phoneNumber.equals(pp.getPhoneNumber())) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This phone number already exists for this person!");
                            return;
                        }
                    }
                }

                PersonPhone updatedPhone = ppf.getPersonPhoneById(phoneId);
                updatedPhone.setPhoneNumber(phoneNumber);
                updatedPhone.setLineType(lineType.isEmpty() ? "Other" : lineType);

                ppf.updatePersonPhone(updatedPhone);
                loadPhoneTable(selectedPersonFilterId);
                loadPersonTable();
                lastSelectedTable = null;
                selectedPhoneId = -1;
                tablePhone.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Phone updated successfully!");

            } else if (lastSelectedTable == tableAdress) {
                int selectedRow = tableAdress.getSelectedRow();
                if (selectedRow == -1) return;

                int addressId = Integer.parseInt(tableAdress.getValueAt(selectedRow, 0).toString());
                String country = comboAddressCountry.getSelectedItem() != null ? comboAddressCountry.getSelectedItem().toString() : "";
                String postalCode = txtPassportNumber.getText().trim();
                String fullAddress = txtFullAddress.getText().trim();

                if (country.isEmpty() || fullAddress.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Country and Full Address!");
                    return;
                }

                int countryId = -1;
                if (countries != null) {
                    for (Country c : countries) {
                        if (c.getCountryName().equals(country)) {
                            countryId = c.getCountryId();
                            break;
                        }
                    }
                }

                int ownerPersonId = Integer.parseInt(tableAdress.getValueAt(selectedRow, 1).toString());
                personAddresses = paf.getAllPersonAddress();
                if (personAddresses != null) {
                    for (PersonAddress pa : personAddresses) {
                        boolean sameAddress = pa.getPersonAddressId() != addressId
                                && pa.getPersonId() == ownerPersonId
                                && pa.getCountryId() == countryId
                                && Objects.equals(pa.getPostalCode(), postalCode.isEmpty() ? null : postalCode)
                                && pa.getFullAddress().equalsIgnoreCase(fullAddress);
                        if (sameAddress) {
                            javax.swing.JOptionPane.showMessageDialog(this, "This address already exists for this person!");
                            return;
                        }
                    }
                }

                PersonAddress updatedAddress = paf.getPersonAddressById(addressId);
                updatedAddress.setCountryId(countryId);
                updatedAddress.setPostalCode(postalCode.isEmpty() ? null : postalCode);
                updatedAddress.setFullAddress(fullAddress);

                paf.updatePersonAddress(updatedAddress);
                loadAddressTable(selectedPersonFilterId);
                loadPersonTable();
                lastSelectedTable = null;
                selectedAddressId = -1;
                tableAdress.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Address updated successfully!");

            } else if (lastSelectedTable == tableEmployee) {
                int selectedRow = tableEmployee.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tableEmployee.getValueAt(selectedRow, 0).toString());
                String roleSel = comboRole.getSelectedItem() != null ? comboRole.getSelectedItem().toString() : "";
                String hireStr = txtHireDate.getText().trim();
                String salaryStr = txtSalary.getText().trim();

                if (roleSel.isEmpty() || hireStr.isEmpty() || salaryStr.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please fill Role, Hire Date and Salary!");
                    return;
                }

                int roleId = -1;
                if (roles != null) {
                    for (Role r : roles) {
                        if (r.getRoleName().equals(roleSel)) {
                            roleId = r.getRoleId();
                            break;
                        }
                    }
                }

                java.math.BigDecimal salary;
                try {
                    salary = new java.math.BigDecimal(salaryStr);
                } catch (NumberFormatException ex) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Salary must be a valid number!");
                    return;
                }
                if (salary.compareTo(java.math.BigDecimal.ZERO) <= 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Salary must be greater than 0!");
                    return;
                }

                Employee updatedEmployee = ef.getEmployeeById(personId);
                if (updatedEmployee == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Employee record not found!");
                    return;
                }
                updatedEmployee.setRoleId(roleId);
                updatedEmployee.setHireDate(java.sql.Date.valueOf(hireStr));
                updatedEmployee.setSalary(salary);

                ef.updateEmployee(updatedEmployee);
                loadEmployeeTable();
                lastSelectedTable = null;
                selectedEmployeePersonId = -1;
                tableEmployee.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Employee updated successfully!");

            } else if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) return;

                int crewId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());
                String taskDetails = jTextField1.getText().trim();
                if (taskDetails.isEmpty()) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Please enter Task Details!");
                    return;
                }

                VoyageCrew updatedCrew = vcf.getVoyageCrewById(crewId);
                if (updatedCrew == null) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Crew record not found!");
                    return;
                }
                updatedCrew.setTaskDetails(taskDetails);

                vcf.updateVoyageCrew(updatedCrew);
                loadCrewTable(selectedCrewVoyageId);
                lastSelectedTable = null;
                selectedCrewId = -1;
                tableVoyage.clearSelection();
                javax.swing.JOptionPane.showMessageDialog(this, "Crew task updated successfully!");
            }
        } catch (IllegalArgumentException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Date format error! Please use YYYY-MM-DD");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to toggle status!");
            return;
        }

        try {
            RoleFunctions rf = new RoleFunctions();
            PersonFunctions pf = new PersonFunctions();
            PersonPhoneFunctions ppf = new PersonPhoneFunctions();
            PersonAddressFunctions paf = new PersonAddressFunctions();
            EmployeeFunctions ef = new EmployeeFunctions();
            VoyageCrewFunctions vcf = new VoyageCrewFunctions();

            if (lastSelectedTable == tableRole) {
                int selectedRow = tableRole.getSelectedRow();
                if (selectedRow == -1) return;

                int roleId = Integer.parseInt(tableRole.getValueAt(selectedRow, 0).toString());
                Role selectedRole = rf.getRoleById(roleId);

                if (selectedRole != null) {
                    if (selectedRole.isActive()) rf.unactivateRole(roleId);
                    else rf.activateRole(roleId);
                }
                loadRoleTable();
                lastSelectedTable = null;
                selectedRoleId = -1;

            } else if (lastSelectedTable == tablePerson) {
                int selectedRow = tablePerson.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tablePerson.getValueAt(selectedRow, 0).toString());
                Person selectedPerson = pf.getPersonById(personId);

                if (selectedPerson != null) {
                    boolean makingActive = !selectedPerson.isActive();
                    if (makingActive) pf.activatePerson(personId);
                    else pf.unactivatePerson(personId);

                    personPhones = ppf.getAllPersonPhone();
                    if (personPhones != null) {
                        for (PersonPhone pp : personPhones) {
                            if (pp.getPersonId() == personId) {
                                if (makingActive) ppf.activatePersonPhone(pp.getPersonPhoneId());
                                else ppf.unactivatePersonPhone(pp.getPersonPhoneId());
                            }
                        }
                    }
                    personAddresses = paf.getAllPersonAddress();
                    if (personAddresses != null) {
                        for (PersonAddress pa : personAddresses) {
                            if (pa.getPersonId() == personId) {
                                if (makingActive) paf.activatePersonAddress(pa.getPersonAddressId());
                                else paf.unactivatePersonAddress(pa.getPersonAddressId());
                            }
                        }
                    }
                    employees = ef.getAllEmployee();
                    if (employees != null) {
                        for (Employee emp : employees) {
                            if (emp.getPersonId() == personId) {
                                if (makingActive) ef.activateEmployee(emp.getPersonId());
                                else ef.unactivateEmployee(emp.getPersonId());
                            }
                        }
                    }
                }
                selectedPersonFilterId = -1;
                selectedPhoneId = -1;
                selectedAddressId = -1;
                loadTables();
                lastSelectedTable = null;

            } else if (lastSelectedTable == tablePhone) {
                int selectedRow = tablePhone.getSelectedRow();
                if (selectedRow == -1) return;

                int phoneId = Integer.parseInt(tablePhone.getValueAt(selectedRow, 0).toString());
                PersonPhone selectedPhone = ppf.getPersonPhoneById(phoneId);

                if (selectedPhone != null) {
                    Person parentPerson = pf.getPersonById(selectedPhone.getPersonId());
                    if (parentPerson != null && !parentPerson.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent person is inactive.");
                        return;
                    }

                    if (selectedPhone.isActive()) ppf.unactivatePersonPhone(phoneId);
                    else ppf.activatePersonPhone(phoneId);
                }
                loadPhoneTable(selectedPersonFilterId);
                lastSelectedTable = null;
                selectedPhoneId = -1;

            } else if (lastSelectedTable == tableAdress) {
                int selectedRow = tableAdress.getSelectedRow();
                if (selectedRow == -1) return;

                int addressId = Integer.parseInt(tableAdress.getValueAt(selectedRow, 0).toString());
                PersonAddress selectedAddress = paf.getPersonAddressById(addressId);

                if (selectedAddress != null) {
                    Person parentPerson = pf.getPersonById(selectedAddress.getPersonId());
                    if (parentPerson != null && !parentPerson.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent person is inactive.");
                        return;
                    }

                    if (selectedAddress.isActive()) paf.unactivatePersonAddress(addressId);
                    else paf.activatePersonAddress(addressId);
                }
                loadAddressTable(selectedPersonFilterId);
                lastSelectedTable = null;
                selectedAddressId = -1;

            } else if (lastSelectedTable == tableEmployee) {
                int selectedRow = tableEmployee.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tableEmployee.getValueAt(selectedRow, 0).toString());
                Employee selectedEmployee = ef.getEmployeeById(personId);

                if (selectedEmployee != null) {
                    Person parentPerson = pf.getPersonById(personId);
                    if (parentPerson != null && !parentPerson.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent person is inactive.");
                        return;
                    }

                    if (selectedEmployee.isActive()) ef.unactivateEmployee(personId);
                    else ef.activateEmployee(personId);
                }
                loadEmployeeTable();
                lastSelectedTable = null;
                selectedEmployeePersonId = -1;

            } else if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) return;

                int crewId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());
                VoyageCrew selectedCrew = vcf.getVoyageCrewById(crewId);

                if (selectedCrew != null) {
                    VoyageFunctions vf = new VoyageFunctions();
                    Voyage v = vf.getVoyageById(selectedCrew.getVoyageId());
                    if (v != null && !v.isActive()) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Cannot toggle status! The parent voyage is inactive.");
                        return;
                    }

                    if (selectedCrew.isActive()) {
                        vcf.unactivateVoyageCrew(crewId);
                    } else {
                        Employee parentEmp = selectedCrew.getEmployeeId() != null
                                ? ef.getEmployeeById(selectedCrew.getEmployeeId()) : null;
                        if (parentEmp != null && !parentEmp.isActive()) {
                            javax.swing.JOptionPane.showMessageDialog(this, "Cannot activate! The parent employee is inactive.");
                            return;
                        }
                        vcf.activateVoyageCrew(crewId);
                    }
                }
                loadCrewTable(selectedCrewVoyageId);
                lastSelectedTable = null;
                selectedCrewId = -1;
            }
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void txtSalaryKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSalaryKeyReleased
        keepOnlyDigits(txtSalary);
    }//GEN-LAST:event_txtSalaryKeyReleased

    private void txtPassportNumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPassportNumberKeyReleased
        keepOnlyDigits(txtPassportNumber);
    }//GEN-LAST:event_txtPassportNumberKeyReleased

    private void txtPhoneNumberKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPhoneNumberKeyReleased
        keepOnlyDigits(txtPhoneNumber);
    }//GEN-LAST:event_txtPhoneNumberKeyReleased

    private void txtNationalId1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNationalId1KeyReleased
        keepOnlyDigits(txtNationalId1);
    }//GEN-LAST:event_txtNationalId1KeyReleased

    private void txtPassportNumber1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPassportNumber1KeyReleased
        keepOnlyDigits(txtPassportNumber1);
    }//GEN-LAST:event_txtPassportNumber1KeyReleased

    private void txtBirthDate1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBirthDate1KeyReleased
        keepOnlyDateChars(txtBirthDate1);
    }//GEN-LAST:event_txtBirthDate1KeyReleased

    private Boolean filterFrom(javax.swing.JCheckBox all, javax.swing.JCheckBox active, javax.swing.JCheckBox inactive) {
        if (active.isSelected()) {
            return Boolean.TRUE;
        }
        if (inactive.isSelected()) {
            return Boolean.FALSE;
        }
        return null;
    }

    private boolean matchesStatusFilter(boolean active, Boolean filter) {
        return filter == null || filter == active;
    }

    private Boolean roleFilter() {
        return filterFrom(checkAll, checkActive, checkInactive);
    }

    private Boolean personFilter() {
        return filterFrom(checkAll1, checkActive1, checkInactive1);
    }

    private Boolean crewFilter() {
        return filterFrom(checkAll2, checkActive2, checkInactive2);
    }

    private Boolean contactFilter() {
        return filterFrom(checkAll3, checkActive3, checkInactive3);
    }

    private Boolean employeeFilter() {
        return filterFrom(checkAll4, checkActive4, checkInactive4);
    }

    private int confirmDelete(String message) {
        return javax.swing.JOptionPane.showConfirmDialog(this, message,
                "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (lastSelectedTable == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a record to delete!");
            return;
        }

        try {
            RoleFunctions rf = new RoleFunctions();
            PersonFunctions pf = new PersonFunctions();
            PersonPhoneFunctions ppf = new PersonPhoneFunctions();
            PersonAddressFunctions paf = new PersonAddressFunctions();
            EmployeeFunctions ef = new EmployeeFunctions();
            VoyageCrewFunctions vcf = new VoyageCrewFunctions();

            if (lastSelectedTable == tableRole) {
                int selectedRow = tableRole.getSelectedRow();
                if (selectedRow == -1) return;

                int roleId = Integer.parseInt(tableRole.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this role?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                employees = ef.getAllEmployee();
                for (Employee emp : employees) {
                    if (emp.getRoleId() == roleId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This role is used by one or more employees.");
                        return;
                    }
                }

                rf.deleteRole(roleId);
                loadRoleTable();
                lastSelectedTable = null;
                selectedRoleId = -1;
                javax.swing.JOptionPane.showMessageDialog(this, "Role deleted successfully!");

            } else if (lastSelectedTable == tablePerson) {
                int selectedRow = tablePerson.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tablePerson.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this person?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                employees = ef.getAllEmployee();
                for (Employee emp : employees) {
                    if (emp.getPersonId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This person is an employee.");
                        return;
                    }
                }

                List<classes.Passenger> passengers = new functions.PassengerFunctions().getAllPassenger();
                for (classes.Passenger p : passengers) {
                    if (p.getPersonId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This person is a passenger.");
                        return;
                    }
                }

                List<classes.Admin> admins = new functions.AdminFunctions().getAllAdmin();
                for (classes.Admin a : admins) {
                    if (a.getPersonId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This person is an admin.");
                        return;
                    }
                }

                personPhones = ppf.getAllPersonPhone();
                for (PersonPhone pp : personPhones) {
                    if (pp.getPersonId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This person has phone records.");
                        return;
                    }
                }

                personAddresses = paf.getAllPersonAddress();
                for (PersonAddress pa : personAddresses) {
                    if (pa.getPersonId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This person has address records.");
                        return;
                    }
                }

                pf.deletePerson(personId);
                selectedPersonFilterId = -1;
                selectedPhoneId = -1;
                selectedAddressId = -1;
                loadTables();
                lastSelectedTable = null;
                javax.swing.JOptionPane.showMessageDialog(this, "Person deleted successfully!");

            } else if (lastSelectedTable == tablePhone) {
                int selectedRow = tablePhone.getSelectedRow();
                if (selectedRow == -1) return;

                int phoneId = Integer.parseInt(tablePhone.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this phone record?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                ppf.deletePersonPhone(phoneId);
                loadPhoneTable(selectedPersonFilterId);
                lastSelectedTable = null;
                selectedPhoneId = -1;
                javax.swing.JOptionPane.showMessageDialog(this, "Phone record deleted successfully!");

            } else if (lastSelectedTable == tableAdress) {
                int selectedRow = tableAdress.getSelectedRow();
                if (selectedRow == -1) return;

                int addressId = Integer.parseInt(tableAdress.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this address record?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                paf.deletePersonAddress(addressId);
                loadAddressTable(selectedPersonFilterId);
                lastSelectedTable = null;
                selectedAddressId = -1;
                javax.swing.JOptionPane.showMessageDialog(this, "Address record deleted successfully!");

            } else if (lastSelectedTable == tableEmployee) {
                int selectedRow = tableEmployee.getSelectedRow();
                if (selectedRow == -1) return;

                int personId = Integer.parseInt(tableEmployee.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this employee record?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                voyageCrews = vcf.getAllVoyageCrew();
                for (VoyageCrew vc : voyageCrews) {
                    if (vc.getEmployeeId() == personId) {
                        javax.swing.JOptionPane.showMessageDialog(this,
                                "Cannot delete! This employee has voyage crew assignments.");
                        return;
                    }
                }

                ef.deleteEmployee(personId);
                loadEmployeeTable();
                lastSelectedTable = null;
                selectedEmployeePersonId = -1;
                javax.swing.JOptionPane.showMessageDialog(this, "Employee record deleted successfully!");

            } else if (lastSelectedTable == tableVoyage) {
                int selectedRow = tableVoyage.getSelectedRow();
                if (selectedRow == -1) return;

                int crewId = Integer.parseInt(tableVoyage.getValueAt(selectedRow, 0).toString());

                if (confirmDelete("Are you sure you want to permanently delete this crew assignment?") != javax.swing.JOptionPane.YES_OPTION) {
                    return;
                }

                vcf.deleteVoyageCrew(crewId);
                loadCrewTable(selectedCrewVoyageId);
                lastSelectedTable = null;
                selectedCrewId = -1;
                javax.swing.JOptionPane.showMessageDialog(this, "Crew assignment deleted successfully!");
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
        loadRoleTable();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadRoleTable();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadRoleTable();
    }//GEN-LAST:event_checkInactiveActionPerformed

    private void checkAll1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAll1ActionPerformed
        checkAll1.setSelected(true);
        checkActive1.setSelected(false);
        checkInactive1.setSelected(false);
        loadPersonTable();
    }//GEN-LAST:event_checkAll1ActionPerformed

    private void checkActive1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActive1ActionPerformed
        checkActive1.setSelected(true);
        checkAll1.setSelected(false);
        checkInactive1.setSelected(false);
        loadPersonTable();
    }//GEN-LAST:event_checkActive1ActionPerformed

    private void checkInactive1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactive1ActionPerformed
        checkInactive1.setSelected(true);
        checkAll1.setSelected(false);
        checkActive1.setSelected(false);
        loadPersonTable();
    }//GEN-LAST:event_checkInactive1ActionPerformed

    private void checkAll2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAll2ActionPerformed
        checkAll2.setSelected(true);
        checkActive2.setSelected(false);
        checkInactive2.setSelected(false);
        loadCrewVoyageTable();
        loadCrewTable(selectedCrewVoyageId);
    }//GEN-LAST:event_checkAll2ActionPerformed

    private void checkActive2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActive2ActionPerformed
        checkActive2.setSelected(true);
        checkAll2.setSelected(false);
        checkInactive2.setSelected(false);
        loadCrewVoyageTable();
        loadCrewTable(selectedCrewVoyageId);
    }//GEN-LAST:event_checkActive2ActionPerformed

    private void checkInactive2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactive2ActionPerformed
        checkInactive2.setSelected(true);
        checkAll2.setSelected(false);
        checkActive2.setSelected(false);
        loadCrewVoyageTable();
        loadCrewTable(selectedCrewVoyageId);
    }//GEN-LAST:event_checkInactive2ActionPerformed

    private void checkAll3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAll3ActionPerformed
        checkAll3.setSelected(true);
        checkActive3.setSelected(false);
        checkInactive3.setSelected(false);
        loadPhoneTable(selectedPersonFilterId);
        loadAddressTable(selectedPersonFilterId);
    }//GEN-LAST:event_checkAll3ActionPerformed

    private void checkActive3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActive3ActionPerformed
        checkActive3.setSelected(true);
        checkAll3.setSelected(false);
        checkInactive3.setSelected(false);
        loadPhoneTable(selectedPersonFilterId);
        loadAddressTable(selectedPersonFilterId);
    }//GEN-LAST:event_checkActive3ActionPerformed

    private void checkInactive3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactive3ActionPerformed
        checkInactive3.setSelected(true);
        checkAll3.setSelected(false);
        checkActive3.setSelected(false);
        loadPhoneTable(selectedPersonFilterId);
        loadAddressTable(selectedPersonFilterId);
    }//GEN-LAST:event_checkInactive3ActionPerformed

    private void checkAll4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAll4ActionPerformed
        checkAll4.setSelected(true);
        checkActive4.setSelected(false);
        checkInactive4.setSelected(false);
        loadEmployeeTable();
    }//GEN-LAST:event_checkAll4ActionPerformed

    private void checkActive4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActive4ActionPerformed
        checkActive4.setSelected(true);
        checkAll4.setSelected(false);
        checkInactive4.setSelected(false);
        loadEmployeeTable();
    }//GEN-LAST:event_checkActive4ActionPerformed

    private void checkInactive4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactive4ActionPerformed
        checkInactive4.setSelected(true);
        checkAll4.setSelected(false);
        checkActive4.setSelected(false);
        loadEmployeeTable();
    }//GEN-LAST:event_checkInactive4ActionPerformed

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

        
        java.awt.EventQueue.invokeLater(() -> new HumanResourcesScreen().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnDelete;
    private javax.swing.JButton btnSoftDelete;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JCheckBox checkActive;
    private javax.swing.JCheckBox checkActive1;
    private javax.swing.JCheckBox checkActive2;
    private javax.swing.JCheckBox checkActive3;
    private javax.swing.JCheckBox checkActive4;
    private javax.swing.JCheckBox checkAll;
    private javax.swing.JCheckBox checkAll1;
    private javax.swing.JCheckBox checkAll2;
    private javax.swing.JCheckBox checkAll3;
    private javax.swing.JCheckBox checkAll4;
    private javax.swing.JCheckBox checkInactive;
    private javax.swing.JCheckBox checkInactive1;
    private javax.swing.JCheckBox checkInactive2;
    private javax.swing.JCheckBox checkInactive3;
    private javax.swing.JCheckBox checkInactive4;
    private javax.swing.JComboBox<String> comboAddressCountry;
    private javax.swing.JComboBox<String> comboGender1;
    private javax.swing.JComboBox<String> comboLineType;
    private javax.swing.JComboBox<String> comboNationality1;
    private javax.swing.JComboBox<String> comboRole;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTabbedPane tabbedPane;
    private javax.swing.JTable tableAdress;
    private javax.swing.JTable tableCrewVoyage;
    private javax.swing.JTable tableEmployee;
    private javax.swing.JTable tablePerson;
    private javax.swing.JTable tablePhone;
    private javax.swing.JTable tableRole;
    private javax.swing.JTable tableVoyage;
    private javax.swing.JFormattedTextField txtBirthDate1;
    private javax.swing.JTextField txtDepartment;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFirstName1;
    private javax.swing.JTextArea txtFullAddress;
    private javax.swing.JFormattedTextField txtHireDate;
    private javax.swing.JTextField txtLastName1;
    private javax.swing.JTextField txtNationalId1;
    private javax.swing.JTextField txtPassportNumber;
    private javax.swing.JTextField txtPassportNumber1;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtPhoneNumber;
    private javax.swing.JTextField txtRoleName;
    private javax.swing.JTextField txtSalary;
    // End of variables declaration//GEN-END:variables
}
