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
import com.islandstudio.apcare.entity.domain.Patient;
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
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Patients", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to Patient Management", JOptionPane.YES_NO_OPTION);

            if (value != JOptionPane.YES_OPTION) return false;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.PATIENT_MANAGEMENT_VIEW);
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
                updatePatientListTable(null);

                selectedPatient = null;
                patientSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        patientSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Patient");
        patientSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        patientSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        patientSearchField.setForeground(ColorPalette.POWDER_SKY);
        patientTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        patientTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        patientTabHeading.setForeground(ColorPalette.POWDER_SKY);
        patientTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        patientTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        patientListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        patientListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configurePatientListTable();

        mainPanel.getContentDisplayComponent().registerNestedContentView(new PatientDetailView(mainPanel, this, navSectionComponentHandler), PanelView.PATIENT_DETAIL_VIEW);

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
                    JOptionPane.showMessageDialog(PatientManagementView.this, "Selected patient not found!", "Error", JOptionPane.ERROR_MESSAGE);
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

    private void configurePatientListTable() {
        Dimension tableHeaderPrefSize = patientListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        patientListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        patientListTable.setForeground(ColorPalette.POWDER_SKY);
        patientListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        patientListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        patientListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        patientListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        patientListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        patientListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updatePatientListTable(String searchQuery) {
        patientListScrollPane.getVerticalScrollBar().setValue(0);

        if (patientListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<Patient> allPatient = AppContext.getContext().getPatientPersistenceHandler().getAllWithUserDetail();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allPatient = allPatient.stream()
                        .filter(patient -> patient.getFullName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (patient.getEmail() != null && patient.getEmail().toLowerCase().contains(searchQuery.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allPatient.stream()
                    .map(patient -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(patient.getPatientId());
                        vector.add(patient.getFullName());
                        vector.add(patient.getEmail());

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

        patientTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        patientTabHeading = new javax.swing.JLabel();
        patientTabDesc = new javax.swing.JLabel();
        patientListContentPanel = new javax.swing.JPanel();
        searchPatientPanel = new javax.swing.JPanel();
        patientSearchField = new javax.swing.JTextField();
        patientListScrollPane = new javax.swing.JScrollPane();
        patientListTable = new javax.swing.JTable();

        patientTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        patientTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        patientTabHeading.setText("Patients");

        patientTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        patientTabDesc.setText("Manage patient account");

        javax.swing.GroupLayout patientTabTitlePanelLayout = new javax.swing.GroupLayout(patientTabTitlePanel);
        patientTabTitlePanel.setLayout(patientTabTitlePanelLayout);
        patientTabTitlePanelLayout.setHorizontalGroup(
            patientTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(patientTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(patientTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(patientTabDesc, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(patientTabHeading, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(668, Short.MAX_VALUE))
            .addGroup(patientTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        patientTabTitlePanelLayout.setVerticalGroup(
            patientTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(patientTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(patientTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(patientTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchPatientPanel.setOpaque(false);

        patientSearchField.setToolTipText("Search");

        javax.swing.GroupLayout searchPatientPanelLayout = new javax.swing.GroupLayout(searchPatientPanel);
        searchPatientPanel.setLayout(searchPatientPanelLayout);
        searchPatientPanelLayout.setHorizontalGroup(
            searchPatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPatientPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(patientSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(525, Short.MAX_VALUE))
        );
        searchPatientPanelLayout.setVerticalGroup(
            searchPatientPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPatientPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(patientSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        patientListTable.setModel(new javax.swing.table.DefaultTableModel(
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
        patientListTable.setRowHeight(50);
        patientListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        patientListScrollPane.setViewportView(patientListTable);
        patientListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout patientListContentPanelLayout = new javax.swing.GroupLayout(patientListContentPanel);
        patientListContentPanel.setLayout(patientListContentPanelLayout);
        patientListContentPanelLayout.setHorizontalGroup(
            patientListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(patientListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchPatientPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, patientListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(patientListScrollPane)
                .addGap(17, 17, 17))
        );
        patientListContentPanelLayout.setVerticalGroup(
            patientListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(patientListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchPatientPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(patientListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(patientTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(patientListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(patientTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(patientListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel patientListContentPanel;
    private javax.swing.JScrollPane patientListScrollPane;
    private javax.swing.JTable patientListTable;
    private javax.swing.JTextField patientSearchField;
    private javax.swing.JLabel patientTabDesc;
    private javax.swing.JLabel patientTabHeading;
    private javax.swing.JPanel patientTabTitlePanel;
    private javax.swing.JPanel searchPatientPanel;
    // End of variables declaration//GEN-END:variables
}
