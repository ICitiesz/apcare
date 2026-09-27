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
import com.islandstudio.apcare.entity.Payment;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class PaymentManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private Payment selectedPayment;

    /**
     * Creates new form UserAccountManagementView
     */
    public PaymentManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public PaymentManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Payments", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to Payment Management", JOptionPane.YES_NO_OPTION);

            if (value != JOptionPane.YES_OPTION) return false;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.PAYMENT_MANAGEMENT_VIEW);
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
                updatePaymentListTable(null);

                selectedPayment = null;
                paymentSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        paymentSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Payment");
        paymentSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        paymentSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        paymentSearchField.setForeground(ColorPalette.POWDER_SKY);
        patientPaymentCreateBtn.setForeground(ColorPalette.POWDER_SKY);
        patientPaymentCreateBtn.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        patientPaymentCreateBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        paymentTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        paymentTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        paymentTabHeading.setForeground(ColorPalette.POWDER_SKY);
        paymentTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        paymentListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        paymentListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configurePaymentListTable();

        mainPanel.getContentDisplayComponent().registerNestedContentView(new PaymentCreationView(mainPanel, navSectionComponentHandler), PanelView.PAYMENT_CREATION_VIEW);
        mainPanel.getContentDisplayComponent().registerNestedContentView(new PaymentDetailView(mainPanel, this, navSectionComponentHandler), PanelView.PAYMENT_DETAIL_VIEW);

        patientPaymentCreateBtn.addActionListener(_ -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.PAYMENT_CREATION_VIEW));

        paymentListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = paymentListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedInsuranceCompanyId = (String) paymentListTable.getValueAt(selectedRow, 0);

                selectedPayment = AppContext.getContext().getPaymentPersistenceHandler().getById(selectedInsuranceCompanyId);

                if (selectedPayment == null) {
                    JOptionPane.showMessageDialog(PaymentManagementView.this, "Selected payment not found.", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.PAYMENT_DETAIL_VIEW);
            }
        });

        paymentSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updatePaymentListTable(paymentSearchField.getText());
            }
        });
    }

    public Payment getSelectedPayment() {
        return selectedPayment;
    }

    private void configurePaymentListTable() {
        Dimension tableHeaderPrefSize = paymentListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        paymentListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        paymentListTable.setForeground(ColorPalette.POWDER_SKY);
        paymentListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        paymentListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        paymentListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        paymentListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        paymentListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        paymentListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updatePaymentListTable(String searchQuery) {
        if (paymentListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<Payment> allPayments = AppContext.getContext().getPaymentPersistenceHandler().getAll();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allPayments = allPayments.stream()
                        .filter(payment -> payment.getPaymentId().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (payment.getPaymentStatus() != null && payment.getPaymentStatus().toString().toLowerCase().contains(searchQuery.toLowerCase())) ||
                                (payment.getDate() != null && payment.getDate().toString().toLowerCase().contains(searchQuery.toLowerCase()))
                        )
                        .toList();
            }

            Vector<?>[] rows = allPayments.stream()
                    .map(payment -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(payment.getPaymentId());
                        vector.add(payment.getPaymentStatus());
                        vector.add(payment.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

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

        paymentTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        paymentTabHeading = new javax.swing.JLabel();
        paymentTabDesc = new javax.swing.JLabel();
        paymentListContentPanel = new javax.swing.JPanel();
        searchPaymentPanel = new javax.swing.JPanel();
        paymentSearchField = new javax.swing.JTextField();
        patientPaymentCreateBtn = new javax.swing.JButton();
        paymentListScrollPane = new javax.swing.JScrollPane();
        paymentListTable = new javax.swing.JTable();

        paymentTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        paymentTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        paymentTabHeading.setText("Payments");

        paymentTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        paymentTabDesc.setText("Manage patient payments");

        javax.swing.GroupLayout paymentTabTitlePanelLayout = new javax.swing.GroupLayout(paymentTabTitlePanel);
        paymentTabTitlePanel.setLayout(paymentTabTitlePanelLayout);
        paymentTabTitlePanelLayout.setHorizontalGroup(
            paymentTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(paymentTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paymentTabDesc)
                    .addComponent(paymentTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paymentTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        paymentTabTitlePanelLayout.setVerticalGroup(
            paymentTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchPaymentPanel.setOpaque(false);

        paymentSearchField.setToolTipText("Search");

        patientPaymentCreateBtn.setText("Create Payment");
        patientPaymentCreateBtn.setIconTextGap(8);
        patientPaymentCreateBtn.setMaximumSize(new java.awt.Dimension(180, 35));
        patientPaymentCreateBtn.setMinimumSize(new java.awt.Dimension(180, 35));
        patientPaymentCreateBtn.setPreferredSize(new java.awt.Dimension(180, 35));

        javax.swing.GroupLayout searchPaymentPanelLayout = new javax.swing.GroupLayout(searchPaymentPanel);
        searchPaymentPanel.setLayout(searchPaymentPanelLayout);
        searchPaymentPanelLayout.setHorizontalGroup(
            searchPaymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPaymentPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(paymentSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(patientPaymentCreateBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        searchPaymentPanelLayout.setVerticalGroup(
            searchPaymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchPaymentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchPaymentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paymentSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(patientPaymentCreateBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paymentListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Payment Status", "Date"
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
        paymentListTable.setColumnSelectionAllowed(true);
        paymentListTable.setRowHeight(50);
        paymentListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        paymentListScrollPane.setViewportView(paymentListTable);
        paymentListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout paymentListContentPanelLayout = new javax.swing.GroupLayout(paymentListContentPanel);
        paymentListContentPanel.setLayout(paymentListContentPanelLayout);
        paymentListContentPanelLayout.setHorizontalGroup(
            paymentListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchPaymentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paymentListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(paymentListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );
        paymentListContentPanelLayout.setVerticalGroup(
            paymentListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchPaymentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paymentTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(paymentListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(paymentTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(paymentListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JButton patientPaymentCreateBtn;
    private javax.swing.JPanel paymentListContentPanel;
    private javax.swing.JScrollPane paymentListScrollPane;
    private javax.swing.JTable paymentListTable;
    private javax.swing.JTextField paymentSearchField;
    private javax.swing.JLabel paymentTabDesc;
    private javax.swing.JLabel paymentTabHeading;
    private javax.swing.JPanel paymentTabTitlePanel;
    private javax.swing.JPanel searchPaymentPanel;
    // End of variables declaration//GEN-END:variables
}
