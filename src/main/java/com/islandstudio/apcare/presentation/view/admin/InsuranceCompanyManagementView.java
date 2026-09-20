/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.InsuranceCompany;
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
public class InsuranceCompanyManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private InsuranceCompany selectedInsuranceCompany;

    /**
     * Creates new form UserAccountManagementView
     */
    public InsuranceCompanyManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public InsuranceCompanyManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Insurance Companies", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to Insurance Company Management", JOptionPane.YES_NO_OPTION);

            if (value == JOptionPane.NO_OPTION) return;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_MANAGEMENT_VIEW);
        });

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        FlatSVGIcon userAddBtnIcon = new FlatSVGIcon("resources/icons/user-add4-outline.svg", 20, 20);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateInsuranceCompanyListTable(null);

                selectedInsuranceCompany = null;
                insuranceSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        insuranceSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Insurance Company");
        insuranceSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 12;");
        insuranceCompanyAddBtn.setIcon(userAddBtnIcon);
        insuranceCompanyAddBtn.setForeground(ColorPalette.POWER_SKY);
        insuranceCompanyAddBtn.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        insuranceCompanyAddBtn.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        insuranceCompanyTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        insuranceCompanyTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        insuranceCompanyTabHeading.setForeground(ColorPalette.POWER_SKY);
        insuranceCompanyTabDesc.setForeground(ColorPalette.POWER_SKY);
        setBackground(ColorPalette.DARK_NAVY_BLUE);

        insuranceCompanyTabTitlePanel.setBackground(ColorPalette.DARK_NAVY_BLUE);
        insuranceCompanyListContentPanel.setBackground(ColorPalette.LIGHTER_COSMIC_NAVY);
        insuranceCompanyListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configureInsuranceCompanyListTable();

