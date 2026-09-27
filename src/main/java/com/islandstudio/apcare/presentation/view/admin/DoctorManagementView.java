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
public class DoctorManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private Doctor selectedDoctor;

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
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Doctors", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to Doctor Management", JOptionPane.YES_NO_OPTION);

            if (value != JOptionPane.YES_OPTION) return true;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.DOCTOR_MANAGEMENT_VIEW);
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
                updateDoctorListTable(null);

                selectedDoctor = null;
                doctorSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        doctorSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Doctor");
        doctorSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        doctorSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        doctorSearchField.setForeground(ColorPalette.POWDER_SKY);
        doctorTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        doctorTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        doctorTabHeading.setForeground(ColorPalette.POWDER_SKY);
        doctorTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        
        doctorListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        doctorListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configureDoctorListTable();

        mainPanel.getContentDisplayComponent().registerNestedContentView(new DoctorDetailView(mainPanel, this, navSectionComponentHandler), PanelView.DOCTOR_DETAIL_VIEW);
        doctorListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = doctorListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedDoctorId = (String) doctorListTable.getValueAt(selectedRow, 0);

                selectedDoctor = AppContext.getContext().getDoctorPersistenceHandler().getById(selectedDoctorId);

                if (selectedDoctor == null) {
                    JOptionPane.showMessageDialog(DoctorManagementView.this, "Selected doctor not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.DOCTOR_DETAIL_VIEW);
            }
        });

        doctorSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateDoctorListTable(doctorSearchField.getText());
            }
        });
    }

    public Doctor getSelectedDoctor() {
        return selectedDoctor;
    }

    private void configureDoctorListTable() {
        Dimension tableHeaderPrefSize = doctorListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        doctorListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        doctorListTable.setForeground(ColorPalette.POWDER_SKY);
        doctorListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        doctorListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        doctorListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        doctorListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        doctorListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        doctorListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updateDoctorListTable(String searchQuery) {
        doctorListScrollPane.getVerticalScrollBar().setValue(0);

        if (doctorListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<Doctor> allDoctors = AppContext.getContext().getDoctorPersistenceHandler().getAllWithUserDetail();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allDoctors = allDoctors.stream()
                        .filter(doctor -> doctor.getFullName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (doctor.getEmail() != null && doctor.getEmail().toLowerCase().contains(searchQuery.toLowerCase())) ||
                                (doctor.getSpecialization() != null && doctor.getSpecialization().name().toLowerCase().contains(searchQuery.toLowerCase())) ||
                                (doctor.getQualification() != null && doctor.getQualification().toLowerCase().contains(searchQuery.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allDoctors.stream()
                    .map(doctor -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(doctor.getDoctorId());
                        vector.add(doctor.getFullName());
                        vector.add(doctor.getEmail());
                        vector.add(doctor.getSpecialization());
                        vector.add(doctor.getQualification());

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
        doctorTabHeading = new javax.swing.JLabel();
        doctorTabDesc = new javax.swing.JLabel();
        doctorListContentPanel = new javax.swing.JPanel();
        searchDoctorPanel = new javax.swing.JPanel();
        doctorSearchField = new javax.swing.JTextField();
        doctorListScrollPane = new javax.swing.JScrollPane();
        doctorListTable = new javax.swing.JTable();

        doctorTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        doctorTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        doctorTabHeading.setText("Doctors");

        doctorTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        doctorTabDesc.setText("Manage doctor account");

        javax.swing.GroupLayout doctorTabTitlePanelLayout = new javax.swing.GroupLayout(doctorTabTitlePanel);
        doctorTabTitlePanel.setLayout(doctorTabTitlePanelLayout);
        doctorTabTitlePanelLayout.setHorizontalGroup(
            doctorTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(doctorTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(doctorTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(doctorTabDesc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(doctorTabHeading, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(670, Short.MAX_VALUE))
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
                .addComponent(doctorTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(doctorTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchDoctorPanel.setOpaque(false);

        doctorSearchField.setToolTipText("Search");

        javax.swing.GroupLayout searchDoctorPanelLayout = new javax.swing.GroupLayout(searchDoctorPanel);
        searchDoctorPanel.setLayout(searchDoctorPanelLayout);
        searchDoctorPanelLayout.setHorizontalGroup(
            searchDoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchDoctorPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(doctorSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(525, Short.MAX_VALUE))
        );
        searchDoctorPanelLayout.setVerticalGroup(
            searchDoctorPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchDoctorPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(doctorSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        doctorListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Full Name", "Email", "Specialization", "Qualification"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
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
        doctorListTable.setRowHeight(50);
        doctorListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        doctorListScrollPane.setViewportView(doctorListTable);
        doctorListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout doctorListContentPanelLayout = new javax.swing.GroupLayout(doctorListContentPanel);
        doctorListContentPanel.setLayout(doctorListContentPanelLayout);
        doctorListContentPanelLayout.setHorizontalGroup(
            doctorListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(doctorListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchDoctorPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, doctorListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(doctorListScrollPane)
                .addGap(17, 17, 17))
        );
        doctorListContentPanelLayout.setVerticalGroup(
            doctorListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(doctorListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchDoctorPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(doctorListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(doctorTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(doctorListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(doctorTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(doctorListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel doctorListContentPanel;
    private javax.swing.JScrollPane doctorListScrollPane;
    private javax.swing.JTable doctorListTable;
    private javax.swing.JTextField doctorSearchField;
    private javax.swing.JLabel doctorTabDesc;
    private javax.swing.JLabel doctorTabHeading;
    private javax.swing.JPanel doctorTabTitlePanel;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchDoctorPanel;
    // End of variables declaration//GEN-END:variables
}
