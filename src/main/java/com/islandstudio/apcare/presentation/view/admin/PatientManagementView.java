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
import com.islandstudio.apcare.entity.domain.Patient;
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
public class PatientManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private Patient selectedPatient;

    /**
     * Creates new form UserAccountManagementView
     */
    public PatientManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public PatientManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Patients", () -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_MANAGEMENT_VIEW));

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updatePatientListTable(null);

                searchPatientPanel = null;
                patientSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        patientSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Patient");
        setBackground(ColorPalette.DARK_NAVY_BLUE);

        userTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        searchPatientPanel.setBackground(new Color(255, 0, 242));
        patientListContentPanel.setBackground(new Color(253, 253, 253));

        configureUserListTable();
        configureUserStatisticPanel();

//        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserDetailView(mainPanel, this, navSectionComponentHandler), PanelView.USER_DETAIL_VIEW);
//        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserCreationView(mainPanel, navSectionComponentHandler), PanelView.USER_CREATION_VIEW);

        patientListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = patientListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedPatientId = (String) patientListTable.getValueAt(selectedRow, 0);

                selectedPatient = AppContext.getContext().getPatientPersistenceHandler().getById(selectedPatientId);

                if (selectedPatient == null) {
                    JOptionPane.showMessageDialog(PatientManagementView.this, "Selected patient not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_DETAIL_VIEW);
            }
        });

        patientSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updatePatientListTable(patientSearchField.getText());
            }
        });
    }

    public Patient getSelectedPatient() {
        return selectedPatient;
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
        Dimension userListTableHeaderPrefSize = patientListTable.getTableHeader().getPreferredSize();

        userListTableHeaderPrefSize.height = 35;

        patientListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        patientListTable.getTableHeader().setPreferredSize(userListTableHeaderPrefSize);
        patientListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
    }

    private void updatePatientListTable(String searchQuery) {
        if (patientListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<Patient> allPatients = AppContext.getContext().getPatientPersistenceHandler().getAllWithUserDetail();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allPatients = allPatients.stream()
                        .filter(patient -> patient.getFullName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (patient.getEmail() != null && patient.getEmail().toLowerCase().contains(searchQuery.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allPatients.stream()
                    .map(patient -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(patient.getPatientId());
                        vector.add(patient.getFullName());
                        vector.add(patient.getEmail());
                        vector.add(patient.isActive());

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
        patientListContentPanel = new javax.swing.JPanel();
        searchPatientPanel = new javax.swing.JPanel();
        patientSearchField = new javax.swing.JTextField();
        patientListScrollPane = new javax.swing.JScrollPane();
        patientListTable = new javax.swing.JTable();

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userTabHeading.setText("Patients");

        userTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userTabDesc.setText("Manage patient account");

        javax.swing.GroupLayout userTabTitlePanelLayout = new javax.swing.GroupLayout(userTabTitlePanel);
        userTabTitlePanel.setLayout(userTabTitlePanelLayout);
        userTabTitlePanelLayout.setHorizontalGroup(
            userTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userTabTitlePanelLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(userTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userTabDesc)
                    .addComponent(userTabHeading, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

        patientListContentPanel.setLayout(new javax.swing.BoxLayout(patientListContentPanel, javax.swing.BoxLayout.PAGE_AXIS));

        patientSearchField.setToolTipText("Search");
        patientSearchField.addActionListener(this::patientSearchFieldActionPerformed);

        javax.swing.GroupLayout searchPatientPanelLayout = new javax.swing.GroupLayout(searchPatientPanel);
        searchPatientPanel.setLayout(searchPatientPanelLayout);
        searchPatientPanelLayout.setHorizontalGroup(
            searchPatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPatientPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(patientSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(580, Short.MAX_VALUE))
        );
        searchPatientPanelLayout.setVerticalGroup(
            searchPatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPatientPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(patientSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        patientListContentPanel.add(searchPatientPanel);

        patientListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Full Name", "Email", "Is Active"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Boolean.class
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
        patientListTable.setColumnSelectionAllowed(true);
        patientListTable.setRowHeight(50);
        patientListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        patientListScrollPane.setViewportView(patientListTable);
        patientListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (patientListTable.getColumnModel().getColumnCount() > 0) {
            patientListTable.getColumnModel().getColumn(3).setResizable(false);
        }

        patientListContentPanel.add(patientListScrollPane);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(userTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(patientListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(userTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(patientListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void patientSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_patientSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_patientSearchFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel patientListContentPanel;
    private javax.swing.JScrollPane patientListScrollPane;
    private javax.swing.JTable patientListTable;
    private javax.swing.JTextField patientSearchField;
    private javax.swing.JPanel searchPatientPanel;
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
    private javax.swing.JPanel userStatisticPanel;
    private javax.swing.JLabel userTabDesc;
    private javax.swing.JLabel userTabHeading;
    private javax.swing.JPanel userTabTitlePanel;
    // End of variables declaration//GEN-END:variables
}