//        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserDetailView(mainPanel, this, navSectionComponentHandler), PanelView.USER_DETAIL_VIEW);
//        mainPanel.getContentDisplayComponent().registerNestedContentView(new UserCreationView(mainPanel, navSectionComponentHandler), PanelView.USER_CREATION_VIEW);

        insuranceCompanyAddBtn.addActionListener(_ -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_CREATION_VIEW));

        insuranceCompanyListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = insuranceCompanyListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedInsuranceCompanyId = (String) insuranceCompanyListTable.getValueAt(selectedRow, 0);

                selectedInsuranceCompany = AppContext.getContext().getInsuranceCompanyPersistenceHandler().getById(selectedInsuranceCompanyId);

                if (selectedInsuranceCompany == null) {
                    JOptionPane.showMessageDialog(InsuranceCompanyManagementView.this, "Selected insurance company not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_DETAIL_VIEW);
            }
        });

        insuranceSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateInsuranceCompanyListTable(insuranceSearchField.getText());
            }
        });
    }

    public InsuranceCompany getSelectedInsuranceCompany() {
        return selectedInsuranceCompany;
    }

    private void configureInsuranceCompanyListTable() {
        Dimension userListTableHeaderPrefSize = insuranceCompanyListTable.getTableHeader().getPreferredSize();

        userListTableHeaderPrefSize.height = 35;

        insuranceCompanyListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        insuranceCompanyListTable.getTableHeader().setPreferredSize(userListTableHeaderPrefSize);
        insuranceCompanyListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        insuranceCompanyListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        insuranceCompanyListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
    }

    private void updateInsuranceCompanyListTable(String searchQuery) {
        if (insuranceCompanyListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<InsuranceCompany> allInsuranceCompanies = AppContext.getContext().getInsuranceCompanyPersistenceHandler().getAll();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allInsuranceCompanies = allInsuranceCompanies.stream()
                        .filter(insuranceCompany -> insuranceCompany.getName().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (insuranceCompany.getEmail() != null && insuranceCompany.getEmail().toLowerCase().contains(searchQuery.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allInsuranceCompanies.stream()
                    .map(insuranceCompany -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(insuranceCompany.getInsuranceCompanyId());
                        vector.add(insuranceCompany.getName());
                        vector.add(insuranceCompany.getEmail());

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

        insuranceCompanyTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        insuranceCompanyTabHeading = new javax.swing.JLabel();
        insuranceCompanyTabDesc = new javax.swing.JLabel();
        insuranceCompanyListContentPanel = new javax.swing.JPanel();
        searchInsuranceCompanyPanel = new javax.swing.JPanel();
        insuranceSearchField = new javax.swing.JTextField();
        insuranceCompanyAddBtn = new javax.swing.JButton();
        insuranceCompanyListScrollPane = new javax.swing.JScrollPane();
        insuranceCompanyListTable = new javax.swing.JTable();

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        insuranceCompanyTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        insuranceCompanyTabHeading.setText("Insurance Companies");

        insuranceCompanyTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        insuranceCompanyTabDesc.setText("Manage insurance company");

        javax.swing.GroupLayout insuranceCompanyTabTitlePanelLayout = new javax.swing.GroupLayout(insuranceCompanyTabTitlePanel);
        insuranceCompanyTabTitlePanel.setLayout(insuranceCompanyTabTitlePanelLayout);
        insuranceCompanyTabTitlePanelLayout.setHorizontalGroup(
            insuranceCompanyTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(insuranceCompanyTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(insuranceCompanyTabDesc)
                    .addComponent(insuranceCompanyTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(insuranceCompanyTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        insuranceCompanyTabTitlePanelLayout.setVerticalGroup(
            insuranceCompanyTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insuranceCompanyTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insuranceCompanyTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchInsuranceCompanyPanel.setOpaque(false);

        insuranceSearchField.setToolTipText("Search");

        insuranceCompanyAddBtn.setText("Add Insurance Company");
        insuranceCompanyAddBtn.setIconTextGap(8);
        insuranceCompanyAddBtn.setMinimumSize(new java.awt.Dimension(80, 20));

        javax.swing.GroupLayout searchInsuranceCompanyPanelLayout = new javax.swing.GroupLayout(searchInsuranceCompanyPanel);
        searchInsuranceCompanyPanel.setLayout(searchInsuranceCompanyPanelLayout);
        searchInsuranceCompanyPanelLayout.setHorizontalGroup(
            searchInsuranceCompanyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchInsuranceCompanyPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(insuranceSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(insuranceCompanyAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        searchInsuranceCompanyPanelLayout.setVerticalGroup(
            searchInsuranceCompanyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchInsuranceCompanyPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchInsuranceCompanyPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(insuranceSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(insuranceCompanyAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        insuranceCompanyListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Name", "Email"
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
        insuranceCompanyListTable.setColumnSelectionAllowed(true);
        insuranceCompanyListTable.setRowHeight(50);
        insuranceCompanyListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        insuranceCompanyListScrollPane.setViewportView(insuranceCompanyListTable);
        insuranceCompanyListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout insuranceCompanyListContentPanelLayout = new javax.swing.GroupLayout(insuranceCompanyListContentPanel);
        insuranceCompanyListContentPanel.setLayout(insuranceCompanyListContentPanelLayout);
        insuranceCompanyListContentPanelLayout.setHorizontalGroup(
            insuranceCompanyListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchInsuranceCompanyPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, insuranceCompanyListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(insuranceCompanyListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );
        insuranceCompanyListContentPanelLayout.setVerticalGroup(
            insuranceCompanyListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchInsuranceCompanyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insuranceCompanyListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(insuranceCompanyTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(insuranceCompanyListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(insuranceCompanyTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(insuranceCompanyListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton insuranceCompanyAddBtn;
    private javax.swing.JPanel insuranceCompanyListContentPanel;
    private javax.swing.JScrollPane insuranceCompanyListScrollPane;
    private javax.swing.JTable insuranceCompanyListTable;
    private javax.swing.JLabel insuranceCompanyTabDesc;
    private javax.swing.JLabel insuranceCompanyTabHeading;
    private javax.swing.JPanel insuranceCompanyTabTitlePanel;
    private javax.swing.JTextField insuranceSearchField;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JPanel searchInsuranceCompanyPanel;
    // End of variables declaration//GEN-END:variables
}
