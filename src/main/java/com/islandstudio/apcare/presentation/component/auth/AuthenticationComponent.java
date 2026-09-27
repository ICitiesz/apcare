/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.auth;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.ui.FlatTextBorder;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.*;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.view.shared.LandingView;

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
public class AuthenticationComponent extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainFrame mainFrame;
    private final LandingView landingView;

    /**
     * Creates new form AuthenticationComponent
     */
    public AuthenticationComponent() {
        this.mainFrame = null;
        this.landingView = null;

        initComponents();
        configureCustomComponent();
    }

    public AuthenticationComponent(MainFrame mainFrame, LandingView landingView) {
        this.mainFrame = mainFrame;
        this.landingView = landingView;

        initComponents();
        configureCustomComponent();
        debugQuickLogin(Role.ADMIN);
    }

    public void debugQuickLogin(Role role) {
        switch (role) {
            case ADMIN -> {
                authKeyField.setText("admin@hospital.com");
                passwordField.setText("P@ssw0rd");
            }

            case PATIENT -> {
                authKeyField.setText("950505145006");
                passwordField.setText("P@ssw0rd");
            }

            case DOCTOR -> {
                authKeyField.setText("john@hospital.com");
                passwordField.setText("P@ssw0rd");
            }

            case MEDICAL_MANAGER -> {
                authKeyField.setText("robert@hospital.com");
                passwordField.setText("P@ssw0rd");
            }
        }
    }

    @Override
    public void configureCustomComponent() {
        configureFont();
        setBackground(ColorPalette.ICE_GLASS);
        putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                AuthenticationComponent.this.landingView.getAuthDisplayPanel().setPreferredSize(AuthenticationComponent.this.getPreferredSize());
                revalidate();
                repaint();
            }
        });

        appBrandingLabel.setIcon(new ImageIcon(Objects.requireNonNull(this.getClass().getClassLoader().getResource("resources/icons/brand_logo@41.png"))));
        appBrandingLabel.setIconTextGap(10);
        sectionSeprator.setForeground(new Color(100, 100, 100, 128));
        authKeyField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "National ID (IC)"); // Default
        passwordField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Password");
        passwordField.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true");

        if (authKeyField.getBorder() instanceof FlatTextBorder flatTextBorder) {
            flatTextBorder.applyStyleProperty(ArcPalette.ARC_PROPERTY_TEXT, ArcPalette.ARC_12);
        }

        if (passwordField.getBorder() instanceof FlatTextBorder flatTextBorder) {
            flatTextBorder.applyStyleProperty(ArcPalette.ARC_PROPERTY_TEXT, ArcPalette.ARC_12);
        }

        registerLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                landingView.switchAuthView(PanelView.REGISTRATION_VIEW);
            }
        });
        authOptionLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                switchAuthOption(e);
            }
        });
    }

    private void configureFont() {
        appBrandingLabel.setFont(FontManager.getGendyRegular().deriveFont(36f));
        greetingLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(22f));
        greetingLabel2.setFont(FontManager.getGoogleSansRegular().deriveFont(14f));
        greetingLabel2.setForeground(ColorPalette.FOREST_GRAPHITE);

        authKeyField.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        authKeyField.setForeground(ColorPalette.POWDER_SKY);
        passwordField.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        passwordField.setForeground(ColorPalette.POWDER_SKY);

        registerLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f));
        authOptionLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f));
    }

    private void switchAuthOption(MouseEvent e) {
        if (e.getID() != MouseEvent.MOUSE_CLICKED) return;

        String loginBtnAction = loginBtn.getActionCommand();

        if (ActionCommand.validateAction(loginBtnAction, ActionCommand.LOGIN_AS_STAFF)) {
            /* From Login as Staff to Login as Patient */
            authKeyField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "National ID (IC)");

            authOptionLabel.setText("Are you a staff?");

            registerLabel.setVisible(true);
            filler3.setVisible(true);
            loginBtn.updateAction();
        } else if (ActionCommand.validateAction(loginBtnAction, loginBtnAction)) {
            /* From Login as Patient to Login as Staff */
            authKeyField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Email");

            authOptionLabel.setText("Are you a patient?");
            authOptionPanel.add(authOptionLabel, BorderLayout.CENTER);

            registerLabel.setVisible(false);
            filler3.setVisible(false);
            loginBtn.updateAction();
        }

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

        greetingPanel = new javax.swing.JPanel();
        appBrandingLabel = new javax.swing.JLabel();
        greetingGap1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 12), new java.awt.Dimension(0, 12), new java.awt.Dimension(0, 12));
        greetingLabel = new javax.swing.JLabel();
        greetingLabel2 = new javax.swing.JLabel();
        credentialPanel = new javax.swing.JPanel();
        authKeyField = new javax.swing.JTextField();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(10, 10), new java.awt.Dimension(10, 10), new java.awt.Dimension(10, 10));
        passwordField = new javax.swing.JPasswordField();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(15, 15), new java.awt.Dimension(15, 15), new java.awt.Dimension(15, 15));
        loginBtn = new LoginButton(mainFrame, this);
        sectionSeprator = new javax.swing.JSeparator();
        authOptionPanel = new javax.swing.JPanel();
        registerLabel = new javax.swing.JLabel();
        authOptionLabel = new javax.swing.JLabel();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(10, 0), new java.awt.Dimension(10, 0), new java.awt.Dimension(10, 32767));

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        setMinimumSize(new java.awt.Dimension(420, 326));
        setPreferredSize(new java.awt.Dimension(420, 344));
        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.PAGE_AXIS));

        greetingPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        greetingPanel.setMaximumSize(new java.awt.Dimension(220, 120));
        greetingPanel.setMinimumSize(new java.awt.Dimension(220, 120));
        greetingPanel.setOpaque(false);
        greetingPanel.setPreferredSize(new java.awt.Dimension(220, 120));
        greetingPanel.setLayout(new javax.swing.BoxLayout(greetingPanel, javax.swing.BoxLayout.PAGE_AXIS));

        appBrandingLabel.setBackground(new java.awt.Color(204, 204, 204));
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
        greetingPanel.add(greetingLabel);

        greetingLabel2.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        greetingLabel2.setForeground(new java.awt.Color(0, 0, 0));
        greetingLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        greetingLabel2.setText("Sign in to continue to APCare");
        greetingLabel2.setAlignmentX(0.5F);
        greetingPanel.add(greetingLabel2);

        add(greetingPanel);

        credentialPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 10, 0));
        credentialPanel.setOpaque(false);
        credentialPanel.setLayout(new javax.swing.BoxLayout(credentialPanel, javax.swing.BoxLayout.PAGE_AXIS));

        authKeyField.setMaximumSize(new java.awt.Dimension(300, 40));
        authKeyField.setMinimumSize(new java.awt.Dimension(68, 35));
        authKeyField.setPreferredSize(new java.awt.Dimension(300, 40));
        credentialPanel.add(authKeyField);
        credentialPanel.add(filler1);

        passwordField.setMaximumSize(new java.awt.Dimension(300, 40));
        passwordField.setMinimumSize(new java.awt.Dimension(68, 35));
        passwordField.setPreferredSize(new java.awt.Dimension(300, 40));
        credentialPanel.add(passwordField);
        credentialPanel.add(filler2);

        loginBtn.setText("Log In");
        loginBtn.setAlignmentX(0.5F);
        loginBtn.setMaximumSize(new java.awt.Dimension(150, 40));
        loginBtn.setMinimumSize(new java.awt.Dimension(76, 35));
        loginBtn.setPreferredSize(new java.awt.Dimension(150, 40));
        credentialPanel.add(loginBtn);

        add(credentialPanel);

        sectionSeprator.setForeground(new java.awt.Color(0, 0, 0));
        add(sectionSeprator);

        authOptionPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 80, 10, 80));
        authOptionPanel.setMinimumSize(new java.awt.Dimension(380, 36));
        authOptionPanel.setOpaque(false);
        authOptionPanel.setPreferredSize(new java.awt.Dimension(380, 36));
        authOptionPanel.setLayout(new java.awt.BorderLayout());

        registerLabel.setForeground(new java.awt.Color(0, 0, 0));
        registerLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        registerLabel.setText("Don't have account?");
        registerLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        registerLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        authOptionPanel.add(registerLabel, java.awt.BorderLayout.LINE_START);

        authOptionLabel.setForeground(new java.awt.Color(0, 0, 0));
        authOptionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        authOptionLabel.setText("Are you a staff?");
        authOptionLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        authOptionLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        authOptionPanel.add(authOptionLabel, java.awt.BorderLayout.LINE_END);
        authOptionPanel.add(filler3, java.awt.BorderLayout.CENTER);

        add(authOptionPanel);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appBrandingLabel;
    private javax.swing.JTextField authKeyField;
    private javax.swing.JLabel authOptionLabel;
    private javax.swing.JPanel authOptionPanel;
    private javax.swing.JPanel credentialPanel;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler greetingGap1;
    private javax.swing.JLabel greetingLabel;
    private javax.swing.JLabel greetingLabel2;
    private javax.swing.JPanel greetingPanel;
    private com.islandstudio.apcare.presentation.component.auth.LoginButton loginBtn;
    private javax.swing.JPasswordField passwordField;
    private javax.swing.JLabel registerLabel;
    private javax.swing.JSeparator sectionSeprator;
    // End of variables declaration//GEN-END:variables

    public String getAuthKey() {
        return authKeyField.getText();
    }

    public String getPassword() {
        return new String(passwordField.getPassword());
    }
}
