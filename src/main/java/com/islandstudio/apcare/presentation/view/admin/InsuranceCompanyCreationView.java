/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.admin.InsuranceCompanyNameFieldComponent;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.InsuranceCompanyResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 *
 * @author Aaron
 */
public class InsuranceCompanyCreationView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserCreationView
     */
    public InsuranceCompanyCreationView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
    }

    public InsuranceCompanyCreationView(MainPanel mainPanel, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        insuranceCompanyCreationTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        insuranceCompanyCreationTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        insuranceCompanyCreationTabHeading.setForeground(ColorPalette.POWDER_SKY);
        insuranceCompanyCreationTabDesc.setForeground(ColorPalette.POWDER_SKY);

        insuranceCompanyInformationPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        insuranceCompanyInformationPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentHidden(ComponentEvent e) {
                insuranceCompanyNameFieldComponent.resetComponent();
                companyContactNumberFieldComponent.resetComponent();
                emailFieldComponent.resetComponent();
            }
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("Add Insurance Company", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_MANAGEMENT_VIEW);

                    return true;
                });
            }
        });

        addInsuranceCompanyButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {
                insuranceCompanyNameFieldComponent,
                companyContactNumberFieldComponent,
                emailFieldComponent
        }, () -> JOptionPane.showMessageDialog(mainPanel, "Please review the insurance company information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
        , () -> {
            String insuranceCompanyName = insuranceCompanyNameFieldComponent.getFieldValue();
            String companyContactNumber = companyContactNumberFieldComponent.getFieldValue();
            String email = emailFieldComponent.getFieldValue();

            InsuranceCompanyResult.CreateInsuranceCompanyResult result = AppContext.getContext().getInsuranceCompanyPersistenceHandler().createInsuranceCompanyResult(
                    insuranceCompanyName,
                    email,
                    companyContactNumber
            );

            switch (result) {
                case InsuranceCompanyResult.CreateInsuranceCompanyResult.Success(_) -> {
                    JOptionPane.showMessageDialog(mainPanel, "Insurance company added successfully!", "Insurance Company Addition Success", JOptionPane.INFORMATION_MESSAGE);
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.INSURANCE_COMPANY_MANAGEMENT_VIEW);
                }

                case InsuranceCompanyResult.CreateInsuranceCompanyResult.InsuranceCompanyAlreadyExist(_) -> JOptionPane.showMessageDialog(mainPanel, "Insurance company already exists!", "Insurance Company Addition Error", JOptionPane.ERROR_MESSAGE);

                case InsuranceCompanyResult.CreateInsuranceCompanyResult.Error(_) -> JOptionPane.showMessageDialog(mainPanel, "Error while adding insurance company!", "Insurance Company Addition Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        insuranceCreationTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        insuranceCompanyCreationTabHeading = new javax.swing.JLabel();
        insuranceCompanyCreationTabDesc = new javax.swing.JLabel();
        insuranceCompanyInfoPanelContainer = new javax.swing.JPanel();
        insuranceCompanyInformationPanel = new javax.swing.JPanel();
        emailFieldComponent = new com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent(250, 40);
        jPanel1 = new javax.swing.JPanel();
        addInsuranceCompanyButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.ADD_INSURANCE_COMPANY);
        insuranceCompanyNameFieldComponent = new InsuranceCompanyNameFieldComponent(250, 40);
        companyContactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.shared.CompanyContactNumberFieldComponent(250, 40, true);

        insuranceCreationTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        insuranceCompanyCreationTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        insuranceCompanyCreationTabHeading.setText("Add Insurance Company");

        insuranceCompanyCreationTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        insuranceCompanyCreationTabDesc.setText("Add new insurance company to the system");

        javax.swing.GroupLayout insuranceCreationTabTitlePanelLayout = new javax.swing.GroupLayout(insuranceCreationTabTitlePanel);
        insuranceCreationTabTitlePanel.setLayout(insuranceCreationTabTitlePanelLayout);
        insuranceCreationTabTitlePanelLayout.setHorizontalGroup(
            insuranceCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCreationTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(insuranceCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(insuranceCompanyCreationTabDesc)
                    .addComponent(insuranceCompanyCreationTabHeading))
                .addContainerGap(622, Short.MAX_VALUE))
            .addGroup(insuranceCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        insuranceCreationTabTitlePanelLayout.setVerticalGroup(
            insuranceCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insuranceCompanyCreationTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(insuranceCompanyCreationTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        insuranceCompanyInfoPanelContainer.setOpaque(false);

        insuranceCompanyInformationPanel.setPreferredSize(new java.awt.Dimension(627, 209));

        jPanel1.setOpaque(false);
        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.PAGE_AXIS));

        addInsuranceCompanyButton.setText("Add Insurance Company");
        addInsuranceCompanyButton.setAlignmentX(0.5F);
        addInsuranceCompanyButton.setMaximumSize(new java.awt.Dimension(300, 50));
        addInsuranceCompanyButton.setMinimumSize(new java.awt.Dimension(300, 50));
        addInsuranceCompanyButton.setPreferredSize(new java.awt.Dimension(300, 50));
        jPanel1.add(addInsuranceCompanyButton);

        javax.swing.GroupLayout insuranceCompanyInformationPanelLayout = new javax.swing.GroupLayout(insuranceCompanyInformationPanel);
        insuranceCompanyInformationPanel.setLayout(insuranceCompanyInformationPanelLayout);
        insuranceCompanyInformationPanelLayout.setHorizontalGroup(
            insuranceCompanyInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyInformationPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(insuranceCompanyNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 86, Short.MAX_VALUE)
                .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, insuranceCompanyInformationPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, insuranceCompanyInformationPanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(companyContactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(207, 207, 207))
        );
        insuranceCompanyInformationPanelLayout.setVerticalGroup(
            insuranceCompanyInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyInformationPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(insuranceCompanyInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(insuranceCompanyNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(companyContactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        javax.swing.GroupLayout insuranceCompanyInfoPanelContainerLayout = new javax.swing.GroupLayout(insuranceCompanyInfoPanelContainer);
        insuranceCompanyInfoPanelContainer.setLayout(insuranceCompanyInfoPanelContainerLayout);
        insuranceCompanyInfoPanelContainerLayout.setHorizontalGroup(
            insuranceCompanyInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyInfoPanelContainerLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(insuranceCompanyInformationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 696, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        insuranceCompanyInfoPanelContainerLayout.setVerticalGroup(
            insuranceCompanyInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(insuranceCompanyInfoPanelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(insuranceCompanyInformationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(299, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(insuranceCreationTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(insuranceCompanyInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(insuranceCreationTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(insuranceCompanyInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton addInsuranceCompanyButton;
    private com.islandstudio.apcare.presentation.component.shared.CompanyContactNumberFieldComponent companyContactNumberFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent emailFieldComponent;
    private javax.swing.JLabel insuranceCompanyCreationTabDesc;
    private javax.swing.JLabel insuranceCompanyCreationTabHeading;
    private javax.swing.JPanel insuranceCompanyInfoPanelContainer;
    private javax.swing.JPanel insuranceCompanyInformationPanel;
    private InsuranceCompanyNameFieldComponent insuranceCompanyNameFieldComponent;
    private javax.swing.JPanel insuranceCreationTabTitlePanel;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel navSectionDisplayPanel;
    // End of variables declaration//GEN-END:variables
}
