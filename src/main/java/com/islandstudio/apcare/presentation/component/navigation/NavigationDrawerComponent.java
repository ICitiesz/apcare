/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.*;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/**
 *
 * @author Aaron
 */
public class NavigationDrawerComponent extends javax.swing.JPanel implements ComponentConfiguration {
    /*
     * Navigation drawer
     * Collapsed max width: 55 (Preferred size)
     * Expanded max width: 300 (Preferred size)
     *  */
    public static final int COLLAPSED_WIDTH = 55;
    public static final int EXPANDED_WIDTH = 300;

    private final MainFrame mainFrame;
    private final MainPanel mainPanel;
    private final NavigationDrawerToggleButton navDrawerToggleBtn;

    private boolean isNavDrawerToggle = false;

    /**
     * Creates new form NavigationDrawerNewComponent
     */
    public NavigationDrawerComponent() {
        this.mainFrame = null;
        this.mainPanel = null;
        this.navDrawerToggleBtn = null;

        initComponents();
    }

    public NavigationDrawerComponent(MainFrame mainFrame, MainPanel mainPanel) {
        this.mainFrame = mainFrame;
        this.mainPanel = mainPanel;
        this.navDrawerToggleBtn = new NavigationDrawerToggleButton();

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBorder(BorderFactory.createMatteBorder(0, 0, 0, 0, Color.BLACK));

        navBrandPanel.setBackground(ColorPalette.COSMIC_NAVY);
        navDrawerPanel.setBackground(ColorPalette.COSMIC_NAVY);
        navContentScrollPane.getViewport().setOpaque(false);

        userFullNameField.setFont(FontManager.getGoogleSansSemiBold().deriveFont(15f));
        userRoleLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));

        profileIconLabel.setIcon(new FlatSVGIcon("resources/icons/profile-circle-filled.svg", 50, 50));
        profileIconLabel.setForeground(ColorPalette.POWDER_SKY);
        userRoleLabel.setForeground(ColorPalette.POWDER_SKY);
        userRoleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 8,0));
        userFullNameField.setIconTextGap(20);
        userFullNameField.setForeground(ColorPalette.POWDER_SKY);
        userFullNameField.setBorder(BorderFactory.createEmptyBorder(8, 0, 0,0));

        logoutButton.setForeground(ColorPalette.POWDER_SKY);

        navDrawerToggleBtn.onToggle(this::toggleNavDrawer);
        mainPanel.getNavMenuOptionBar().setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        mainPanel.getNavMenuOptionBar().add(navDrawerToggleBtn);
        navContentPanel.setPreferredSize(new Dimension(COLLAPSED_WIDTH - 6, mainPanel.getMainLayeredPane().getHeight()));

        /* Configure brand label */
        navBrandLabel.setIcon(new ImageIcon(Objects.requireNonNull(this.getClass().getClassLoader().getResource("resources/icons/brand_logo.png"))));
        navBrandLabel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 30));
        navBrandLabel.setForeground(ColorPalette.POWDER_SKY);
        navBrandLabel.setFont(FontManager.getGendyRegular().deriveFont(36f));
        navBrandLabel.setHorizontalAlignment(SwingConstants.LEFT);
        navBrandLabel.setIconTextGap(30);

        /* Configure nav shade properties */
        navShadedPanel.setBackground(new Color(0, 0, 0, 128));
        navShadedPanel.setVisible(false);
        navShadedPanel.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        navShadedPanel.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        navShadedPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleNavDrawer();
            }
        });

        userProfilePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_PROFILE_VIEW);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                userProfilePanel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                highlightUserProfile(true);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                userProfilePanel.setCursor(Cursor.getDefaultCursor());
                highlightUserProfile(false);
            }
        });
    }

    private void highlightUserProfile(boolean highlight) {
        Map<String, Object> userProfileStyleMap = new HashMap<>(Map.ofEntries(
                Map.entry("background", ColorPalette.LIGHT_COSMIC_NAVY),
                Map.entry("arc", 15)
        ));

        if (!highlight) {
            userProfileStyleMap.remove("background");
            userProfileStyleMap.put("background", ColorPalette.COSMIC_NAVY);
        }

        userProfilePanel.putClientProperty(FlatClientProperties.STYLE, userProfileStyleMap);

        userProfilePanel.revalidate();
        userProfilePanel.repaint();
    }

    private void toggleNavDrawer() {
        int mainLayeredPaneWidth =  mainPanel.getMainLayeredPane().getWidth();
        int mainLayeredPaneHeight = mainPanel.getMainLayeredPane().getHeight();

        if (isNavDrawerToggle) {
            isNavDrawerToggle = false;
            navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, true, false);

            navDrawerPanel.setBounds(0, 0, COLLAPSED_WIDTH,  mainLayeredPaneHeight);
            navDrawerPanel.setPreferredSize(new Dimension(COLLAPSED_WIDTH, mainLayeredPaneHeight));
            navContentPanel.setPreferredSize(new Dimension(COLLAPSED_WIDTH - 6, navContentPanel.getHeight()));
            userProfileSectionPanel.setPreferredSize(new Dimension(COLLAPSED_WIDTH - 6, userProfilePanel.getHeight()));
            userProfileSubPanel.setVisible(false);
            navShadedPanel.setVisible(false);
        } else {
            isNavDrawerToggle = true;
            navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, false, true);

            navDrawerPanel.setBounds(0, 0, mainLayeredPaneWidth, mainLayeredPaneHeight);
            navDrawerPanel.setPreferredSize(new Dimension(EXPANDED_WIDTH, mainLayeredPaneHeight));
            navContentPanel.setPreferredSize(new Dimension(EXPANDED_WIDTH - 6, navContentPanel.getHeight()));
            userProfileSectionPanel.setPreferredSize(new Dimension(EXPANDED_WIDTH - 6, userProfilePanel.getHeight()));
            userProfileSubPanel.setVisible(true);
            navShadedPanel.setVisible(true);
        }

        revalidate();
        repaint();
    }

    public void updateProfileSectionDetail() {
        userFullNameField.setText(UserContext.getInstance().getCurrentActiveUser().getFullName());
        userRoleLabel.setText(UserContext.getInstance().getCurrentActiveUser().getRole().toString());
    }

    public void registerNavigation(Role role) {
        ArrayList<NavigationDrawerButton> navDrawerButtons = new ArrayList<>();

        switch (role) {
            case ADMIN -> {
                navDrawerButtons.add(new NavigationDrawerButton("Home", "resources/icons/home6-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_ADMIN_HOME_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.ADMIN_HOME_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Users", "resources/icons/users3-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_USER_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Medical Managers", "resources/icons/medical-kit-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_MEDICAL_MANAGER_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.MEDICAL_MANAGER_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Doctors", "resources/icons/stethoscope-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_DOCTOR_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.DOCTOR_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Patients", "resources/icons/health-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Insurance Companies", "resources/icons/shield-plus-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_INSURANCE_COMPANY_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Rooms", "resources/icons/bed-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_ROOM_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_MANAGEMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Payment", "resources/icons/bill-list-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PAYMENT_MANAGEMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PAYMENT_MANAGEMENT_VIEW))
                );

            }

            case DOCTOR -> {
                navDrawerButtons.add(new NavigationDrawerButton("Digital Prescription", "resources/icons/pills2-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_DIGITAL_PRESCRIPTION_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.DIGITAL_PRESCRIPTION_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Lab Request", "resources/icons/test-tube-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_LAB_REQUEST_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.LAB_REQUEST_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Log Vital Signs", "resources/icons/pulse-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_LOG_VITAL_SIGNS_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.LOG_VITAL_SIGNS_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Patient Medical Record", "resources/icons/clipboard-text-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_MEDICAL_RECORD_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_MEDICAL_RECORD_VIEW))
                );

            }

            case PATIENT -> {
                navDrawerButtons.add(new NavigationDrawerButton("Home", "resources/icons/home6-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_HOME_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_HOME_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Appointment", "resources/icons/calendar-days-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_APPOINTMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_APPOINTMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Feedback", "resources/icons/chat-line-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_FEEDBACK_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_FEEDBACK_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Payment", "resources/icons/money-wave-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_PAYMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_PAYMENT_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Medicine Record", "resources/icons/pill-jar2-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_PATIENT_MEDICINE_RECORD_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_MEDICINE_RECORD_VIEW))
                );
            }

            case MEDICAL_MANAGER -> {
                navDrawerButtons.add(new NavigationDrawerButton("Home", "resources/icons/home6-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_ADMIN_HOME_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.ADMIN_HOME_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Statistics", "resources/icons/chart-square-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_STATISTICS_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.STATISTICS_VIEW)
                        )
                );

                navDrawerButtons.add(new NavigationDrawerButton("Departments", "resources/icons/buildings-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_MEDICAL_MANAGER_DEPARTMENT_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.MEDICAL_MANAGER_DEPARTMENT_VIEW)
                        )
                );

                navDrawerButtons.add(new NavigationDrawerButton("Shift Roster", "resources/icons/calendar-outline.svg")
                        .onNavContentButtonPressed(ActionCommand.RENDER_SHIFT_ROSTER_VIEW, (_)
                                -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.SHIFT_ROSTER_VIEW)
                        )
                );


            }
        }

        /* Configure navigation content button registration */
        for (NavigationDrawerButton navDrawerBtn : navDrawerButtons) {
            navContentPanel.add(navDrawerBtn);
            navDrawerToggleBtn.attachPropertyChangeListener(navDrawerBtn);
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

        navDrawerPanel = new javax.swing.JPanel();
        navBrandPanel = new javax.swing.JPanel();
        navBrandLabel = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        navContentScrollPane = new javax.swing.JScrollPane();
        navContentPanel = new javax.swing.JPanel();
        userProfileSectionPanel = new javax.swing.JPanel();
        userProfilePanel = new javax.swing.JPanel();
        profileIconLabel = new javax.swing.JLabel();
        userProfileSubPanel = new javax.swing.JPanel();
        userFullNameField = new javax.swing.JLabel();
        userRoleLabel = new javax.swing.JLabel();
        logoutButton = new com.islandstudio.apcare.presentation.component.auth.LogoutButton(mainFrame);
        navShadedPanel = new javax.swing.JPanel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        setOpaque(false);
        setLayout(new java.awt.BorderLayout());

        navDrawerPanel.setPreferredSize(new java.awt.Dimension(55, 35));
        navDrawerPanel.setLayout(new javax.swing.BoxLayout(navDrawerPanel, javax.swing.BoxLayout.PAGE_AXIS));

        navBrandPanel.setMaximumSize(new java.awt.Dimension(32767, 60));
        navBrandPanel.setMinimumSize(new java.awt.Dimension(0, 60));
        navBrandPanel.setPreferredSize(new java.awt.Dimension(50, 60));

        navBrandLabel.setBackground(new java.awt.Color(204, 204, 204));
        navBrandLabel.setText("APCare");

        javax.swing.GroupLayout navBrandPanelLayout = new javax.swing.GroupLayout(navBrandPanel);
        navBrandPanel.setLayout(navBrandPanelLayout);
        navBrandPanelLayout.setHorizontalGroup(
            navBrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, navBrandPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(navBrandLabel)
                .addGap(285, 285, 285))
        );
        navBrandPanelLayout.setVerticalGroup(
            navBrandPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navBrandPanelLayout.createSequentialGroup()
                .addComponent(navBrandLabel)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        navDrawerPanel.add(navBrandPanel);

        jSeparator1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        navDrawerPanel.add(jSeparator1);

        navContentScrollPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        navContentScrollPane.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        navContentScrollPane.setViewportView(navContentPanel);

        navContentPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        navContentPanel.setOpaque(false);
        navContentPanel.setLayout(new javax.swing.BoxLayout(navContentPanel, javax.swing.BoxLayout.PAGE_AXIS));
        navContentScrollPane.setViewportView(navContentPanel);

        navDrawerPanel.add(navContentScrollPane);

        userProfileSectionPanel.setMaximumSize(new java.awt.Dimension(2147483647, 50));
        userProfileSectionPanel.setOpaque(false);
        userProfileSectionPanel.setPreferredSize(new java.awt.Dimension(0, 50));
        userProfileSectionPanel.setLayout(new javax.swing.BoxLayout(userProfileSectionPanel, javax.swing.BoxLayout.LINE_AXIS));

        userProfilePanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(0, 0, 0, 0));
        userProfilePanel.setOpaque(false);
        userProfilePanel.setLayout(new javax.swing.BoxLayout(userProfilePanel, javax.swing.BoxLayout.LINE_AXIS));

        profileIconLabel.setBackground(new java.awt.Color(0, 0, 0));
        profileIconLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        profileIconLabel.setMaximumSize(new java.awt.Dimension(55, 55));
        profileIconLabel.setMinimumSize(new java.awt.Dimension(55, 55));
        profileIconLabel.setPreferredSize(new java.awt.Dimension(55, 55));
        userProfilePanel.add(profileIconLabel);

        userProfileSubPanel.setOpaque(false);
        userProfileSubPanel.setLayout(new java.awt.BorderLayout());

        userFullNameField.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userFullNameField.setText("John Doe");
        userProfileSubPanel.add(userFullNameField, java.awt.BorderLayout.PAGE_START);

        userRoleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userRoleLabel.setText("Admin");
        userProfileSubPanel.add(userRoleLabel, java.awt.BorderLayout.PAGE_END);

        userProfilePanel.add(userProfileSubPanel);

        userProfileSectionPanel.add(userProfilePanel);
        userProfileSectionPanel.add(logoutButton);

        navDrawerPanel.add(userProfileSectionPanel);

        add(navDrawerPanel, java.awt.BorderLayout.LINE_START);

        javax.swing.GroupLayout navShadedPanelLayout = new javax.swing.GroupLayout(navShadedPanel);
        navShadedPanel.setLayout(navShadedPanelLayout);
        navShadedPanelLayout.setHorizontalGroup(
            navShadedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 569, Short.MAX_VALUE)
        );
        navShadedPanelLayout.setVerticalGroup(
            navShadedPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        add(navShadedPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JSeparator jSeparator1;
    private com.islandstudio.apcare.presentation.component.auth.LogoutButton logoutButton;
    private javax.swing.JLabel navBrandLabel;
    private javax.swing.JPanel navBrandPanel;
    private javax.swing.JPanel navContentPanel;
    private javax.swing.JScrollPane navContentScrollPane;
    private javax.swing.JPanel navDrawerPanel;
    private javax.swing.JPanel navShadedPanel;
    private javax.swing.JLabel profileIconLabel;
    private javax.swing.JLabel userFullNameField;
    private javax.swing.JPanel userProfilePanel;
    private javax.swing.JPanel userProfileSectionPanel;
    private javax.swing.JPanel userProfileSubPanel;
    private javax.swing.JLabel userRoleLabel;
    // End of variables declaration//GEN-END:variables
}
