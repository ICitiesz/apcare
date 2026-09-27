/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.result.DoctorResult;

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
public class MedicalManagerAssignmentView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final DoctorDetailView doctorDetailView;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserAccountManagementView
     */
    public MedicalManagerAssignmentView() {
        this.mainPanel = null;
        this.doctorDetailView = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public MedicalManagerAssignmentView(MainPanel mainPanel, DoctorDetailView doctorDetailView, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.doctorDetailView = doctorDetailView;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.updateNavSection();

                navigationSectionComponent.addNavSection("Assign Medical Manager", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.MEDICAL_MANAGER_ASSIGNMENT_VIEW);
                    return true;
                });

                updateMedicalManagerListTable(null);

                medicalManagerSearchField.setText(null);
                updateAssignedMedicalManagerDetail(null);
            }
        });

        medicalManagerSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Medical Manager");
        medicalManagerSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 12;");
        medicalManagerTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        medicalManagerTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        medicalManagerTabHeading.setForeground(ColorPalette.POWDER_SKY);
        medicalManagerTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        medicalManagerTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        medicalManagerListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        medicalManagerListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        unassignedMedicalManagerBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        unassignedMedicalManagerBtn.setForeground(ColorPalette.POWDER_SKY);
        unassignedMedicalManagerBtn.setBackground(ColorPalette.BLOOD);

        medicalManagerSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        medicalManagerSearchField.setForeground(ColorPalette.POWDER_SKY);

        assignedMedManagerDetailPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        assignedMedManagerDetailPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        assignedMedManagerTextLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        assignedMedManagerTextLabel.setForeground(ColorPalette.POWDER_SKY);
        assignedMedManagerDisplayLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        assignedMedManagerDisplayLabel.setForeground(ColorPalette.POWDER_SKY);
        assignedMedManagerEmailLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        assignedMedManagerEmailLabel.setForeground(ColorPalette.POWDER_SKY);

        configureMedicalManagerListTable();

        medicalManagerListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = medicalManagerListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String medicalManagerId = medicalManagerListTable.getValueAt(selectedRow, 0).toString();
                String medicalManagerName = medicalManagerListTable.getValueAt(selectedRow, 1).toString();
                String medicalManagerEmail = medicalManagerListTable.getValueAt(selectedRow, 2).toString();

                int confirmAssign = JOptionPane.showConfirmDialog(
                        MedicalManagerAssignmentView.this,
                        "Are you sure you want to assign this medical manager, " + medicalManagerName + " (" + medicalManagerEmail + ")" + "?",
                        "Assign Medical Manager",
                        JOptionPane.YES_NO_OPTION
                );

                if (confirmAssign != JOptionPane.YES_OPTION) return;

                Doctor doctor = doctorDetailView.getDoctorManagementView().getSelectedDoctor();

                if (doctor == null) {
                    JOptionPane.showMessageDialog(
                            MedicalManagerAssignmentView.this,
                            "No doctor selected. Please select a doctor first.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                    return;
                }

                doctor.setMedicalManagerId(medicalManagerId);
                DoctorResult.UpdateDoctorResult result = AppContext.getContext().getDoctorPersistenceHandler().updateDoctor(doctor);

                switch (result) {
                    case DoctorResult.UpdateDoctorResult.Success(Doctor updatedDoctor) -> {
                        JOptionPane.showMessageDialog(
                                MedicalManagerAssignmentView.this,
                                "Medical manager assigned successfully.",
                                "Assign Medical Manager",
                                JOptionPane.INFORMATION_MESSAGE
                        );

                        updateAssignedMedicalManagerDetail(updatedDoctor);
                    }

                    case DoctorResult.UpdateDoctorResult.DoctorNotFound(_) -> JOptionPane.showMessageDialog(
                            MedicalManagerAssignmentView.this,
                            "Doctor not found. Please try again.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );

                    case DoctorResult.UpdateDoctorResult.Error(_) -> JOptionPane.showMessageDialog(
                            MedicalManagerAssignmentView.this,
                            "Error occurred while assigning the medical manager.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        });

        unassignedMedicalManagerBtn.addActionListener(e -> {
            int confirmUnassign = JOptionPane.showConfirmDialog(
                    MedicalManagerAssignmentView.this,
                    "Are you sure you want to unassign the medical manager from this doctor?",
                    "Unassign Medical Manager",
                    JOptionPane.YES_NO_OPTION
            );

            if (confirmUnassign != JOptionPane.YES_OPTION) return;

            Doctor doctor = doctorDetailView.getDoctorManagementView().getSelectedDoctor();

            doctor.setMedicalManagerId(null);
            DoctorResult.UpdateDoctorResult result = AppContext.getContext().getDoctorPersistenceHandler().updateDoctor(doctor);

            switch (result) {
                case DoctorResult.UpdateDoctorResult.Success(Doctor updatedDoctor) -> {
                    JOptionPane.showMessageDialog(
                            MedicalManagerAssignmentView.this,
                            "Medical manager unassigned successfully.",
                            "Unassign Medical Manager",
                            JOptionPane.INFORMATION_MESSAGE
                    );

                    updateAssignedMedicalManagerDetail(updatedDoctor);
                }

                case DoctorResult.UpdateDoctorResult.DoctorNotFound(_) -> JOptionPane.showMessageDialog(
                        MedicalManagerAssignmentView.this,
                        "Doctor not found. Please try again.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );

                case DoctorResult.UpdateDoctorResult.Error(_) -> JOptionPane.showMessageDialog(
                        MedicalManagerAssignmentView.this,
                        "Error occurred while unassigning the medical manager",
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }


        });

        medicalManagerSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateMedicalManagerListTable(medicalManagerSearchField.getText());
            }
        });
    }

    private void updateAssignedMedicalManagerDetail(Doctor doctor) {
        doctor = doctor != null ? doctor : doctorDetailView.getDoctorManagementView().getSelectedDoctor();

        if (doctor == null || doctor.getMedicalManagerId() == null) {
            assignedMedManagerDisplayLabel.setText("Unassigned");
            assignedMedManagerEmailLabel.setText("");
            return;
        }

        MedicalManager medicalManager = AppContext.getContext().getMedicalManagerPersistenceHandler().getById(doctor.getMedicalManagerId());

        assignedMedManagerDisplayLabel.setText(medicalManager.getFullName());
        assignedMedManagerEmailLabel.setText(medicalManager.getEmail());
    }

    private void configureMedicalManagerListTable() {
        Dimension tableHeaderPrefSize = medicalManagerListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        medicalManagerListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        medicalManagerListTable.setForeground(ColorPalette.POWDER_SKY);
        medicalManagerListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        medicalManagerListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        medicalManagerListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        medicalManagerListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        medicalManagerListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        medicalManagerListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updateMedicalManagerListTable(String searchQuery) {
        medicalManagerListScrollPane.getVerticalScrollBar().setValue(0);

        if (medicalManagerListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<MedicalManager> allMedicalManagers = AppContext.getContext().getMedicalManagerPersistenceHandler().getAllWithUserDetail();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allMedicalManagers = allMedicalManagers.stream()
                        .filter(medicalManager -> medicalManager.getFullName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (medicalManager.getEmail() != null && medicalManager.getEmail().toLowerCase().contains(searchQuery.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allMedicalManagers.stream()
                    .map(medicalManager -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(medicalManager.getMedicalManagerId());
                        vector.add(medicalManager.getFullName());
                        vector.add(medicalManager.getEmail());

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
        java.awt.GridBagConstraints gridBagConstraints;

        medicalManagerTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        medicalManagerTabHeading = new javax.swing.JLabel();
        medicalManagerTabDesc = new javax.swing.JLabel();
        assignedMedManagerDetailPanel = new javax.swing.JPanel();
        assignedMedManagerTextLabel = new javax.swing.JLabel();
        assignedMedManagerDisplayLabel = new javax.swing.JLabel();
        assignedMedManagerEmailLabel = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 15), new java.awt.Dimension(32767, 15));
        medicalManagerListContentPanel = new javax.swing.JPanel();
        searchMedicalManagementPanel = new javax.swing.JPanel();
        medicalManagerSearchField = new javax.swing.JTextField();
        unassignedMedicalManagerBtn = new javax.swing.JButton();
        medicalManagerListScrollPane = new javax.swing.JScrollPane();
        medicalManagerListTable = new javax.swing.JTable();

        medicalManagerTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        medicalManagerTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        medicalManagerTabHeading.setText("Assign Medical Manager");

        medicalManagerTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        medicalManagerTabDesc.setText("Assign medical manager to doctor");

        javax.swing.GroupLayout medicalManagerTabTitlePanelLayout = new javax.swing.GroupLayout(medicalManagerTabTitlePanel);
        medicalManagerTabTitlePanel.setLayout(medicalManagerTabTitlePanelLayout);
        medicalManagerTabTitlePanelLayout.setHorizontalGroup(
            medicalManagerTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(medicalManagerTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(medicalManagerTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(medicalManagerTabDesc)
                    .addComponent(medicalManagerTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(medicalManagerTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        medicalManagerTabTitlePanelLayout.setVerticalGroup(
            medicalManagerTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(medicalManagerTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(medicalManagerTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(medicalManagerTabDesc)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        assignedMedManagerDetailPanel.setLayout(new java.awt.GridBagLayout());

        assignedMedManagerTextLabel.setText("Assigned Medical Manager");
        assignedMedManagerTextLabel.setAlignmentX(0.5F);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        assignedMedManagerDetailPanel.add(assignedMedManagerTextLabel, gridBagConstraints);

        assignedMedManagerDisplayLabel.setText("John Doe");
        assignedMedManagerDisplayLabel.setAlignmentX(0.5F);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        assignedMedManagerDetailPanel.add(assignedMedManagerDisplayLabel, gridBagConstraints);

        assignedMedManagerEmailLabel.setText("johndoe@mail.com");
        assignedMedManagerEmailLabel.setAlignmentX(0.5F);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        assignedMedManagerDetailPanel.add(assignedMedManagerEmailLabel, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        assignedMedManagerDetailPanel.add(filler1, gridBagConstraints);

        searchMedicalManagementPanel.setOpaque(false);

        medicalManagerSearchField.setToolTipText("Search");
        medicalManagerSearchField.addActionListener(this::medicalManagerSearchFieldActionPerformed);

        unassignedMedicalManagerBtn.setText("Unassign");

        javax.swing.GroupLayout searchMedicalManagementPanelLayout = new javax.swing.GroupLayout(searchMedicalManagementPanel);
        searchMedicalManagementPanel.setLayout(searchMedicalManagementPanelLayout);
        searchMedicalManagementPanelLayout.setHorizontalGroup(
            searchMedicalManagementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchMedicalManagementPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(medicalManagerSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(unassignedMedicalManagerBtn)
                .addGap(40, 40, 40))
        );
        searchMedicalManagementPanelLayout.setVerticalGroup(
            searchMedicalManagementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchMedicalManagementPanelLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(searchMedicalManagementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(searchMedicalManagementPanelLayout.createSequentialGroup()
                        .addComponent(medicalManagerSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 6, Short.MAX_VALUE))
                    .addComponent(unassignedMedicalManagerBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        medicalManagerListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Full Name", "Email"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        medicalManagerListTable.setRowHeight(50);
        medicalManagerListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        medicalManagerListScrollPane.setViewportView(medicalManagerListTable);
        medicalManagerListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout medicalManagerListContentPanelLayout = new javax.swing.GroupLayout(medicalManagerListContentPanel);
        medicalManagerListContentPanel.setLayout(medicalManagerListContentPanelLayout);
        medicalManagerListContentPanelLayout.setHorizontalGroup(
            medicalManagerListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(medicalManagerListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchMedicalManagementPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, medicalManagerListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(medicalManagerListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );
        medicalManagerListContentPanelLayout.setVerticalGroup(
            medicalManagerListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(medicalManagerListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchMedicalManagementPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(medicalManagerListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 394, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(medicalManagerTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(assignedMedManagerDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(medicalManagerListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(30, 30, 30))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(medicalManagerTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(assignedMedManagerDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(medicalManagerListContentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(9, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void medicalManagerSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medicalManagerSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_medicalManagerSearchFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel assignedMedManagerDetailPanel;
    private javax.swing.JLabel assignedMedManagerDisplayLabel;
    private javax.swing.JLabel assignedMedManagerEmailLabel;
    private javax.swing.JLabel assignedMedManagerTextLabel;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JPanel medicalManagerListContentPanel;
    private javax.swing.JScrollPane medicalManagerListScrollPane;
    private javax.swing.JTable medicalManagerListTable;
    private javax.swing.JTextField medicalManagerSearchField;
    private javax.swing.JLabel medicalManagerTabDesc;
    private javax.swing.JLabel medicalManagerTabHeading;
    private javax.swing.JPanel medicalManagerTabTitlePanel;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchMedicalManagementPanel;
    private javax.swing.JButton unassignedMedicalManagerBtn;
    // End of variables declaration//GEN-END:variables
}
