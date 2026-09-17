/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;

import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class DoctorManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    /**
     * Creates new form UserAccountManagementView
     */
    public DoctorManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public DoctorManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Doctors", () -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.DOCTOR_MANAGEMENT_VIEW));

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        doctorSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Doctor");
        setBackground(ColorPalette.DARK_NAVY_BLUE);

        doctorTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        searchDoctorPanel.setBackground(new Color(255, 0, 242));
        doctorListContentPanel.setBackground(new Color(253, 253, 253));

        configureUserListTable();
        configureUserStatisticPanel();

       //mainPanel.getContentDisplayComponent().registerNestedContentView(new UserDetailView(mainPanel, navSectionComponentHandler), PanelView.USER_DETAIL_VIEW);
        //mainPanel.getContentDisplayComponent().registerNestedContentView(new UserCreationView(mainPanel, navSectionComponentHandler), PanelView.USER_CREATION_VIEW);
    }

    private void configureUserStatisticPanel() {
        totalUserCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalAdminCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalDoctorCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalMedicalManagerCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPatientCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalUserCountPanel.setBackground(ColorPalette.LIGHT_FOREST_GRAPHITE);
        totalUserCountLabel.setForeground(ColorPalette.LIGHTER_FOREST_GRAPHITE);
        totalUserCount.setForeground(ColorPalette.LIGHTER_FOREST_GRAPHITE);

        totalAdminCountPanel.setBackground(ColorPalette.LIGHT_FOREST_GRAPHITE);

        totalDoctorCountPanel.setBackground(ColorPalette.LIGHT_FOREST_GRAPHITE);

        totalMedicalManagerCountPanel.setBackground(ColorPalette.LIGHT_FOREST_GRAPHITE);

        totalPatientCountPanel.setBackground(ColorPalette.LIGHT_FOREST_GRAPHITE);

        totalUserCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalUserCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalAdminCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalAdminCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalDoctorCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalDoctorCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalMedicalManagerCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalMedicalManagerCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPatientCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPatientCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        updateUserStatisticalPanel();
    }

    private void updateUserStatisticalPanel() {
        List<User> allUser = AppContext.getContext().getUserPersistenceHandler().getAll();

        totalUserCount.setText(String.valueOf(allUser.size()));
        totalAdminCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.ADMIN).count()));
        totalDoctorCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.DOCTOR).count()));
        totalMedicalManagerCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.MEDICAL_MANAGER).count()));
        totalPatientCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.PATIENT).count()));
    }

    private void configureUserListTable() {
        Dimension userListTableHeaderPrefSize = userListTable.getTableHeader().getPreferredSize();

        userListTableHeaderPrefSize.height = 35;

        userListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        userListTable.getTableHeader().setPreferredSize(userListTableHeaderPrefSize);
        userListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));

        if (userListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            Vector<?>[] rows = AppContext.getContext().getUserPersistenceHandler().getAll().stream().map(user -> {
                Vector<Object> vector = new Vector<>();

                vector.add(user.getFullName());
                vector.add(user.getRole());
                vector.add(user.getEmail());
                vector.add(user.isActive());

                return vector;
            }).toList().toArray(new Vector[0]);

            for (Vector<?> row : rows) {
                defaultTableModel.addRow(row);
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

        doctorTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        userTabHeading = new javax.swing.JLabel();
        userTabDesc = new javax.swing.JLabel();
        userStatisticPanel = new javax.swing.JPanel();
        totalUserCountPanel = new javax.swing.JPanel();
        totalUserCountLabel = new javax.swing.JLabel();
        totalUserCount = new javax.swing.JLabel();
        totalAdminCountPanel = new javax.swing.JPanel();
        totalAdminCountLabel = new javax.swing.JLabel();
        totalAdminCount = new javax.swing.JLabel();
        totalMedicalManagerCountPanel = new javax.swing.JPanel();
        totalMedicalManagerCountLabel = new javax.swing.JLabel();
        totalMedicalManagerCount = new javax.swing.JLabel();
        totalDoctorCountPanel = new javax.swing.JPanel();
        totalDoctorCountLabel = new javax.swing.JLabel();
        totalDoctorCount = new javax.swing.JLabel();
        totalPatientCountPanel = new javax.swing.JPanel();
        totalPatientCountLabel = new javax.swing.JLabel();
        totalPatientCount = new javax.swing.JLabel();
        doctorListContentPanel = new javax.swing.JPanel();
        searchDoctorPanel = new javax.swing.JPanel();
        doctorSearchField = new javax.swing.JTextField();
        doctorListScrollPane = new javax.swing.JScrollPane();
        userListTable = new javax.swing.JTable();

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userTabHeading.setText("Doctors");

        userTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userTabDesc.setText("Manage doctor account");

        javax.swing.GroupLayout doctorTabTitlePanelLayout = new javax.swing.GroupLayout(doctorTabTitlePanel);
        doctorTabTitlePanel.setLayout(doctorTabTitlePanelLayout);
        doctorTabTitlePanelLayout.setHorizontalGroup(
            doctorTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(doctorTabTitlePanelLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(doctorTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userTabDesc)
                    .addComponent(userTabHeading, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(doctorTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        doctorTabTitlePanelLayout.setVerticalGroup(
            doctorTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(doctorTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        userStatisticPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        userStatisticPanel.setOpaque(false);
        userStatisticPanel.setPreferredSize(new java.awt.Dimension(0, 120));
        userStatisticPanel.setLayout(new java.awt.GridLayout(1, 5, 15, 0));

        totalUserCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalUserCountPanel.setLayout(new java.awt.BorderLayout());

        totalUserCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalUserCountLabel.setText("Total User");
        totalUserCountPanel.add(totalUserCountLabel, java.awt.BorderLayout.PAGE_START);

        totalUserCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalUserCount.setText("0");
        totalUserCountPanel.add(totalUserCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalUserCountPanel);

        totalAdminCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalAdminCountPanel.setLayout(new java.awt.BorderLayout());

        totalAdminCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalAdminCountLabel.setText("Admin");
        totalAdminCountPanel.add(totalAdminCountLabel, java.awt.BorderLayout.PAGE_START);

        totalAdminCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalAdminCount.setText("0");
        totalAdminCountPanel.add(totalAdminCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalAdminCountPanel);

        totalMedicalManagerCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalMedicalManagerCountPanel.setLayout(new java.awt.BorderLayout());

        totalMedicalManagerCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalMedicalManagerCountLabel.setText("Medical Manager");
        totalMedicalManagerCountPanel.add(totalMedicalManagerCountLabel, java.awt.BorderLayout.PAGE_START);

        totalMedicalManagerCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalMedicalManagerCount.setText("0");
        totalMedicalManagerCountPanel.add(totalMedicalManagerCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalMedicalManagerCountPanel);

        totalDoctorCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalDoctorCountPanel.setLayout(new java.awt.BorderLayout());

        totalDoctorCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalDoctorCountLabel.setText("Doctor");
        totalDoctorCountPanel.add(totalDoctorCountLabel, java.awt.BorderLayout.PAGE_START);

        totalDoctorCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalDoctorCount.setText("0");
        totalDoctorCountPanel.add(totalDoctorCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalDoctorCountPanel);

        totalPatientCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPatientCountPanel.setLayout(new java.awt.BorderLayout());

        totalPatientCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPatientCountLabel.setText("Patient");
        totalPatientCountPanel.add(totalPatientCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPatientCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPatientCount.setText("0");
        totalPatientCountPanel.add(totalPatientCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalPatientCountPanel);

        doctorListContentPanel.setLayout(new javax.swing.BoxLayout(doctorListContentPanel, javax.swing.BoxLayout.PAGE_AXIS));

        doctorSearchField.setToolTipText("Search");
        doctorSearchField.addActionListener(this::doctorSearchFieldActionPerformed);

        javax.swing.GroupLayout searchDoctorPanelLayout = new javax.swing.GroupLayout(searchDoctorPanel);
        searchDoctorPanel.setLayout(searchDoctorPanelLayout);
        searchDoctorPanelLayout.setHorizontalGroup(
            searchDoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchDoctorPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(doctorSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(580, Short.MAX_VALUE))
        );
        searchDoctorPanelLayout.setVerticalGroup(
            searchDoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchDoctorPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(doctorSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        doctorListContentPanel.add(searchDoctorPanel);

        userListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Full Name", "Specialization", "Email"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        userListTable.setColumnSelectionAllowed(true);
        userListTable.setRowHeight(50);
        userListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        doctorListScrollPane.setViewportView(userListTable);
        userListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        doctorListContentPanel.add(doctorListScrollPane);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(doctorTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(doctorListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(doctorTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(doctorListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void doctorSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_doctorSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_doctorSearchFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel doctorListContentPanel;
    private javax.swing.JScrollPane doctorListScrollPane;
    private javax.swing.JTextField doctorSearchField;
    private javax.swing.JPanel doctorTabTitlePanel;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchDoctorPanel;
    private javax.swing.JLabel totalAdminCount;
    private javax.swing.JLabel totalAdminCountLabel;
    private javax.swing.JPanel totalAdminCountPanel;
    private javax.swing.JLabel totalDoctorCount;
    private javax.swing.JLabel totalDoctorCountLabel;
    private javax.swing.JPanel totalDoctorCountPanel;
    private javax.swing.JLabel totalMedicalManagerCount;
    private javax.swing.JLabel totalMedicalManagerCountLabel;
    private javax.swing.JPanel totalMedicalManagerCountPanel;
    private javax.swing.JLabel totalPatientCount;
    private javax.swing.JLabel totalPatientCountLabel;
    private javax.swing.JPanel totalPatientCountPanel;
    private javax.swing.JLabel totalUserCount;
    private javax.swing.JLabel totalUserCountLabel;
    private javax.swing.JPanel totalUserCountPanel;
    private javax.swing.JTable userListTable;
    private javax.swing.JPanel userStatisticPanel;
    private javax.swing.JLabel userTabDesc;
    private javax.swing.JLabel userTabHeading;
    // End of variables declaration//GEN-END:variables
}
