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

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class UserManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private User selectedUser;

    /**
     * Creates new form UserAccountManagementView
     */
    public UserManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public UserManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Users", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to User Management", JOptionPane.YES_NO_OPTION);

            if (value != JOptionPane.YES_OPTION) return false;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
            return true;
        });

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateUserStatisticalPanel();
                updateUserListTable(null);

                selectedUser = null;
                userSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        userSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search User");
        userSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        userSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        userSearchField.setForeground(ColorPalette.POWDER_SKY);
        userAddBtn.setForeground(ColorPalette.POWDER_SKY);
        userAddBtn.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        userAddBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        userTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        userTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        userTabHeading.setForeground(ColorPalette.POWDER_SKY);
        userTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        userListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        userListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configureUserListTable();
        configureUserStatisticPanel();

        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserDetailView(mainPanel, this, navSectionComponentHandler), PanelView.USER_DETAIL_VIEW);
        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserCreationView(mainPanel, navSectionComponentHandler), PanelView.USER_CREATION_VIEW);

        userAddBtn.addActionListener(_ -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_CREATION_VIEW));

        userListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = userListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedUserId = (String) userListTable.getValueAt(selectedRow, 0);

                selectedUser = AppContext.getContext().getUserPersistenceHandler().getById(selectedUserId);

                if (selectedUser == null) {
                    JOptionPane.showMessageDialog(UserManagementView.this, "Selected user not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_DETAIL_VIEW);
            }
        });

        userSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateUserListTable(userSearchField.getText());
            }
        });
    }

    public User getSelectedUser() {
        return selectedUser;
    }

    private void configureUserStatisticPanel() {
        totalUserCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalAdminCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalDoctorCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalMedicalManagerCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPatientCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalUserCountPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        totalUserCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalUserCount.setForeground(ColorPalette.POWDER_SKY);

        totalAdminCountPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        totalAdminCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalAdminCount.setForeground(ColorPalette.POWDER_SKY);

        totalDoctorCountPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        totalDoctorCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalDoctorCount.setForeground(ColorPalette.POWDER_SKY);

        totalMedicalManagerCountPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        totalMedicalManagerCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalMedicalManagerCount.setForeground(ColorPalette.POWDER_SKY);

        totalPatientCountPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        totalPatientCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPatientCount.setForeground(ColorPalette.POWDER_SKY);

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
        Dimension tableHeaderPrefSize = userListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        userListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        userListTable.setForeground(ColorPalette.POWDER_SKY);
        userListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        userListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        userListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        userListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        userListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        userListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updateUserListTable(String searchCriteria) {
        userListScrollPane.getVerticalScrollBar().setValue(0);

        if (userListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<User> allUsers = AppContext.getContext().getUserPersistenceHandler().getAll();

            if (searchCriteria != null && !searchCriteria.isBlank()) {
                allUsers = allUsers.stream()
                        .filter(user -> user.getFullName().toLowerCase().contains(searchCriteria.toLowerCase()) ||
                                (user.getEmail() != null && user.getEmail().toLowerCase().contains(searchCriteria.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allUsers.stream()
                    .map(user -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(user.getUserId());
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

        userTabTitlePanel = new javax.swing.JPanel();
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
        userListContentPanel = new javax.swing.JPanel();
        searchUserPanel = new javax.swing.JPanel();
        userSearchField = new javax.swing.JTextField();
        userAddBtn = new javax.swing.JButton();
        userListScrollPane = new javax.swing.JScrollPane();
        userListTable = new javax.swing.JTable();

        userTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userTabHeading.setText("Users");

        userTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userTabDesc.setText("Manage user account, account status");

        javax.swing.GroupLayout userTabTitlePanelLayout = new javax.swing.GroupLayout(userTabTitlePanel);
        userTabTitlePanel.setLayout(userTabTitlePanelLayout);
        userTabTitlePanelLayout.setHorizontalGroup(
            userTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(userTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userTabDesc)
                    .addComponent(userTabHeading, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(567, Short.MAX_VALUE))
            .addGroup(userTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        userTabTitlePanelLayout.setVerticalGroup(
            userTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userTabTitlePanelLayout.createSequentialGroup()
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

        searchUserPanel.setOpaque(false);

        userSearchField.setToolTipText("Search");
        userSearchField.setMinimumSize(new java.awt.Dimension(68, 40));
        userSearchField.setPreferredSize(new java.awt.Dimension(68, 40));

        userAddBtn.setText("Add User");
        userAddBtn.setIconTextGap(8);
        userAddBtn.setMaximumSize(new java.awt.Dimension(150, 35));
        userAddBtn.setMinimumSize(new java.awt.Dimension(150, 35));
        userAddBtn.setPreferredSize(new java.awt.Dimension(150, 35));

        javax.swing.GroupLayout searchUserPanelLayout = new javax.swing.GroupLayout(searchUserPanel);
        searchUserPanel.setLayout(searchUserPanelLayout);
        searchUserPanelLayout.setHorizontalGroup(
            searchUserPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchUserPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(userSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(userAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        searchUserPanelLayout.setVerticalGroup(
            searchUserPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchUserPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchUserPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(userSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(userAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        userListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Full Name", "Role", "Email", "Is Active"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        userListTable.setRowHeight(50);
        userListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        userListScrollPane.setViewportView(userListTable);
        userListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (userListTable.getColumnModel().getColumnCount() > 0) {
            userListTable.getColumnModel().getColumn(4).setResizable(false);
        }

        javax.swing.GroupLayout userListContentPanelLayout = new javax.swing.GroupLayout(userListContentPanel);
        userListContentPanel.setLayout(userListContentPanelLayout);
        userListContentPanelLayout.setHorizontalGroup(
            userListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchUserPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(userListScrollPane)
                .addGap(17, 17, 17))
        );
        userListContentPanelLayout.setVerticalGroup(
            userListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchUserPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 395, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(userTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(userListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(userTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(userListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchUserPanel;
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
    private javax.swing.JButton userAddBtn;
    private javax.swing.JPanel userListContentPanel;
    private javax.swing.JScrollPane userListScrollPane;
    private javax.swing.JTable userListTable;
    private javax.swing.JTextField userSearchField;
    private javax.swing.JPanel userStatisticPanel;
    private javax.swing.JLabel userTabDesc;
    private javax.swing.JLabel userTabHeading;
    private javax.swing.JPanel userTabTitlePanel;
    // End of variables declaration//GEN-END:variables
}
