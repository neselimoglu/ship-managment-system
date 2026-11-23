/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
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

/**
 *
 * @author erens
 */
public class screenAdminAdder extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(screenAdminAdder.class.getName());
    private List<Country> countries;
    private int selectedAdminId = -1;
    private boolean accessDenied = false;

    /**
     * Creates new form screenAdminAdder
     */
    public screenAdminAdder() {
        initComponents();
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
            rows = database.selectAllMethodsCRUD.screenAdminAdmins(activeFilter());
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

            List<Object[]> rows = database.selectAllMethodsCRUD.screenAdminAdmins(activeFilter());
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
        if (!passport.isEmpty() && digitCount(passport) <= 10) {
            javax.swing.JOptionPane.showMessageDialog(this, "Passport number must contain more than 10 digits!");
            return false;
        }
        if (!nationalId.isEmpty() && digitCount(nationalId) <= 10) {
            javax.swing.JOptionPane.showMessageDialog(this, "National ID must contain more than 10 digits!");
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

            // Task 3: kendi level/status degisikligini engelle + son Super admini koru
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
        // TODO add your handling code here:
    }//GEN-LAST:event_txtAdminLevelKeyReleased

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tableAdmin = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnAdd = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnSoftDelete = new javax.swing.JButton();
        btnDelete = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        checkAll = new javax.swing.JCheckBox();
        checkActive = new javax.swing.JCheckBox();
        checkInactive = new javax.swing.JCheckBox();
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
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 70, 570, -1));

        jLabel1.setText("Voyages");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 30, -1, -1));

        btnAdd.setText("ADD");
        btnAdd.addActionListener(this::btnAddActionPerformed);
        getContentPane().add(btnAdd, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 560, -1, -1));

        btnUpdate.setText("UPDATE");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);
        getContentPane().add(btnUpdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 560, -1, -1));

        btnSoftDelete.setText("SOFT DELETE");
        btnSoftDelete.addActionListener(this::btnSoftDeleteActionPerformed);
        getContentPane().add(btnSoftDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 630, -1, -1));

        btnDelete.setText("DELETE");
        btnDelete.addActionListener(this::btnDeleteActionPerformed);
        getContentPane().add(btnDelete, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 630, -1, -1));

        jLabel7.setText("FILTER");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 180, 90, -1));

        checkAll.setText("ALL");
        checkAll.addActionListener(this::checkAllActionPerformed);
        getContentPane().add(checkAll, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 210, -1, -1));

        checkActive.setText("ACTIVE");
        checkActive.addActionListener(this::checkActiveActionPerformed);
        getContentPane().add(checkActive, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 250, -1, -1));

        checkInactive.setText("INACTIVE");
        checkInactive.addActionListener(this::checkInactiveActionPerformed);
        getContentPane().add(checkInactive, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 290, -1, -1));

        jLabel10.setText("First Name");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 100, -1, -1));
        getContentPane().add(txtFirstName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 100, 120, -1));

        jLabel11.setText("Last Name");
        getContentPane().add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 150, -1, -1));
        getContentPane().add(txtLastName1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 150, 120, -1));

        jLabel27.setText("Admin Level");
        getContentPane().add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 360, -1, -1));
        getContentPane().add(txtEmail, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 190, 120, -1));

        jLabel12.setText("National ID");
        getContentPane().add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 220, -1, -1));

        txtNationalId1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNationalId1KeyReleased(evt);
            }
        });
        getContentPane().add(txtNationalId1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 220, 120, -1));

        jLabel26.setText("Passaport ID");
        getContentPane().add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 260, -1, -1));

        txtPassportNumber1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtPassportNumber1KeyReleased(evt);
            }
        });
        getContentPane().add(txtPassportNumber1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 260, 120, -1));

        jLabel13.setText("Password");
        getContentPane().add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(870, 290, -1, -1));
        getContentPane().add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 290, 130, -1));

        jLabel14.setText("Birth Date");
        getContentPane().add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 320, -1, -1));

        txtBirthDate1.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBirthDate1KeyReleased(evt);
            }
        });
        getContentPane().add(txtBirthDate1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 320, 130, -1));

        jLabel16.setText("Nationality");
        getContentPane().add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 400, -1, -1));

        getContentPane().add(comboNationality1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 400, 110, -1));

        jLabel15.setText("Gender");
        getContentPane().add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 430, -1, -1));

        getContentPane().add(comboGender1, new org.netbeans.lib.awtextra.AbsoluteConstraints(1030, 430, 110, -1));

        jLabel28.setText("Email");
        getContentPane().add(jLabel28, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 190, -1, -1));

        txtAdminLevel.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtAdminLevelKeyReleased(evt);
            }
        });
        getContentPane().add(txtAdminLevel, new org.netbeans.lib.awtextra.AbsoluteConstraints(1020, 360, 120, -1));

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new screenAdminAdder().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAdd;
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
