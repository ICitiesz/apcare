/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.view.admin.PatientDetailView;
import com.islandstudio.apcare.result.PatientResult;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Aaron
 */
public class PatientInformationComponent extends javax.swing.JPanel implements ComponentConfiguration, ResettableComponent {
    private final PatientDetailView patientDetailView;
    private final MainPanel mainPanel;

    /**
     * Creates new form PatientInformationComponent
     */
    public PatientInformationComponent() {
        this.mainPanel = null;
        this.patientDetailView = null;

        initComponents();
    }

    public PatientInformationComponent(MainPanel mainPanel, PatientDetailView patientDetailView) {
        this.mainPanel = mainPanel;
        this.patientDetailView = patientDetailView;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        patientInfoLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        patientInfoLabel.setForeground(ColorPalette.POWDER_SKY);

        bloodTypeLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        bloodTypeLabel.setForeground(ColorPalette.POWDER_SKY);
        bloodTypeDisplayLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        bloodTypeDisplayLabel.setForeground(ColorPalette.POWDER_SKY);

        insuranceCompanyLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        insuranceCompanyLabel.setForeground(ColorPalette.POWDER_SKY);

        emergencyContactLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        emergencyContactLabel.setForeground(ColorPalette.POWDER_SKY);

        updatePatientInfoButton.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                        emergencyContactNumberFieldComponent
                },
                () -> JOptionPane.showMessageDialog(mainPanel, "Please review the information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE),
                () -> {
                    Patient patient = patientDetailView == null // Check if patient detail view is null
                            ? UserContext.getInstance().getCurrentActiveUser() instanceof Patient p // If patient detail view is null, then check if current active user is a patient
                            ? p : null // If current active user is not a patient, then return null
                            : patientDetailView.getPatientManagementView().getSelectedPatient(); // If patient detail view is not null, then get the selected patient from the patient management view

                    if (patient == null) return;

                    patient.setInsuranceCompany(insuranceCompanyComboBoxFieldComponent.getFieldValue());
                    patient.setEmergencyContact(emergencyContactNumberFieldComponent.getFieldValue());

                    PatientResult.UpdatePatientResult result = AppContext.getContext().getPatientPersistenceHandler().updatePatient(patient);

                    switch (result) {
                        case PatientResult.UpdatePatientResult.Success(Patient updatedPatient) -> {
                            JOptionPane.showMessageDialog(
                                    mainPanel,
                                    "Patient information updated successfully!",
                                    "Update Patient Information",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                            if (currentActiveUser instanceof Patient p && p.getPatientId().equals(updatedPatient.getPatientId())) {
                                p.setInsuranceCompany(updatedPatient.getInsuranceCompany());
                                p.setEmergencyContact(updatedPatient.getEmergencyContact());
                            }

                            loadPatientInformation();
                        }

                        case PatientResult.UpdatePatientResult.PatientNotFound(_) -> JOptionPane.showMessageDialog(
                                mainPanel, "Patient not found.", "Error", JOptionPane.ERROR_MESSAGE
                        );

                        case PatientResult.UpdatePatientResult.Error(_) -> JOptionPane.showMessageDialog(
                                mainPanel, "Error occurred while updating patient information", "Error", JOptionPane.ERROR_MESSAGE
                        );
                    }

                });
    }

    public void loadPatientInformation() {
        Patient patient = patientDetailView == null // Check if patient detail view is null
                ? UserContext.getInstance().getCurrentActiveUser() instanceof Patient p // If patient detail view is null, then check if current active user is a patient
                ? p : null // If current active user is not a patient, then return null
                : patientDetailView.getPatientManagementView().getSelectedPatient(); // If patient detail view is not null, then get the selected patient from the patient management view

        if (patient == null) return;

        bloodTypeDisplayLabel.setText(patient.getBloodType() == null ? "Unknown" : patient.getBloodType().toString());
        insuranceCompanyComboBoxFieldComponent.setFieldValue(patient.getInsuranceCompany() == null ? "Unassigned" : patient.getInsuranceCompany());
        emergencyContactNumberFieldComponent.setFieldValue(patient.getEmergencyContact());
    }

    @Override
    public void resetComponent() {
        bloodTypeDisplayLabel.setText("Unknown");
        insuranceCompanyComboBoxFieldComponent.resetComponent();
        emergencyContactNumberFieldComponent.resetComponent();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        patientInfoLabel = new javax.swing.JLabel();
        emergencyContactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.patient.EmergencyContactNumberFieldComponent();
        insuranceCompanyComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.InsuranceCompanyComboBoxFieldComponent(250, 40);
        updatePatientInfoButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_PATIENT_INFO);
        insuranceCompanyLabel = new javax.swing.JLabel();
        bloodTypeLabel = new javax.swing.JLabel();
        bloodTypeDisplayLabel = new javax.swing.JLabel();
        emergencyContactLabel = new javax.swing.JLabel();

        setMaximumSize(new java.awt.Dimension(950, 320));
        setPreferredSize(new java.awt.Dimension(700, 320));

        patientInfoLabel.setText("Patient Information");

        insuranceCompanyComboBoxFieldComponent.setMaximumSize(new java.awt.Dimension(250, 40));
        insuranceCompanyComboBoxFieldComponent.setMinimumSize(new java.awt.Dimension(250, 40));
        insuranceCompanyComboBoxFieldComponent.setPreferredSize(new java.awt.Dimension(250, 42));

        updatePatientInfoButton.setText("Update Patient Info");
        updatePatientInfoButton.setPreferredSize(new java.awt.Dimension(200, 50));

        insuranceCompanyLabel.setText("Insurance Company:");
        insuranceCompanyLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        bloodTypeLabel.setText("Blood Type:");
        bloodTypeLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        bloodTypeLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        bloodTypeLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        bloodTypeDisplayLabel.setText("Unknown");
        bloodTypeDisplayLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        bloodTypeDisplayLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        bloodTypeDisplayLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        emergencyContactLabel.setText("Emergency Contact:");
        emergencyContactLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        emergencyContactLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        emergencyContactLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(patientInfoLabel)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(bloodTypeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(155, 155, 155)
                        .addComponent(bloodTypeDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(insuranceCompanyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(emergencyContactLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(95, 95, 95)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emergencyContactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(insuranceCompanyComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(110, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(updatePatientInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(patientInfoLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bloodTypeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(bloodTypeDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(insuranceCompanyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(2, 2, 2))
                    .addComponent(insuranceCompanyComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emergencyContactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emergencyContactLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(updatePatientInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel bloodTypeDisplayLabel;
    private javax.swing.JLabel bloodTypeLabel;
    private javax.swing.JLabel emergencyContactLabel;
    private com.islandstudio.apcare.presentation.component.patient.EmergencyContactNumberFieldComponent emergencyContactNumberFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.InsuranceCompanyComboBoxFieldComponent insuranceCompanyComboBoxFieldComponent;
    private javax.swing.JLabel insuranceCompanyLabel;
    private javax.swing.JLabel patientInfoLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updatePatientInfoButton;
    // End of variables declaration//GEN-END:variables


    public InsuranceCompanyComboBoxFieldComponent getInsuranceCompanyComboBoxFieldComponent() {
        return insuranceCompanyComboBoxFieldComponent;
    }
}
