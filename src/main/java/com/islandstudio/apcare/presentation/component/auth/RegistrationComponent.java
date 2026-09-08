/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.auth;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.view.shared.LandingView;

import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

/**
 *
 * @author Aaron
 */
public class RegistrationComponent extends javax.swing.JPanel implements ComponentConfiguration {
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
    public void configureCustomComponent() {
        configureFont();
        setBackground(new Color(231, 231, 231, 128));
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                RegistrationComponent.this.landingView.getAuthDisplayPanel().setPreferredSize(RegistrationComponent.this.getPreferredSize());
                revalidate();
                repaint();
            }
        });

        confirmPasswordFieldComponent.setPasswordFieldComponent(passwordFieldComponent);
        registerButton.onRegister((_) -> new Boolean[] {
                fullNameFieldComponent.isFieldValid(),
                nationalIdFieldComponent2.isFieldValid(),
                genderComboBoxFieldComponent1.isFieldValid(),
                passwordFieldComponent.isFieldValid(),
                confirmPasswordFieldComponent.isFieldValid()
        });

        //sectionSeprator.setForeground(new Color(100, 100, 100, 128));
        //nationalIdField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "National ID (IC)"); // Default
        //confirmPasswordField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Password");

//        if (nationalIdField.getBorder() instanceof FlatTextBorder flatTextBorder) {
//            flatTextBorder.applyStyleProperty(ArcPalette.ARC_PROPERTY_TEXT, ArcPalette.ARC_12);
//        }

//        if (confirmPasswordField.getBorder() instanceof FlatTextBorder flatTextBorder) {
//            flatTextBorder.applyStyleProperty(ArcPalette.ARC_PROPERTY_TEXT, ArcPalette.ARC_12);
//        }

        loginLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                landingView.switchAuthView(PanelView.AUTHENTICATION_VIEW);
            }
        });
    }

    private void configureFont() {
        appBrandingLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(25f));
        greetingLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(22f));
        greetingLabel2.setFont(FontManager.getGoogleSansRegular().deriveFont(14f));
        greetingLabel2.setForeground(ColorPalette.FOREST_GRAPHITE);

        //nationalIdField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f));
        //confirmPasswordField.setFont(FontManager.getGoogleSansRegular().deriveFont(13f));

        loginLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(12.5f));
    }

    private void switchAuthOption(MouseEvent e) {
        if (e.getID() != MouseEvent.MOUSE_CLICKED) return;

        //String loginBtnAction = loginBtn.getActionCommand();

//        if (Action.validateAction(loginBtnAction, Action.LOGIN_AS_STAFF)) {
//            /* From Login as Staff to Login as Patient */
//            nationalIdField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "National ID (IC)");
//
//            authOptionLabel.setText("Are you a staff?");
//
//            registerLabel.setVisible(true);
//            filler3.setVisible(true);
//            loginBtn.updateAction();
//        } else if (Action.validateAction(loginBtnAction, loginBtnAction)) {
//            /* From Login as Patient to Login as Staff */
//            nationalIdField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Email");
//
//            authOptionLabel.setText("Are you a patient?");
//            authOptionPanel.add(authOptionLabel, BorderLayout.CENTER);
//
//            registerLabel.setVisible(false);
//            filler3.setVisible(false);
//            loginBtn.updateAction();
//        }

        revalidate();
        repaint();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        genderButtonGroup = new javax.swing.ButtonGroup();
        greetingPanel = new javax.swing.JPanel();
        appBrandingLabel = new javax.swing.JLabel();
        greetingGap1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 25), new java.awt.Dimension(0, 25), new java.awt.Dimension(0, 25));
        greetingLabel2 = new javax.swing.JLabel();
        greetingLabel = new javax.swing.JLabel();
        credentialPanel = new javax.swing.JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return getLayout().preferredLayoutSize(this);
            }
        };
        fullNameFieldComponent = new com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        nationalIdFieldComponent2 = new com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        genderComboBoxFieldComponent1 = new com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent();
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent();
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        registerButton = new RegisterButton(mainFrame);
        authOptionPanel = new javax.swing.JPanel();
        loginLabel = new javax.swing.JLabel();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setMinimumSize(new java.awt.Dimension(400, 600));
        setPreferredSize(new java.awt.Dimension(400, 600));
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
        appBrandingLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        greetingPanel.add(appBrandingLabel);
        greetingPanel.add(greetingGap1);

        greetingLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        greetingLabel2.setForeground(new java.awt.Color(0, 0, 0));
        greetingLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        greetingLabel2.setText("Register New Patient Account");
        greetingLabel2.setAlignmentX(0.5F);
        greetingLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        greetingPanel.add(greetingLabel2);
        greetingLabel2.getAccessibleContext().setAccessibleDescription("");

        greetingLabel.setFont(new java.awt.Font("Segoe UI", 0, 22)); // NOI18N
        greetingLabel.setForeground(new java.awt.Color(0, 0, 0));
        greetingLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        greetingLabel.setText("Welcome to APCare");
        greetingLabel.setAlignmentX(0.5F);
        greetingLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        greetingPanel.add(greetingLabel);

        add(greetingPanel);

        credentialPanel.setOpaque(false);
        credentialPanel.setPreferredSize(new java.awt.Dimension(10, 800));
        credentialPanel.setLayout(new java.awt.GridBagLayout());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.PAGE_START;
        credentialPanel.add(fullNameFieldComponent, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        credentialPanel.add(filler1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        credentialPanel.add(nationalIdFieldComponent2, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        credentialPanel.add(filler2, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        credentialPanel.add(genderComboBoxFieldComponent1, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        credentialPanel.add(filler3, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        credentialPanel.add(passwordFieldComponent, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        credentialPanel.add(filler4, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        credentialPanel.add(confirmPasswordFieldComponent, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        credentialPanel.add(filler5, gridBagConstraints);

        registerButton.setText("Register");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 10;
        credentialPanel.add(registerButton, gridBagConstraints);

        add(credentialPanel);

        authOptionPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        authOptionPanel.setMinimumSize(new java.awt.Dimension(380, 36));
        authOptionPanel.setOpaque(false);
        authOptionPanel.setPreferredSize(new java.awt.Dimension(380, 36));
        authOptionPanel.setLayout(new java.awt.BorderLayout());

        loginLabel.setForeground(new java.awt.Color(0, 0, 0));
        loginLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        loginLabel.setText("Already have account?");
        loginLabel.setAlignmentX(0.5F);
        loginLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        loginLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        authOptionPanel.add(loginLabel, java.awt.BorderLayout.CENTER);

        add(authOptionPanel);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appBrandingLabel;
    private javax.swing.JPanel authOptionPanel;
    private com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent confirmPasswordFieldComponent;
    private javax.swing.JPanel credentialPanel;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private javax.swing.Box.Filler filler5;
    private com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent fullNameFieldComponent;
    private javax.swing.ButtonGroup genderButtonGroup;
    private com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent genderComboBoxFieldComponent1;
    private javax.swing.Box.Filler greetingGap1;
    private javax.swing.JLabel greetingLabel;
    private javax.swing.JLabel greetingLabel2;
    private javax.swing.JPanel greetingPanel;
    private javax.swing.JLabel loginLabel;
    private com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent nationalIdFieldComponent2;
    private com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent passwordFieldComponent;
    private RegisterButton registerButton;
    // End of variables declaration//GEN-END:variables
}
