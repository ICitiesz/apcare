/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;

import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class MedicalManagerManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserAccountManagementView
     */
    public MedicalManagerManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public MedicalManagerManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Medical Managers", () -> {
        });

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateMedicalManagerListTable(null);

                medicalManagerSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        medicalManagerSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Medical Manager");
        medicalManagerSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 12;");
        medicalManagerTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        medicalManagerTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        medicalManagerTabHeading.setForeground(ColorPalette.POWER_SKY);
        medicalManagerTabDesc.setForeground(ColorPalette.POWER_SKY);
        setBackground(ColorPalette.DARK_NAVY_BLUE);

        medicalManagerTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        medicalManagerListContentPanel.setBackground(ColorPalette.LIGHTER_COSMIC_NAVY);
        medicalManagerListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configureMedicalManagerListTable();

//        medicalManagerListTable.addMouseListener(new MouseAdapter() {
//            @Override
//            public void mouseClicked(MouseEvent e) {
//                if (e.getButton() != MouseEvent.BUTTON1) return;
//
//                if (e.getClickCount() != 2) return;
//
//                int selectedRow = medicalManagerListTable.getSelectedRow();
//
//                if (selectedRow == -1) return;
//
//                String selectedDoctorId = (String) medicalManagerListTable.getValueAt(selectedRow, 0);
//
//                selectedDoctor = AppContext.getContext().getDoctorPersistenceHandler().getById(selectedDoctorId);
//
//                if (selectedDoctor == null) {
//                    JOptionPane.showMessageDialog(MedicalManagerManagementView.this, "Selected doctor not found.", "Error", JOptionPane.ERROR_MESSAGE);
//                    return;
//                }
//
//                mainPanel.getContentDisplayComponent().switchContentView(PanelView.DOCTOR_DETAIL_VIEW);
//            }
//        });

        medicalManagerSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateMedicalManagerListTable(medicalManagerSearchField.getText());
            }
        });
    }

    private void configureMedicalManagerListTable() {
        Dimension medicalManagerListTableHeaderPrefSize = medicalManagerListTable.getTableHeader().getPreferredSize();

        medicalManagerListTableHeaderPrefSize.height = 35;

        medicalManagerListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        medicalManagerListTable.getTableHeader().setPreferredSize(medicalManagerListTableHeaderPrefSize);
        medicalManagerListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        medicalManagerListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        medicalManagerListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
    }

    private void updateMedicalManagerListTable(String searchQuery) {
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

        medicalManagerTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        medicalManagerTabHeading = new javax.swing.JLabel();
        medicalManagerTabDesc = new javax.swing.JLabel();
        medicalManagerListContentPanel = new javax.swing.JPanel();
        searchMedicalManagementPanel = new javax.swing.JPanel();
        medicalManagerSearchField = new javax.swing.JTextField();
        medicalManagerListScrollPane = new javax.swing.JScrollPane();
        medicalManagerListTable = new javax.swing.JTable();

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        medicalManagerTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        medicalManagerTabHeading.setText("Medical Managers");

        medicalManagerTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        medicalManagerTabDesc.setText("Manage medical manager account");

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchMedicalManagementPanel.setOpaque(false);

        medicalManagerSearchField.setToolTipText("Search");
        medicalManagerSearchField.addActionListener(this::medicalManagerSearchFieldActionPerformed);

        javax.swing.GroupLayout searchMedicalManagementPanelLayout = new javax.swing.GroupLayout(searchMedicalManagementPanel);
        searchMedicalManagementPanel.setLayout(searchMedicalManagementPanelLayout);
        searchMedicalManagementPanelLayout.setHorizontalGroup(
            searchMedicalManagementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchMedicalManagementPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(medicalManagerSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(525, Short.MAX_VALUE))
        );
        searchMedicalManagementPanelLayout.setVerticalGroup(
            searchMedicalManagementPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchMedicalManagementPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(medicalManagerSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(medicalManagerListScrollPane)
                .addGap(17, 17, 17))
        );
        medicalManagerListContentPanelLayout.setVerticalGroup(
            medicalManagerListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(medicalManagerListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchMedicalManagementPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(medicalManagerListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(medicalManagerTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(medicalManagerListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(medicalManagerTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(medicalManagerListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void medicalManagerSearchFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_medicalManagerSearchFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_medicalManagerSearchFieldActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel medicalManagerListContentPanel;
    private javax.swing.JScrollPane medicalManagerListScrollPane;
    private javax.swing.JTable medicalManagerListTable;
    private javax.swing.JTextField medicalManagerSearchField;
    private javax.swing.JLabel medicalManagerTabDesc;
    private javax.swing.JLabel medicalManagerTabHeading;
    private javax.swing.JPanel medicalManagerTabTitlePanel;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchMedicalManagementPanel;
    // End of variables declaration//GEN-END:variables
}
