/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package gui;

import classes.Person;
import classes.Passenger;
import classes.PassengerType;
import classes.PersonPhone;
import classes.PersonAddress;
import classes.Country;
import functions.PersonFunctions;
import functions.PassengerFunctions;
import functions.PassengerTypeFunctions;
import functions.PersonPhoneFunctions;
import functions.PersonAddressFunctions;
import functions.CountryFunctions;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.text.JTextComponent;

/**
 *
 * @author memin
 */
public class RegisterScreen extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegisterScreen.class.getName());

    /**
     * Creates new form RegisterScreen
     */
    
    private String previousScreen;
    private boolean profileMode;
    
    public RegisterScreen(String screenMode, String previousScreen) {
        initComponents();
        profileMode = !"Register".equals(screenMode);
        
        this.setLocationRelativeTo(null);
        
        this.previousScreen = previousScreen;
        // Ekranın hangi moda göre davranıcağını belirler
        if (screenMode.equals("Register"))
        {
            lblTitle.setText("Register");
            btnRegister.setText("Register");
            
            JTextComponent[] texts = {txtName, txtSurname, txtBirthDate, txtPassaportNumber, txtEmail, txtPassword, txtPhoneNumber, txtPostalCode, txtAreaAddress, txtNationalityID};
            
            for (JTextComponent text : texts)
            {
                text.setText(" ");
            }
            
            cBoxGender.setSelectedIndex(-1);
            cBoxNationality.setSelectedIndex(-1);
            cBoxLineType.setSelectedIndex(-1);
        }
        else
        {
            lblTitle.setText("Profile");
            btnRegister.setText("Update");
            
            // profil bilgilerini doldurma yeri
            txtName.setText("");
            txtSurname.setText("");
            cBoxGender.setSelectedItem("");
            txtBirthDate.setText("");
            cBoxNationality.setSelectedItem("");
            txtPassaportNumber.setText("");
            txtEmail.setText("");
            txtPassword.setText("");
            cBoxLineType.setSelectedItem("");
            txtPhoneNumber.setText("");
            txtPostalCode.setText("");
            txtCountry.setSelectedIndex(-1);
            txtAreaAddress.setText("");
            txtNationalityID.setText("");
        }

        loadNationalityCombo();
        loadLineTypeCombo();
        attachInputFilters();
        installPrompts();

        if (profileMode) {
            loadProfileData();
            refreshPromptStyles();
        }
    }

    private static final java.awt.Color PROMPT_COLOR = new java.awt.Color(110, 110, 110);
    private static final java.awt.Color INPUT_COLOR = new java.awt.Color(255, 255, 255);

    private void installPrompts() {
        installPrompt(txtName, "Enter your first name");
        installPrompt(txtSurname, "Enter your last name");
        installPrompt(txtBirthDate, "yyyy-MM-dd (e.g. 2000-01-15)");
        installPrompt(txtPassaportNumber, "Passport no - more than 10 digits");
        installPrompt(txtNationalityID, "National ID - more than 10 digits");
        installPrompt(txtEmail, "example@mail.com");
        installPrompt(txtPassword, "More than 4 digits");
        installPrompt(txtPhoneNumber, "Exactly 11 digits (e.g. 05321234567)");
        installPrompt(txtPostalCode, "Postal code");
        installPrompt(txtAreaAddress, "Full address");
    }

    private void installPrompt(JTextComponent field, String prompt) {
        field.putClientProperty("prompt", prompt);
        field.setForeground(PROMPT_COLOR);
        field.setText(prompt);
        field.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                if (prompt.equals(field.getText())) {
                    field.setText("");
                    field.setForeground(INPUT_COLOR);
                }
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                if (field.getText().trim().isEmpty()) {
                    field.setText(prompt);
                    field.setForeground(PROMPT_COLOR);
                }
            }
        });
    }

    private String fieldValue(JTextComponent field) {
        String text = field.getText();
        String prompt = (String) field.getClientProperty("prompt");
        if (prompt != null && prompt.equals(text)) {
            return "";
        }
        return text == null ? "" : text.trim();
    }

    private void refreshPromptStyles() {
        JTextComponent[] fields = {txtName, txtSurname, txtBirthDate, txtPassaportNumber,
            txtNationalityID, txtEmail, txtPassword, txtPhoneNumber, txtPostalCode,
            txtAreaAddress};
        for (JTextComponent f : fields) {
            String prompt = (String) f.getClientProperty("prompt");
            if (prompt == null) continue;
            if (f.getText().trim().isEmpty() || prompt.equals(f.getText())) {
                f.setText(prompt);
                f.setForeground(PROMPT_COLOR);
            } else {
                f.setForeground(INPUT_COLOR);
            }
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
        jPanel2 = new javax.swing.JPanel();
        lblTitle = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        txtPhoneNumber = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtSurname = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cBoxGender = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        txtBirthDate = new javax.swing.JTextField();
        cBoxNationality = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtPassaportNumber = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtEmail = new javax.swing.JTextField();
        txtPassword = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cBoxLineType = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        txtName = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtPostalCode = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtAreaAddress = new javax.swing.JTextArea();
        btnRegister = new javax.swing.JButton();
        btnBack = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        txtCountry = new javax.swing.JComboBox<>();
        txtNationalityID = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setPreferredSize(new java.awt.Dimension(1200, 730));

        jPanel1.setBackground(new java.awt.Color(51, 51, 51));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(38, 38, 38));
        jPanel2.setPreferredSize(new java.awt.Dimension(600, 700));

        lblTitle.setFont(new java.awt.Font("Segoe UI", 3, 36)); // NOI18N
        lblTitle.setForeground(new java.awt.Color(0, 102, 153));
        lblTitle.setText("Register");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Name :");

        txtPhoneNumber.setBackground(new java.awt.Color(51, 51, 51));
        txtPhoneNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPhoneNumber.setForeground(new java.awt.Color(255, 255, 255));
        txtPhoneNumber.setText("jTextField1");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Surname :");

        txtSurname.setBackground(new java.awt.Color(51, 51, 51));
        txtSurname.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtSurname.setForeground(new java.awt.Color(255, 255, 255));
        txtSurname.setText("jTextField1");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("Gender :");

        cBoxGender.setBackground(new java.awt.Color(51, 51, 51));
        cBoxGender.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxGender.setForeground(new java.awt.Color(255, 255, 255));
        cBoxGender.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Birth Date :");

        txtBirthDate.setBackground(new java.awt.Color(51, 51, 51));
        txtBirthDate.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtBirthDate.setForeground(new java.awt.Color(255, 255, 255));
        txtBirthDate.setText("jTextField1");

        cBoxNationality.setBackground(new java.awt.Color(51, 51, 51));
        cBoxNationality.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxNationality.setForeground(new java.awt.Color(255, 255, 255));

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("Nationality :");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Passaport Number :");

        txtPassaportNumber.setBackground(new java.awt.Color(51, 51, 51));
        txtPassaportNumber.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassaportNumber.setForeground(new java.awt.Color(255, 255, 255));
        txtPassaportNumber.setText("jTextField1");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Email :");

        txtEmail.setBackground(new java.awt.Color(51, 51, 51));
        txtEmail.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtEmail.setForeground(new java.awt.Color(255, 255, 255));
        txtEmail.setText("jTextField1");

        txtPassword.setBackground(new java.awt.Color(51, 51, 51));
        txtPassword.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPassword.setForeground(new java.awt.Color(255, 255, 255));
        txtPassword.setText("jTextField1");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Password :");

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jLabel9.setText("Line Type :");

        cBoxLineType.setBackground(new java.awt.Color(51, 51, 51));
        cBoxLineType.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        cBoxLineType.setForeground(new java.awt.Color(255, 255, 255));

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(255, 255, 255));
        jLabel10.setText("Phone Number :");

        txtName.setBackground(new java.awt.Color(51, 51, 51));
        txtName.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtName.setForeground(new java.awt.Color(255, 255, 255));
        txtName.setText("jTextField1");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));
        jLabel11.setText("Postal Code :");

        txtPostalCode.setBackground(new java.awt.Color(51, 51, 51));
        txtPostalCode.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtPostalCode.setForeground(new java.awt.Color(255, 255, 255));
        txtPostalCode.setText("jTextField1");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(255, 255, 255));
        jLabel12.setText("Address :");

        txtAreaAddress.setBackground(new java.awt.Color(51, 51, 51));
        txtAreaAddress.setColumns(20);
        txtAreaAddress.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtAreaAddress.setForeground(new java.awt.Color(255, 255, 255));
        txtAreaAddress.setLineWrap(true);
        txtAreaAddress.setRows(5);
        txtAreaAddress.setWrapStyleWord(true);
        jScrollPane2.setViewportView(txtAreaAddress);

        btnRegister.setBackground(new java.awt.Color(0, 102, 153));
        btnRegister.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnRegister.setForeground(new java.awt.Color(255, 255, 255));
        btnRegister.setText("Register");
        btnRegister.addActionListener(this::btnRegisterActionPerformed);

        btnBack.setText("Back");
        btnBack.addActionListener(this::btnBackActionPerformed);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Country :");

        txtCountry.setBackground(new java.awt.Color(51, 51, 51));
        txtCountry.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        txtCountry.setForeground(new java.awt.Color(255, 255, 255));

        txtNationalityID.setText("jTextField1");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(btnBack)
                        .addGap(114, 114, 114)
                        .addComponent(lblTitle)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                        .addGap(0, 35, Short.MAX_VALUE)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel13)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(txtCountry, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(btnRegister, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel1)
                                    .addGap(25, 25, 25)
                                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, 342, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createSequentialGroup()
                                    .addComponent(jLabel5)
                                    .addGap(18, 18, 18)
                                    .addComponent(cBoxNationality, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel12)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addGap(63, 63, 63)
                                        .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel6)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtPassaportNumber))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtSurname, javax.swing.GroupLayout.PREFERRED_SIZE, 338, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel3)
                                        .addGap(18, 18, 18)
                                        .addComponent(cBoxGender, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtBirthDate, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel8)
                                        .addGap(29, 29, 29)
                                        .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel9)
                                            .addGap(18, 18, 18)
                                            .addComponent(cBoxLineType, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel2Layout.createSequentialGroup()
                                            .addComponent(jLabel10)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(jLabel11)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(txtPostalCode, javax.swing.GroupLayout.PREFERRED_SIZE, 288, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                        .addGap(48, 48, 48))))
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(185, 185, 185)
                .addComponent(txtNationalityID, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBack)
                    .addComponent(lblTitle))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtSurname, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cBoxGender, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(txtBirthDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(cBoxNationality, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtPassaportNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtEmail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(cBoxLineType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtPhoneNumber, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11)
                    .addComponent(txtPostalCode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel13)
                    .addComponent(txtCountry, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 21, Short.MAX_VALUE)
                .addComponent(txtNationalityID, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32)
                .addComponent(btnRegister)
                .addGap(40, 40, 40))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 0, 530, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1200, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegisterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegisterActionPerformed

        String name = fieldValue(txtName);
        String surname = fieldValue(txtSurname);
        String gender = cBoxGender.getSelectedItem() != null ? cBoxGender.getSelectedItem().toString() : "";
        String birthDate = fieldValue(txtBirthDate);
        String nationality = cBoxNationality.getSelectedItem() != null ? cBoxNationality.getSelectedItem().toString() : "";
        String passportNumber = fieldValue(txtPassaportNumber);
        String nationalityId = fieldValue(txtNationalityID);
        String email = fieldValue(txtEmail);
        String password = fieldValue(txtPassword);
        String lineType = cBoxLineType.getSelectedItem() != null ? cBoxLineType.getSelectedItem().toString() : "";
        String phoneNumber = fieldValue(txtPhoneNumber);
        String postalCode = fieldValue(txtPostalCode);
        String country = txtCountry.getSelectedItem() != null ? txtCountry.getSelectedItem().toString().trim() : "";
        String address = fieldValue(txtAreaAddress);

        if (name.isEmpty() || surname.isEmpty() || gender.isEmpty() || birthDate.isEmpty()
                || nationality.isEmpty()
                || email.isEmpty() || password.isEmpty() || lineType.isEmpty()
                || phoneNumber.isEmpty() || postalCode.isEmpty() || country.isEmpty() || address.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields!");
            return;
        }

        if (passportNumber.isEmpty() && nationalityId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a passport number or a national ID!");
            return;
        }

        if (!email.contains("@")) {
            JOptionPane.showMessageDialog(this, "Please enter a valid email address!");
            return;
        }

        try {
            LocalDate.parse(birthDate);
        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this, "Birth date must be in yyyy-MM-dd format!");
            return;
        }

        if (digitCount(password) <= 4) {
            JOptionPane.showMessageDialog(this, "Password must contain more than 4 digits!");
            return;
        }

        if (phoneNumber.length() != 11 || digitCount(phoneNumber) != 11) {
            JOptionPane.showMessageDialog(this, "Phone number must contain exactly 11 digits!");
            return;
        }

        if (!passportNumber.isEmpty() && digitCount(passportNumber) <= 10) {
            JOptionPane.showMessageDialog(this, "Passport number must contain more than 10 digits!");
            return;
        }

        if (!nationalityId.isEmpty() && digitCount(nationalityId) <= 10) {
            JOptionPane.showMessageDialog(this, "Nationality ID must contain more than 10 digits!");
            return;
        }

        try {
            PersonFunctions pf = new PersonFunctions();

            Person emailOwner = pf.getPersonByEmail(email);
            if (emailOwner != null && (!profileMode || emailOwner.getPersonId() != MainScreen.currentUserId)) {
                JOptionPane.showMessageDialog(this, "This email is already registered!");
                return;
            }

            for (Person existing : pf.getAllPerson()) {
                if (profileMode && existing.getPersonId() == MainScreen.currentUserId) continue;
                boolean sameNationalId = !nationalityId.isEmpty() && nationalityId.equals(existing.getNationalId());
                boolean samePassport = !passportNumber.isEmpty() && passportNumber.equals(existing.getPassportNumber());
                if (sameNationalId || samePassport) {
                    JOptionPane.showMessageDialog(this, "This person is already registered!");
                    return;
                }
            }

            Integer nationalityCountryId = findCountryId(nationality);
            Integer addressCountryId = findCountryId(country);
            if (nationalityCountryId == null || addressCountryId == null) {
                JOptionPane.showMessageDialog(this, "Please select a valid nationality and enter a valid country!");
                return;
            }

            int personId;
            if (profileMode) {
                Person person = pf.getPersonById(MainScreen.currentUserId);
                if (person == null) {
                    JOptionPane.showMessageDialog(this, "Profile not found!");
                    return;
                }
                person.setFirstName(name);
                person.setLastName(surname);
                person.setGender(gender);
                person.setBirthDate(java.sql.Date.valueOf(birthDate));
                person.setNationalityId(nationalityCountryId);
                person.setNationalId(nationalityId);
                person.setPassportNumber(passportNumber);
                person.setEmail(email);
                person.setPassword(password);
                person.setIsActive(true);

                database.DatabaseConnection.beginTransaction();
                try {
                    pf.updatePerson(person);
                    personId = person.getPersonId();
                    updateOrCreatePhone(personId, phoneNumber, lineType);
                    updateOrCreateAddress(personId, addressCountryId, address, postalCode);
                    database.DatabaseConnection.commitTransaction();
                } catch (Exception txEx) {
                    database.DatabaseConnection.rollbackTransaction();
                    throw txEx;
                }

                JOptionPane.showMessageDialog(this, "Profile updated!");
                MainScreen screen = new MainScreen();
                screen.setVisible(true);
                this.dispose();
                return;
            }

            Person person = new Person();
            person.setFirstName(name);
            person.setLastName(surname);
            person.setGender(gender);
            person.setBirthDate(java.sql.Date.valueOf(birthDate));
            person.setNationalityId(nationalityCountryId);
            person.setNationalId(nationalityId);
            person.setPassportNumber(passportNumber);
            person.setEmail(email);
            person.setPassword(password);
            person.setIsActive(true);

            Passenger passenger = new Passenger();
            passenger.setPassengerTypeId(findDefaultPassengerTypeId());
            passenger.setIsActive(true);

            PersonPhone phone = new PersonPhone();
            phone.setPhoneNumber(phoneNumber);
            phone.setLineType(lineType);
            phone.setIsActive(true);

            PersonAddress personAddress = new PersonAddress();
            personAddress.setCountryId(addressCountryId);
            personAddress.setFullAddress(address);
            personAddress.setPostalCode(postalCode);
            personAddress.setIsActive(true);

            database.DatabaseConnection.beginTransaction();
            try {
                personId = new PersonFunctions().addPerson(person);
                passenger.setPersonId(personId);
                phone.setPersonId(personId);
                personAddress.setPersonId(personId);
                new PassengerFunctions().addPassenger(passenger);
                new PersonPhoneFunctions().addPersonPhone(phone);
                new PersonAddressFunctions().addPersonAddress(personAddress);
                database.DatabaseConnection.commitTransaction();
            } catch (Exception txEx) {
                database.DatabaseConnection.rollbackTransaction();
                throw txEx;
            }

            JOptionPane.showMessageDialog(this, "Registration successful!");

            LoginScreen screen = new LoginScreen();
            screen.setVisible(true);
            this.dispose();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    (profileMode ? "Update failed: " : "Registration failed: ") + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }//GEN-LAST:event_btnRegisterActionPerformed

    private void loadNationalityCombo() {
        try {
            for (Country country : new CountryFunctions().getAllCountry()) {
                if (country.isActive()) {
                    cBoxNationality.addItem(country.getCountryName());
                    if (txtCountry.getItemCount() == 0) txtCountry.addItem("");
                    txtCountry.addItem(country.getCountryName());
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading nationalities: " + e.getMessage());
        }
    }

    private void loadLineTypeCombo() {
        cBoxLineType.addItem("Mobile");
        cBoxLineType.addItem("Home");
        cBoxLineType.addItem("Work");
    }

    private void attachInputFilters() {
        attachDigitFilter(txtPassaportNumber);
        attachDigitFilter(txtNationalityID);
        attachDigitFilter(txtPhoneNumber);
        attachDigitFilter(txtPostalCode);
        attachDateFilter(txtBirthDate);
    }

    private void attachDigitFilter(javax.swing.text.JTextComponent component) {
        component.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar()) && !Character.isISOControl(e.getKeyChar())) {
                    e.consume();
                }
            }
        });
    }

    private void attachDateFilter(javax.swing.text.JTextComponent component) {
        component.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyTyped(java.awt.event.KeyEvent e) {
                char c = e.getKeyChar();
                if (!Character.isDigit(c) && c != '-' && !Character.isISOControl(c)) {
                    e.consume();
                }
            }
        });
    }

    private int digitCount(String s) {
        int count = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) count++;
        }
        return count;
    }

    private void loadProfileData() {
        try {
            Person person = new PersonFunctions().getPersonById(MainScreen.currentUserId);
            if (person == null) {
                JOptionPane.showMessageDialog(this, "Profile not found!");
                return;
            }

            txtName.setText(person.getFirstName() != null ? person.getFirstName() : "");
            txtSurname.setText(person.getLastName() != null ? person.getLastName() : "");
            if (person.getGender() != null) cBoxGender.setSelectedItem(person.getGender());
            if (person.getBirthDate() != null) txtBirthDate.setText(person.getBirthDate().toString());
            if (person.getNationalId() != null) txtNationalityID.setText(person.getNationalId());
            if (person.getPassportNumber() != null) txtPassaportNumber.setText(person.getPassportNumber());
            if (person.getEmail() != null) txtEmail.setText(person.getEmail());
            if (person.getPassword() != null) txtPassword.setText(person.getPassword());

            Country nationality = new CountryFunctions().getCountryById(person.getNationalityId());
            if (nationality != null) cBoxNationality.setSelectedItem(nationality.getCountryName());

            PersonPhone phone = findPersonPhone(MainScreen.currentUserId);
            if (phone != null) {
                txtPhoneNumber.setText(phone.getPhoneNumber() != null ? phone.getPhoneNumber() : "");
                if (phone.getLineType() != null) cBoxLineType.setSelectedItem(phone.getLineType());
            }

            PersonAddress addr = findPersonAddress(MainScreen.currentUserId);
            if (addr != null) {
                Country addrCountry = new CountryFunctions().getCountryById(addr.getCountryId());
                if (addrCountry != null) txtCountry.setSelectedItem(addrCountry.getCountryName());
                txtAreaAddress.setText(addr.getFullAddress() != null ? addr.getFullAddress() : "");
                txtPostalCode.setText(addr.getPostalCode() != null ? addr.getPostalCode() : "");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error loading profile: " + e.getMessage());
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
    }

    private PersonPhone findPersonPhone(int personId) {
        try {
            for (PersonPhone phone : new PersonPhoneFunctions().getAllPersonPhone()) {
                if (phone.getPersonId() == personId) return phone;
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private PersonAddress findPersonAddress(int personId) {
        try {
            for (PersonAddress addr : new PersonAddressFunctions().getAllPersonAddress()) {
                if (addr.getPersonId() == personId) return addr;
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private void updateOrCreatePhone(int personId, String phoneNumber, String lineType) throws java.sql.SQLException {
        PersonPhone phone = findPersonPhone(personId);
        if (phone != null) {
            phone.setPhoneNumber(phoneNumber);
            phone.setLineType(lineType);
            phone.setIsActive(true);
            new PersonPhoneFunctions().updatePersonPhone(phone);
        } else {
            phone = new PersonPhone();
            phone.setPersonId(personId);
            phone.setPhoneNumber(phoneNumber);
            phone.setLineType(lineType);
            phone.setIsActive(true);
            new PersonPhoneFunctions().addPersonPhone(phone);
        }
    }

    private void updateOrCreateAddress(int personId, int countryId, String fullAddress, String postalCode) throws java.sql.SQLException {
        PersonAddress addr = findPersonAddress(personId);
        if (addr != null) {
            addr.setCountryId(countryId);
            addr.setFullAddress(fullAddress);
            addr.setPostalCode(postalCode);
            addr.setIsActive(true);
            new PersonAddressFunctions().updatePersonAddress(addr);
        } else {
            addr = new PersonAddress();
            addr.setPersonId(personId);
            addr.setCountryId(countryId);
            addr.setFullAddress(fullAddress);
            addr.setPostalCode(postalCode);
            addr.setIsActive(true);
            new PersonAddressFunctions().addPersonAddress(addr);
        }
    }

    private Integer findCountryId(String countryName) {
        try {
            for (Country country : new CountryFunctions().getAllCountry()) {
                if (country.getCountryName() != null && country.getCountryName().equalsIgnoreCase(countryName)) {
                    return country.getCountryId();
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return null;
    }

    private int findDefaultPassengerTypeId() {
        try {
            List<PassengerType> types = new PassengerTypeFunctions().getAllPassengerType();
            for (PassengerType type : types) {
                if (type.isActive() && "Adult".equalsIgnoreCase(type.getTypeName())) {
                    return type.getPassengerTypeId();
                }
            }
            for (PassengerType type : types) {
                if (type.isActive()) {
                    return type.getPassengerTypeId();
                }
            }
        } catch (Exception e) {
            logger.log(java.util.logging.Level.SEVERE, null, e);
        }
        return 1;
    }

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackActionPerformed
        // TODO add your handling code here:
        
        // Geri tuşunun hangi ekrandan geldiğine göre davranışı
        if (previousScreen.equals("Login"))
        {
            LoginScreen screen = new LoginScreen();
            screen.setVisible(true);
            this.dispose();
        }
        else
        {
            MainScreen screen = new MainScreen();
            screen.setVisible(true);
            this.dispose();
        }
    }//GEN-LAST:event_btnBackActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new RegisterScreen("Register", "Login").setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBack;
    private javax.swing.JButton btnRegister;
    private javax.swing.JComboBox<String> cBoxGender;
    private javax.swing.JComboBox<String> cBoxLineType;
    private javax.swing.JComboBox<String> cBoxNationality;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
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
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JTextArea txtAreaAddress;
    private javax.swing.JTextField txtBirthDate;
    private javax.swing.JComboBox<String> txtCountry;
    private javax.swing.JTextField txtEmail;
    private javax.swing.JTextField txtName;
    private javax.swing.JTextField txtNationalityID;
    private javax.swing.JTextField txtPassaportNumber;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtPhoneNumber;
    private javax.swing.JTextField txtPostalCode;
    private javax.swing.JTextField txtSurname;
    // End of variables declaration//GEN-END:variables
}
