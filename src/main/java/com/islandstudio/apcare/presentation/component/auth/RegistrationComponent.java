/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.auth;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.presentation.view.shared.LandingView;
import com.islandstudio.apcare.result.UserResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Objects;

/**
 *
 * @author Aaron
 */
public class RegistrationComponent extends JPanel implements ComponentConfiguration {
    private final MainFrame mainFrame;
    private final LandingView landingView;

    /**
     * Creates new form AuthenticationComponent
     */
    public RegistrationComponent() {
        this.mainFrame = null;
        this.landingView = null;

        initComponents();
        configureCustomComponent();
    }

    public RegistrationComponent(MainFrame mainFrame, LandingView landingView) {
        this.mainFrame = mainFrame;
        this.landingView = landingView;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public Dimension getPreferredSize() {
        return getLayout().preferredLayoutSize(this);
    }

    @Override
    public void configureCustomComponent() {
        configureFont();
        setBackground(ColorPalette.ICE_GLASS);
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                RegistrationComponent.this.landingView.getAuthDisplayPanel().setPreferredSize(RegistrationComponent.this.getPreferredSize());
                revalidate();
                repaint();
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                fullNameFieldComponent.resetComponent();
                nationalIdFieldComponent.resetComponent();
                contactNumberFieldComponent.resetComponent();
                genderComboBoxFieldComponent.resetComponent();
                passwordFieldComponent.resetComponent();
                confirmPasswordFieldComponent.resetComponent();
            }
        });

        credentialPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                if (!RegistrationComponent.this.isShowing()) return;

                RegistrationComponent.this.revalidate();
                RegistrationComponent.this.repaint();

                RegistrationComponent.this.landingView.getAuthDisplayPanel().setPreferredSize(RegistrationComponent.this.getPreferredSize());
            }
        });

        appBrandingLabel.setIcon(new ImageIcon(Objects.requireNonNull(this.getClass().getClassLoader().getResource("resources/icons/brand_logo@41.png"))));
        appBrandingLabel.setIconTextGap(10);
        sectionSeparator.setForeground(new Color(100, 100, 100, 128));
        confirmPasswordFieldComponent.setPasswordFieldComponent(passwordFieldComponent);
        registerButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {
                fullNameFieldComponent,
                nationalIdFieldComponent,
                genderComboBoxFieldComponent,
                contactNumberFieldComponent,
                passwordFieldComponent,
                confirmPasswordFieldComponent
        }, () -> JOptionPane.showMessageDialog(mainFrame, "Please review your information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
        , () -> {
            String fullName = fullNameFieldComponent.getFieldValue();
            String nationalId = nationalIdFieldComponent.getFieldValue();
            String password = passwordFieldComponent.getFieldValue();
            String gender = genderComboBoxFieldComponent.getFieldValue();
            String contactNumber = contactNumberFieldComponent.getFieldValue();

            UserResult.CreateUserResult result = AppContext.getContext().getUserPersistenceHandler().createUser(
                    fullName,
                    nationalId,
                    Gender.valueOf(gender.replace(' ', '_').toUpperCase()),
                    contactNumber,
                    null,
                    password,
                    Role.PATIENT,
                    true
            );
                switch (result) {
                    case UserResult.CreateUserResult.Success(User user) -> {
                        if (user.getRole() != Role.PATIENT) {
                            JOptionPane.showMessageDialog(mainFrame, "An error occurred while trying to register you to the system. Please contact administrator for assistance.", "Registration Failed", JOptionPane.ERROR_MESSAGE);
                            return;
                        };

                        Patient patient = AppContext.getContext().getPatientPersistenceHandler().createPatient(user.getUserId(), null);

                        if (patient == null) {
                            JOptionPane.showMessageDialog(mainFrame, "An error occurred while trying to register you to the system. Please contact administrator for assistance.", "Registration Failed", JOptionPane.ERROR_MESSAGE);
                            return;
                        }

                        JOptionPane.showMessageDialog(mainFrame, "You have been registered successfully!", "Registration Success", JOptionPane.INFORMATION_MESSAGE);
                        landingView.switchAuthView(PanelView.AUTHENTICATION_VIEW);
                    }

                    case UserResult.CreateUserResult.UserAlreadyExistByEmail(_) -> {
                    }

                    case UserResult.CreateUserResult.UserAlreadyExistByNationalId(_) -> JOptionPane.showMessageDialog(mainFrame, "A user with this national ID already exists.", "Registration Failed", JOptionPane.ERROR_MESSAGE);

                    case UserResult.CreateUserResult.Error(_) -> JOptionPane.showMessageDialog(mainFrame, "An error occurred while trying to register you to the system. Please contact administrator for assistance.", "Registration Failed", JOptionPane.ERROR_MESSAGE);
                }
        });

        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int value = JOptionPane.showConfirmDialog(mainFrame, "Are you sure you want to switch to login? Any changes made will be lost.", "Switch to Login", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

                if (value != JOptionPane.YES_OPTION) return;

                landingView.switchAuthView(PanelView.AUTHENTICATION_VIEW);
            }
        });
    }

    private void configureFont() {
        appBrandingLabel.setFont(FontManager.getGendyRegular().deriveFont(36f));
        greetingLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(22f));
        greetingLabel2.setFont(FontManager.getGoogleSansRegular().deriveFont(14f));
        greetingLabel2.setForeground(ColorPalette.FOREST_GRAPHITE);
        loginLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(12.5f));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        genderButtonGroup = new javax.swing.ButtonGroup();
        greetingPanel = new javax.swing.JPanel();
        appBrandingLabel = new javax.swing.JLabel();
        greetingGap1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 12), new java.awt.Dimension(0, 12), new java.awt.Dimension(0, 12));
        greetingLabel = new javax.swing.JLabel();
        greetingLabel2 = new javax.swing.JLabel();
        credentialPanel = new javax.swing.JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return getLayout().preferredLayoutSize(this);
            }
        };
        fullNameFieldComponent = new com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent();
        nationalIdFieldComponent = new com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent();
        contactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent();
        genderComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent();
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent();
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent();
        authOptionPanel = new javax.swing.JPanel();
        registerButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(null, ActionCommand.REGISTER_AS_PATIENT);
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 12), new java.awt.Dimension(0, 12), new java.awt.Dimension(32767, 12));
        sectionSeparator = new javax.swing.JSeparator();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 15), new java.awt.Dimension(32767, 15));
        loginLabel = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setMaximumSize(new java.awt.Dimension(32787, 32787));
        setPreferredSize(new java.awt.Dimension(650, 430));
        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.PAGE_AXIS));

        greetingPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        greetingPanel.setMaximumSize(new java.awt.Dimension(220, 120));
        greetingPanel.setMinimumSize(new java.awt.Dimension(220, 120));
        greetingPanel.setOpaque(false);
        greetingPanel.setPreferredSize(new java.awt.Dimension(220, 120));
        greetingPanel.setLayout(new javax.swing.BoxLayout(greetingPanel, javax.swing.BoxLayout.PAGE_AXIS));

        appBrandingLabel.setFont(new java.awt.Font("Segoe UI", 0, 25)); // NOI18N
        appBrandingLabel.setForeground(new java.awt.Color(0, 0, 0));
        appBrandingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        appBrandingLabel.setText("APCare");
        appBrandingLabel.setAlignmentX(0.5F);
        greetingPanel.add(appBrandingLabel);
        greetingPanel.add(greetingGap1);

        greetingLabel.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        greetingLabel.setForeground(new java.awt.Color(0, 0, 0));
        greetingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        greetingLabel.setText("Welcome to APCare");
        greetingLabel.setAlignmentX(0.5F);
        greetingLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        greetingPanel.add(greetingLabel);

        greetingLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        greetingLabel2.setForeground(new java.awt.Color(0, 0, 0));
        greetingLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        greetingLabel2.setText("Register New Patient Account");
        greetingLabel2.setAlignmentX(0.5F);
        greetingLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        greetingPanel.add(greetingLabel2);
        greetingLabel2.getAccessibleContext().setAccessibleDescription("");

        add(greetingPanel);

        credentialPanel.setMaximumSize(new java.awt.Dimension(600, 32787));
        credentialPanel.setMinimumSize(new java.awt.Dimension(600, 100));
        credentialPanel.setOpaque(false);
        credentialPanel.setPreferredSize(new java.awt.Dimension(600, 100));

        fullNameFieldComponent.setMaximumSize(new java.awt.Dimension(230, 40));
        fullNameFieldComponent.setMinimumSize(new java.awt.Dimension(230, 40));
        fullNameFieldComponent.setPreferredSize(new java.awt.Dimension(230, 42));

        nationalIdFieldComponent.setMaximumSize(new java.awt.Dimension(230, 40));
        nationalIdFieldComponent.setMinimumSize(new java.awt.Dimension(230, 40));
        nationalIdFieldComponent.setPreferredSize(new java.awt.Dimension(230, 42));

        contactNumberFieldComponent.setMaximumSize(new java.awt.Dimension(280, 40));
        contactNumberFieldComponent.setMinimumSize(new java.awt.Dimension(280, 40));

        genderComboBoxFieldComponent.setMaximumSize(new java.awt.Dimension(180, 40));
        genderComboBoxFieldComponent.setMinimumSize(new java.awt.Dimension(180, 40));

        passwordFieldComponent.setMaximumSize(new java.awt.Dimension(280, 40));
        passwordFieldComponent.setMinimumSize(new java.awt.Dimension(280, 40));

        confirmPasswordFieldComponent.setMaximumSize(new java.awt.Dimension(280, 40));
        confirmPasswordFieldComponent.setMinimumSize(new java.awt.Dimension(280, 40));

        javax.swing.GroupLayout credentialPanelLayout = new javax.swing.GroupLayout(credentialPanel);
        credentialPanel.setLayout(credentialPanelLayout);
        credentialPanelLayout.setHorizontalGroup(
            credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, credentialPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(passwordFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        credentialPanelLayout.setVerticalGroup(
            credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(credentialPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(credentialPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, credentialPanelLayout.createSequentialGroup()
                        .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, credentialPanelLayout.createSequentialGroup()
                        .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        add(credentialPanel);

        authOptionPanel.setBackground(new java.awt.Color(153, 153, 153));
        authOptionPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        authOptionPanel.setMaximumSize(new java.awt.Dimension(500, 90));
        authOptionPanel.setMinimumSize(new java.awt.Dimension(200, 90));
        authOptionPanel.setOpaque(false);
        authOptionPanel.setPreferredSize(new java.awt.Dimension(380, 100));
        authOptionPanel.setLayout(new javax.swing.BoxLayout(authOptionPanel, javax.swing.BoxLayout.PAGE_AXIS));

        registerButton.setText("Register");
        registerButton.setAlignmentX(0.5F);
        registerButton.setMaximumSize(new java.awt.Dimension(150, 40));
        registerButton.setMinimumSize(new java.awt.Dimension(150, 40));
        registerButton.setPreferredSize(new java.awt.Dimension(150, 40));
        authOptionPanel.add(registerButton);
        authOptionPanel.add(filler1);

        sectionSeparator.setForeground(new java.awt.Color(0, 0, 0));
        sectionSeparator.setOpaque(true);
        authOptionPanel.add(sectionSeparator);
        authOptionPanel.add(filler2);

        loginLabel.setForeground(new java.awt.Color(0, 0, 0));
        loginLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        loginLabel.setText("Already have account?");
        loginLabel.setAlignmentX(0.5F);
        loginLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        loginLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        authOptionPanel.add(loginLabel);

        add(authOptionPanel);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appBrandingLabel;
    private javax.swing.JPanel authOptionPanel;
    private com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent confirmPasswordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent contactNumberFieldComponent;
    private javax.swing.JPanel credentialPanel;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent fullNameFieldComponent;
    private javax.swing.ButtonGroup genderButtonGroup;
    private com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent genderComboBoxFieldComponent;
    private javax.swing.Box.Filler greetingGap1;
    private javax.swing.JLabel greetingLabel;
    private javax.swing.JLabel greetingLabel2;
    private javax.swing.JPanel greetingPanel;
    private javax.swing.JLabel loginLabel;
    private com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent nationalIdFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent passwordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton registerButton;
    private javax.swing.JSeparator sectionSeparator;
    // End of variables declaration//GEN-END:variables
}
