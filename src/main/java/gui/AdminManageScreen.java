
package gui;

import classes.Admin;
import classes.Country;
import classes.Person;
import functions.AdminFunctions;
import functions.CountryFunctions;
import functions.PersonFunctions;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AdminManageScreen extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(AdminManageScreen.class.getName());
    private List<Country> countries;
    private int selectedAdminId = -1;
    private boolean accessDenied = false;

    
    public AdminManageScreen() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setResizable(false);
        if (!isSuperAdmin()) {
            accessDenied = true;
            javax.swing.JOptionPane.showMessageDialog(this,
                "Access denied! Only Super admins can access this screen.");
            dispose();
            return;
        }
        checkAll.setSelected(true);
        loadCombos();
        loadAdminTable();
        tableAdmin.setDefaultEditor(Object.class, null);
        tableAdmin.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int row = tableAdmin.rowAtPoint(evt.getPoint());
                if (row == -1) return;
                if (tableAdmin.isRowSelected(row) && Integer.parseInt(cell(tableAdmin, row, 0)) == selectedAdminId) {
                    tableAdmin.clearSelection();
                    selectedAdminId = -1;
                    clearFormFieldsOnly();
                } else {
                    selectedAdminId = Integer.parseInt(cell(tableAdmin, row, 0));
                    fillFormFromRow(row);
                }
            }
        });
    }

    @Override
    public void setVisible(boolean visible) {
        if (accessDenied) {
            return;
        }
        super.setVisible(visible);
    }

    private void fillFormFromRow(int row) {
        List<Object[]> rows = null;
        try {
            rows = database.SelectAllMethodsCRUD.screenAdminAdmins(activeFilter());
        } catch (Exception e) {
            return;
        }
        int id = Integer.parseInt(cell(tableAdmin, row, 0));
        for (Object[] r : rows) {
            if (((Number) r[0]).intValue() == id) {
                txtFirstName1.setText(String.valueOf(r[1]));
                txtLastName1.setText(String.valueOf(r[2]));
                txtEmail.setText(String.valueOf(r[3]));
                txtNationalId1.setText(r[4] == null ? "" : String.valueOf(r[4]));
                txtPassportNumber1.setText(r[5] == null ? "" : String.valueOf(r[5]));
                txtPassword.setText("");
                java.sql.Date bd = (java.sql.Date) r[7];
                txtBirthDate1.setText(bd == null ? "" : bd.toString());
                String nationality = String.valueOf(r[8]);
                for (int i = 0; i < comboNationality1.getItemCount(); i++) {
                    if (nationality.equalsIgnoreCase(comboNationality1.getItemAt(i))) {
                        comboNationality1.setSelectedIndex(i);
                        break;
                    }
                }
                comboGender1.setSelectedItem(String.valueOf(r[6]));
                txtAdminLevel.setText(String.valueOf(r[9]));
                break;
            }
        }
    }

    private void clearFormFieldsOnly() {
        txtFirstName1.setText("");
        txtLastName1.setText("");
        txtEmail.setText("");
        txtNationalId1.setText("");
        txtPassportNumber1.setText("");
        txtPassword.setText("");
        txtBirthDate1.setText("");
        txtAdminLevel.setText("");
        comboNationality1.setSelectedIndex(-1);
        comboGender1.setSelectedIndex(-1);
    }

    private void loadCombos() {
        try {
            countries = new CountryFunctions().getAllCountry();
            comboNationality1.removeAllItems();
            if (countries != null) {
                for (Country c : countries) {
                    if (c.isActive()) {
                        comboNationality1.addItem(c.getCountryName());
                    }
                }
            }
            comboNationality1.setSelectedIndex(-1);

            comboGender1.removeAllItems();
            comboGender1.addItem("Male");
            comboGender1.addItem("Female");
            comboGender1.setSelectedIndex(-1);
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading combos: " + e.getMessage());
        }
    }

    private void loadAdminTable() {
        try {
            javax.swing.table.DefaultTableModel model = new javax.swing.table.DefaultTableModel();
            model.setColumnIdentifiers(new String[]{"ID", "First Name", "Last Name", "Email", "Nationality", "Gender", "Birth Date", "Admin Level", "System Status"});

            List<Object[]> rows = database.SelectAllMethodsCRUD.screenAdminAdmins(activeFilter());
            for (Object[] row : rows) {
                model.addRow(new Object[]{
                    row[0], row[1], row[2], row[3], row[8],
                    row[6], String.valueOf(row[7]), row[9],
                    Boolean.TRUE.equals(row[10]) ? "Active" : "Inactive"
                });
            }
            tableAdmin.setModel(model);
            restoreSelection();
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error loading admins: " + e.getMessage());
        }
    }

    private void restoreSelection() {
        if (selectedAdminId == -1) return;
        for (int i = 0; i < tableAdmin.getRowCount(); i++) {
            if (Integer.parseInt(cell(tableAdmin, i, 0)) == selectedAdminId) {
                tableAdmin.setRowSelectionInterval(i, i);
                tableAdmin.scrollRectToVisible(tableAdmin.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private String cell(javax.swing.JTable table, int row, int col) {
        Object value = table.getValueAt(row, col);
        return value == null ? "" : value.toString();
    }

    private void selectRowById(int id) {
        for (int i = 0; i < tableAdmin.getRowCount(); i++) {
            if (Integer.parseInt(cell(tableAdmin, i, 0)) == id) {
                tableAdmin.setRowSelectionInterval(i, i);
                tableAdmin.scrollRectToVisible(tableAdmin.getCellRect(i, 0, true));
                break;
            }
        }
    }

    private Boolean activeFilter() {
        if (checkActive.isSelected()) {
            return Boolean.TRUE;
        }
        if (checkInactive.isSelected()) {
            return Boolean.FALSE;
        }
        return null;
    }

    private boolean isSuperAdmin() {
        try {
            Admin me = new AdminFunctions().getAdminById(MainScreen.currentUserId);
            return me != null && me.isActive() && "Super".equalsIgnoreCase(me.getAdminLevel());
        } catch (Exception e) {
            return false;
        }
    }

    private int countActiveSuperAdmins() throws Exception {
        int count = 0;
        for (Admin a : new AdminFunctions().getAllAdmin()) {
            if (a.isActive() && "Super".equalsIgnoreCase(a.getAdminLevel())) {
                count++;
            }
        }
        return count;
    }

    private void requireSuperAdmin() {
        if (!isSuperAdmin()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Only Super admins can manage admins!");
        }
    }

    private String fieldValue(javax.swing.text.JTextComponent field) {
        String v = field.getText();
        return v == null ? "" : v.trim();
    }

    private int digitCount(String s) {
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) count++;
        }
        return count;
    }

    private void keepOnlyDigits(javax.swing.text.JTextComponent field) {
        String text = field.getText();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch)) sb.append(ch);
        }
        String digits = sb.toString();
        int caret = Math.min(field.getCaretPosition(), digits.length());
        field.setText(digits);
        field.setCaretPosition(caret);
    }

    private void keepOnlyDateChars(javax.swing.text.JTextComponent field) {
        String text = field.getText();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (Character.isDigit(ch) || ch == '-') sb.append(ch);
        }
        String cleaned = sb.toString();
        int caret = Math.min(field.getCaretPosition(), cleaned.length());
        field.setText(cleaned);
        field.setCaretPosition(caret);
    }

    private Integer findCountryId(String countryName) {
        if (countries == null || countryName == null) return null;
        for (Country c : countries) {
            if (c.getCountryName() != null && c.getCountryName().equalsIgnoreCase(countryName.trim())) {
                return c.getCountryId();
            }
        }
        return null;
    }

    private void clearForm() {
        clearFormFieldsOnly();
        tableAdmin.clearSelection();
        selectedAdminId = -1;
    }

    private String[] readForm() {
        return new String[]{
            fieldValue(txtFirstName1),
            fieldValue(txtLastName1),
            fieldValue(txtEmail),
            fieldValue(txtNationalId1),
            fieldValue(txtPassportNumber1),
            new String(txtPassword.getPassword()).trim(),
            fieldValue(txtBirthDate1),
            comboNationality1.getSelectedItem() != null ? comboNationality1.getSelectedItem().toString() : "",
            comboGender1.getSelectedItem() != null ? comboGender1.getSelectedItem().toString() : "",
            fieldValue(txtAdminLevel)
        };
    }

    private boolean validateForm(String[] f, boolean requirePassword) {
        String name = f[0], surname = f[1], email = f[2], nationalId = f[3],
                passport = f[4], password = f[5], birthDate = f[6],
                nationality = f[7], gender = f[8], level = f[9];

        if (name.isEmpty() || surname.isEmpty() || email.isEmpty() || birthDate.isEmpty()
                || nationality.isEmpty() || gender.isEmpty() || level.isEmpty()
                || (requirePassword && password.isEmpty())) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return false;
        }
        if (passport.isEmpty() && nationalId.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a passport number or a national ID!");
            return false;
        }
        if (!functions.InputValidator.isValidEmail(email)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
            return false;
        }
        try {
            LocalDate.parse(birthDate);
        } catch (DateTimeParseException e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Birth date must be in yyyy-MM-dd format!");
            return false;
        }
        if (!password.isEmpty() && digitCount(password) <= 4) {
            javax.swing.JOptionPane.showMessageDialog(this, "Password must contain more than 4 digits!");
            return false;
        }
        if (!passport.isEmpty() && !passport.matches("\\d{11,50}")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Passport number must contain only digits (at least 11)!");
            return false;
        }
        if (!nationalId.isEmpty() && !nationalId.matches("\\d{11,50}")) {
            javax.swing.JOptionPane.showMessageDialog(this, "National ID must contain only digits (at least 11)!");
            return false;
        }
        if (findCountryId(nationality) == null) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select a valid nationality!");
            return false;
        }
        return true;
    }

    private void btnAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddActionPerformed
        if (!isSuperAdmin()) {
            requireSuperAdmin();
            return;
        }
        try {
            String[] f = readForm();
            if (!validateForm(f, true)) return;

            PersonFunctions pf = new PersonFunctions();
            if (pf.getPersonByEmail(f[2]) != null) {
                javax.swing.JOptionPane.showMessageDialog(this, "This email is already registered!");
                return;
            }
            for (Person existing : pf.getAllPerson()) {
                boolean sameNationalId = !f[3].isEmpty() && f[3].equals(existing.getNationalId());
                boolean samePassport = !f[4].isEmpty() && f[4].equals(existing.getPassportNumber());
                if (sameNationalId || samePassport) {
                    javax.swing.JOptionPane.showMessageDialog(this, "This person is already registered!");
                    return;
                }
            }

            Person person = new Person();
            person.setFirstName(f[0]);
            person.setLastName(f[1]);
            person.setGender(f[8]);
            person.setBirthDate(java.sql.Date.valueOf(f[6]));
            person.setNationalityId(findCountryId(f[7]));
            person.setNationalId(f[3].isEmpty() ? null : f[3]);
            person.setPassportNumber(f[4].isEmpty() ? null : f[4]);
            person.setEmail(f[2]);
            person.setPassword(f[5]);
            person.setIsActive(true);

            Admin admin = new Admin();
            admin.setAdminLevel(f[9]);
            admin.setIsActive(true);

            database.DatabaseConnection.beginTransaction();
            try {
                int personId = pf.addPerson(person);
                admin.setPersonId(personId);
                new AdminFunctions().addAdmin(admin);
                database.DatabaseConnection.commitTransaction();
            } catch (Exception txEx) {
                database.DatabaseConnection.rollbackTransaction();
                throw txEx;
            }

            clearForm();
            loadAdminTable();
            javax.swing.JOptionPane.showMessageDialog(this, "Admin added successfully!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnAddActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (!isSuperAdmin()) {
            requireSuperAdmin();
            return;
        }
        if (selectedAdminId == -1 || tableAdmin.getSelectedRow() == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an admin to update!");
            return;
        }
        try {
            String[] f = readForm();
            if (!validateForm(f, false)) return;

            PersonFunctions pf = new PersonFunctions();
            String email = f[2];
            Person emailOwner = pf.getPersonByEmail(email);
            if (emailOwner != null && emailOwner.getPersonId() != selectedAdminId) {
                javax.swing.JOptionPane.showMessageDialog(this, "This email is already registered!");
                return;
            }
            for (Person existing : pf.getAllPerson()) {
                if (existing.getPersonId() == selectedAdminId) continue;
                boolean sameNationalId = !f[3].isEmpty() && f[3].equals(existing.getNationalId());
                boolean samePassport = !f[4].isEmpty() && f[4].equals(existing.getPassportNumber());
                if (sameNationalId || samePassport) {
                    javax.swing.JOptionPane.showMessageDialog(this, "This person is already registered!");
                    return;
                }
            }

            Person person = pf.getPersonById(selectedAdminId);
            if (person == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Admin not found!");
                return;
            }
            person.setFirstName(f[0]);
            person.setLastName(f[1]);
            person.setGender(f[8]);
            person.setBirthDate(java.sql.Date.valueOf(f[6]));
            person.setNationalityId(findCountryId(f[7]));
            person.setNationalId(f[3].isEmpty() ? null : f[3]);
            person.setPassportNumber(f[4].isEmpty() ? null : f[4]);
            person.setEmail(email);
            if (!f[5].isEmpty()) {
                person.setPassword(f[5]);
            }

            Admin admin = new AdminFunctions().getAdminById(selectedAdminId);
            if (admin == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Admin record not found!");
                return;
            }

            if (selectedAdminId == MainScreen.currentUserId
                    && !f[9].equalsIgnoreCase(admin.getAdminLevel())) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "You cannot update your own status or admin level!");
                return;
            }
            boolean demotingSuper = admin.isActive()
                    && "Super".equalsIgnoreCase(admin.getAdminLevel())
                    && !"Super".equalsIgnoreCase(f[9]);
            if (demotingSuper && countActiveSuperAdmins() <= 1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Cannot demote the last active Super admin!");
                return;
            }

            admin.setAdminLevel(f[9]);

            database.DatabaseConnection.beginTransaction();
            try {
                pf.updatePerson(person);
                new AdminFunctions().updateAdmin(admin);
                database.DatabaseConnection.commitTransaction();
            } catch (Exception txEx) {
                database.DatabaseConnection.rollbackTransaction();
                throw txEx;
            }

            int updatedId = selectedAdminId;
            clearForm();
            loadAdminTable();
            selectedAdminId = updatedId;
            selectRowById(updatedId);
            javax.swing.JOptionPane.showMessageDialog(this, "Admin updated successfully!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnSoftDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSoftDeleteActionPerformed
        if (!isSuperAdmin()) {
            requireSuperAdmin();
            return;
        }
        if (selectedAdminId == -1 || tableAdmin.getSelectedRow() == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an admin!");
            return;
        }
        try {
            if (selectedAdminId == MainScreen.currentUserId) {
                javax.swing.JOptionPane.showMessageDialog(this, "You cannot deactivate your own admin account!");
                return;
            }

            Admin admin = new AdminFunctions().getAdminById(selectedAdminId);
            if (admin == null) {
                javax.swing.JOptionPane.showMessageDialog(this, "Admin not found!");
                return;
            }
            if (admin.isActive() && "Super".equalsIgnoreCase(admin.getAdminLevel())
                    && countActiveSuperAdmins() <= 1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Cannot deactivate the last active Super admin!");
                return;
            }

            database.DatabaseConnection.beginTransaction();
            try {
                if (admin.isActive()) {
                    new AdminFunctions().unactivateAdmin(selectedAdminId);
                    new PersonFunctions().unactivatePerson(selectedAdminId);
                } else {
                    new AdminFunctions().activateAdmin(selectedAdminId);
                    new PersonFunctions().activatePerson(selectedAdminId);
                }
                database.DatabaseConnection.commitTransaction();
            } catch (Exception txEx) {
                database.DatabaseConnection.rollbackTransaction();
                throw txEx;
            }

            loadAdminTable();
            javax.swing.JOptionPane.showMessageDialog(this, "Admin status updated!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSoftDeleteActionPerformed

    private void btnDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteActionPerformed
        if (!isSuperAdmin()) {
            requireSuperAdmin();
            return;
        }
        if (selectedAdminId == -1 || tableAdmin.getSelectedRow() == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Please select an admin to delete!");
            return;
        }
        try {
            if (selectedAdminId == MainScreen.currentUserId) {
                javax.swing.JOptionPane.showMessageDialog(this, "You cannot delete your own admin account!");
                return;
            }

            Admin targetAdmin = new AdminFunctions().getAdminById(selectedAdminId);
            if (targetAdmin != null && targetAdmin.isActive()
                    && "Super".equalsIgnoreCase(targetAdmin.getAdminLevel())
                    && countActiveSuperAdmins() <= 1) {
                javax.swing.JOptionPane.showMessageDialog(this,
                    "Cannot delete the last active Super admin!");
                return;
            }

            int confirm = javax.swing.JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to permanently delete this admin?",
                    "Confirm Delete", javax.swing.JOptionPane.YES_NO_OPTION,
                    javax.swing.JOptionPane.WARNING_MESSAGE);
            if (confirm != javax.swing.JOptionPane.YES_OPTION) {
                return;
            }

            new PersonFunctions().deletePerson(selectedAdminId);
            clearForm();
            loadAdminTable();
            javax.swing.JOptionPane.showMessageDialog(this, "Admin deleted successfully!");
        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnDeleteActionPerformed

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        AdminScreen screen = new AdminScreen();
        screen.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnBackActionPerformed

    private void checkAllActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkAllActionPerformed
        checkAll.setSelected(true);
        checkActive.setSelected(false);
        checkInactive.setSelected(false);
        loadAdminTable();
    }//GEN-LAST:event_checkAllActionPerformed

    private void checkActiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActiveActionPerformed
        checkActive.setSelected(true);
        checkAll.setSelected(false);
        checkInactive.setSelected(false);
        loadAdminTable();
    }//GEN-LAST:event_checkActiveActionPerformed

    private void checkInactiveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkInactiveActionPerformed
        checkInactive.setSelected(true);
        checkAll.setSelected(false);
        checkActive.setSelected(false);
        loadAdminTable();
    }//GEN-LAST:event_checkInactiveActionPerformed

    private void txtNationalId1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNationalId1KeyReleased
        keepOnlyDigits(txtNationalId1);
    }//GEN-LAST:event_txtNationalId1KeyReleased

    private void txtPassportNumber1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtPassportNumber1KeyReleased
        keepOnlyDigits(txtPassportNumber1);
    }//GEN-LAST:event_txtPassportNumber1KeyReleased

    private void txtBirthDate1KeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBirthDate1KeyReleased
        keepOnlyDateChars(txtBirthDate1);
    }//GEN-LAST:event_txtBirthDate1KeyReleased

    private void txtAdminLevelKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtAdminLevelKeyReleased
    }//GEN-LAST:event_txtAdminLevelKeyReleased

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnBack = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tableAdmin = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtFirstName1 = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtLastName1 = new javax.swing.JTextField();
        jLabel27 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtNationalId1 = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txtPassportNumber1 = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JPasswordField();
        jLabel14 = new javax.swing.JLabel();
        txtBirthDate1 = new javax.swing.JFormattedTextField();
        jLabel16 = new javax.swing.JLabel();
        comboNationality1 = new javax.swing.JComboBox<>();
        jLabel15 = new javax.swing.JLabel();
        comboGender1 = new javax.swing.JComboBox<>();
        jLabel28 = new javax.swing.JLabel();
        txtAdminLevel = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(1200, 700));

        jPanel1.setPreferredSize(new java.awt.Dimension(1200, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(19, 41, 61));
        jPanel2.setPreferredSize(new java.awt.Dimension(200, 700));

        btnBack.setBackground(new java.awt.Color(19, 41, 61));
        btnBack.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        btnBack.setForeground(new java.awt.Color(255, 255, 255));
        btnBack.setText("↩");
        btnBack.setFocusPainted(false);
        btnBack.addActionListener(this::btnBackActionPerformed);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("FILTER");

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

        btnAdd.setBackground(new java.awt.Color(32, 150, 95));
        btnAdd.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        btnAdd.setForeground(new java.awt.Color(255, 255, 255));
        btnAdd.setText("✚ Add");
        btnAdd.addActionListener(this::btnAddActionPerformed);

        btnUpdate.setBackground(new java.awt.Color(36, 123, 160));
        btnUpdate.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        btnUpdate.setForeground(new java.awt.Color(255, 255, 255));
        btnUpdate.setText("✎ Update");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        btnSoftDelete.setBackground(new java.awt.Color(210, 130, 40));
        btnSoftDelete.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        btnSoftDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnSoftDelete.setText("<html><center>⊘ Soft<br>Delete</center></html>");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);

        btnDelete.setBackground(new java.awt.Color(205, 65, 75));
        btnDelete.setFont(new java.awt.Font("Segoe UI Symbol", 0, 18)); // NOI18N
        btnDelete.setForeground(new java.awt.Color(255, 255, 255));
        btnDelete.setText("✖ Delete");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnDelete, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnUpdate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(checkAll)
                    .addComponent(checkActive)
                    .addComponent(checkInactive)
                    .addComponent(btnSoftDelete)
                    .addComponent(btnAdd, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnBack, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(49, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(btnBack)
                .addGap(59, 59, 59)
                .addComponent(jLabel7)
                .addGap(5, 5, 5)
                .addComponent(checkAll)
                .addGap(11, 11, 11)
                .addComponent(checkActive)
                .addGap(11, 11, 11)
                .addComponent(checkInactive)
                .addGap(64, 64, 64)
                .addComponent(btnAdd)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnSoftDelete, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnDelete)
                .addContainerGap(171, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        jPanel3.setBackground(new java.awt.Color(232, 241, 242));
        jPanel3.setPreferredSize(new java.awt.Dimension(1000, 700));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tableAdmin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tableAdmin.setForeground(new java.awt.Color(19, 41, 61));
        tableAdmin.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tableAdmin);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 940, 450));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(19, 41, 61));
        jLabel1.setText("Admins");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 90, -1));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(19, 41, 61));
        jLabel10.setText("First Name");
        jPanel3.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 550, -1, -1));

        txtFirstName1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtFirstName1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtFirstName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 550, 160, -1));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(19, 41, 61));
        jLabel11.setText("Last Name");
        jPanel3.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 590, -1, -1));

        txtLastName1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtLastName1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtLastName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 590, 160, -1));

        jLabel27.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(19, 41, 61));
        jLabel27.setText("Admin Level");
        jPanel3.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 580, -1, -1));

        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 630, 160, -1));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(19, 41, 61));
        jLabel12.setText("National ID");
        jPanel3.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 550, -1, -1));

        txtNationalId1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtNationalId1.setForeground(new java.awt.Color(19, 41, 61));
        txtNationalId1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNationalId1KeyReleased(evt);
            }
        });
        jPanel3.add(txtNationalId1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 550, 130, -1));

        jLabel26.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(19, 41, 61));
        jLabel26.setText("Passaport ID");
        jPanel3.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 590, -1, -1));

        txtPassportNumber1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassportNumber1.setForeground(new java.awt.Color(19, 41, 61));
        txtPassportNumber1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPassportNumber1KeyReleased(evt);
            }
        });
        jPanel3.add(txtPassportNumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 590, 130, -1));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(19, 41, 61));
        jLabel13.setText("Password");
        jPanel3.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 630, -1, -1));

        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 630, 130, -1));

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(19, 41, 61));
        jLabel14.setText("Birth Date");
        jPanel3.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 540, -1, -1));

        txtBirthDate1.setForeground(new java.awt.Color(19, 41, 61));
        txtBirthDate1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtBirthDate1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBirthDate1KeyReleased(evt);
            }
        });
        jPanel3.add(txtBirthDate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 540, 130, -1));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(19, 41, 61));
        jLabel16.setText("Nationality");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 620, -1, 20));

        comboNationality1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboNationality1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboNationality1, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 620, 130, 30));

        jLabel15.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel15.setForeground(new java.awt.Color(19, 41, 61));
        jLabel15.setText("Gender");
        jPanel3.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(690, 650, -1, -1));

        comboGender1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        comboGender1.setForeground(new java.awt.Color(19, 41, 61));
        jPanel3.add(comboGender1, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 660, 130, -1));

        jLabel28.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(19, 41, 61));
        jLabel28.setText("Email");
        jPanel3.add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 630, -1, -1));

        txtAdminLevel.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtAdminLevel.setForeground(new java.awt.Color(19, 41, 61));
        txtAdminLevel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtAdminLevelKeyReleased(evt);
            }
        });
        jPanel3.add(txtAdminLevel, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 580, 130, -1));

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

        
        java.awt.EventQueue.invokeLater(() -> new AdminManageScreen().setVisible(true));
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
    private javax.swing.JComboBox<String> comboGender1;
    private javax.swing.JComboBox<String> comboNationality1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tableAdmin;
    private javax.swing.JTextField txtAdminLevel;
    private javax.swing.JFormattedTextField txtBirthDate1;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtFirstName1;
    private javax.swing.JTextField txtLastName1;
    private javax.swing.JTextField txtNationalId1;
    private javax.swing.JTextField txtPassportNumber1;
    private javax.swing.JPasswordField txtPassword;
    // End of variables declaration//GEN-END:variables
}
