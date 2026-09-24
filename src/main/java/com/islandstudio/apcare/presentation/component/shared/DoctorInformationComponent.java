/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.Specialization;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.Department;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.view.admin.DoctorDetailView;
import com.islandstudio.apcare.result.DoctorResult;

import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Aaron
 */
public class DoctorInformationComponent extends javax.swing.JPanel implements ComponentConfiguration, ResettableComponent {
    private final DoctorDetailView doctorDetailView;
    private final MainPanel mainPanel;

    /**
     * Creates new form PatientInformationComponent
     */
    public DoctorInformationComponent() {
        this.mainPanel = null;
        this.doctorDetailView = null;

        initComponents();
    }

    public DoctorInformationComponent(MainPanel mainPanel, DoctorDetailView doctorDetailView) {
        this.mainPanel = mainPanel;
        this.doctorDetailView = doctorDetailView;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        doctorInfoLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        doctorInfoLabel.setForeground(ColorPalette.POWDER_SKY);

        departmentLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        departmentLabel.setForeground(ColorPalette.POWDER_SKY);
        departmentDisplayLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        departmentDisplayLabel.setForeground(ColorPalette.POWDER_SKY);

        medicalManagerLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        medicalManagerLabel.setForeground(ColorPalette.POWDER_SKY);

        medicalManagerDisplayLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        medicalManagerDisplayLabel.setForeground(ColorPalette.POWDER_SKY);

        baseConsultationRateLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        baseConsultationRateLabel.setForeground(ColorPalette.POWDER_SKY);

        specializationLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        specializationLabel.setForeground(ColorPalette.POWDER_SKY);

        if (doctorDetailView == null) {
            assignMedicalManagerBtn.setVisible(false);
            assignMedicalManagerBtn.setEnabled(false);
            baseConsultationRateFieldComponent.setBaseConsultationRateFieldEditable(false);
        }

        assignMedicalManagerBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        assignMedicalManagerBtn.setForeground(ColorPalette.POWDER_SKY);
        assignMedicalManagerBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        assignMedicalManagerBtn.setActionCommand(ActionCommand.RENDER_ASSIGN_MEDICAL_MANAGER_VIEW);
        assignMedicalManagerBtn.addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), ActionCommand.RENDER_ASSIGN_MEDICAL_MANAGER_VIEW)) return;

            if (!assignMedicalManagerBtn.isEnabled() || !assignMedicalManagerBtn.isVisible()) return;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.MEDICAL_MANAGER_ASSIGNMENT_VIEW);
        });

        updateDoctorInfoButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {}, () -> {},
                () -> {
                    Doctor doctor = doctorDetailView == null // Check if doctor detail view is null
                            ? UserContext.getInstance().getCurrentActiveUser() instanceof Doctor d // If doctor detail view is null, then check if current active user is a doctor
                            ? d : null // If current active user is not a doctor, then return null
                            : doctorDetailView.getDoctorManagementView().getSelectedDoctor(); // If doctor detail view is not null, then get the selected doctor from the doctor management view

                    if (doctor == null) return;

                    doctor.setSpecialization(Specialization.fromString(specializationComboBoxFieldComponent.getFieldValue()));
                    doctor.setBaseConsultationRate(baseConsultationRateFieldComponent.getFieldValue());
                    doctor.setQualification(doctorQualificationComponent.getQualificationInString());

                    DoctorResult.UpdateDoctorResult result = AppContext.getContext().getDoctorPersistenceHandler().updateDoctor(doctor);

                    switch (result) {
                        case DoctorResult.UpdateDoctorResult.Success(Doctor updatedDoctor) -> {
                            JOptionPane.showMessageDialog(
                                    mainPanel,
                                    "Doctor information updated successfully.",
                                    "Update Doctor Information",
                                    JOptionPane.INFORMATION_MESSAGE
                            );

                            User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                            if (currentActiveUser instanceof Doctor d && d.getDoctorId().equals(updatedDoctor.getDoctorId())) {
                                d.setSpecialization(updatedDoctor.getSpecialization());
                                d.setBaseConsultationRate(updatedDoctor.getBaseConsultationRate());
                                d.setQualification(updatedDoctor.getQualification());
                            }

                            loadDoctorInformation();
                        }

                        case DoctorResult.UpdateDoctorResult.DoctorNotFound(_) -> JOptionPane.showMessageDialog(
                                mainPanel,
                                "Doctor not found.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );

                        case DoctorResult.UpdateDoctorResult.Error(_) -> JOptionPane.showMessageDialog(
                                mainPanel,
                                "Error occurred while updating the doctor information.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
        });
    }

    public void loadDoctorInformation() {
        Doctor doctor = doctorDetailView == null // Check if doctor detail view is null
                ? UserContext.getInstance().getCurrentActiveUser() instanceof Doctor d // If doctor detail view is null, then check if current active user is a doctor
                ? d : null // If current active user is not a doctor, then return null
                : doctorDetailView.getDoctorManagementView().getSelectedDoctor(); // If doctor detail view is not null, then get the selected doctor from the doctor management view

        if (doctor == null) return;

        Department department = doctor.getDepartmentId() != null
                ? AppContext.getContext().getDepartmentPersistenceHandler().getById(doctor.getDepartmentId())
                : null;
        MedicalManager medicalManager = doctor.getMedicalManagerId() != null
                ? AppContext.getContext().getMedicalManagerPersistenceHandler().getById(doctor.getMedicalManagerId())
                : null;

        departmentDisplayLabel.setText(department == null ? "Unassigned" : department.getDepartmentName());
        medicalManagerDisplayLabel.setText(medicalManager == null ? "Unassigned" : medicalManager.getFullName());
        specializationComboBoxFieldComponent.setFieldValue(doctor.getSpecialization() != null ? doctor.getSpecialization().toString() : null);
        baseConsultationRateFieldComponent.setFieldValue(doctor.getBaseConsultationRate());

        doctorQualificationComponent.updateQualificationList(doctor.getQualification().split("/"));
    }

    @Override
    public void resetComponent() {
        departmentDisplayLabel.setText("Unassigned");
        specializationComboBoxFieldComponent.resetComponent();
        baseConsultationRateFieldComponent.resetComponent();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        doctorInfoLabel = new javax.swing.JLabel();
        updateDoctorInfoButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_PATIENT_INFO);
        departmentLabel = new javax.swing.JLabel();
        departmentDisplayLabel = new javax.swing.JLabel();
        medicalManagerLabel = new javax.swing.JLabel();
        baseConsultationRateFieldComponent = new com.islandstudio.apcare.presentation.component.shared.BaseConsultationRateFieldComponent();
        baseConsultationRateLabel = new javax.swing.JLabel();
        specializationComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.SpecializationComboBoxFieldComponent();
        specializationLabel = new javax.swing.JLabel();
        medicalManagerDisplayLabel = new javax.swing.JLabel();
        assignMedicalManagerBtn = new javax.swing.JButton();
        doctorQualificationComponent = new com.islandstudio.apcare.presentation.component.shared.DoctorQualificationComponent(this);

        setMaximumSize(new java.awt.Dimension(950, 550));
        setPreferredSize(new java.awt.Dimension(900, 550));

        doctorInfoLabel.setText("Doctor Information");

        updateDoctorInfoButton.setText("Update Doctor Info");
        updateDoctorInfoButton.setPreferredSize(new java.awt.Dimension(200, 50));

        departmentLabel.setText("Department:");
        departmentLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        departmentLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        departmentLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        departmentDisplayLabel.setText("Unassigned");
        departmentDisplayLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        departmentDisplayLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        departmentDisplayLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        medicalManagerLabel.setText("Assigned Medical Manager:");
        medicalManagerLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        medicalManagerLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        medicalManagerLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        baseConsultationRateLabel.setText("Base Consultation Rate:");
        baseConsultationRateLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        baseConsultationRateLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        baseConsultationRateLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        specializationLabel.setText("Specialization:");
        specializationLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        specializationLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        specializationLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        medicalManagerDisplayLabel.setText("Unassigned");
        medicalManagerDisplayLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        medicalManagerDisplayLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        medicalManagerDisplayLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        assignMedicalManagerBtn.setText("Assign Medical Manager");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(doctorQualificationComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(updateDoctorInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(departmentLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(doctorInfoLabel)
                            .addComponent(medicalManagerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(specializationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(baseConsultationRateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(98, 98, 98)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(specializationComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(departmentDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(baseConsultationRateFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(medicalManagerDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(assignMedicalManagerBtn)))
                        .addContainerGap(15, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(doctorInfoLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(departmentLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(departmentDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(medicalManagerLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(medicalManagerDisplayLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(assignMedicalManagerBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(specializationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(specializationComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(baseConsultationRateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(updateDoctorInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(baseConsultationRateFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(18, 18, 18)
                            .addComponent(doctorQualificationComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton assignMedicalManagerBtn;
    private com.islandstudio.apcare.presentation.component.shared.BaseConsultationRateFieldComponent baseConsultationRateFieldComponent;
    private javax.swing.JLabel baseConsultationRateLabel;
    private javax.swing.JLabel departmentDisplayLabel;
    private javax.swing.JLabel departmentLabel;
    private javax.swing.JLabel doctorInfoLabel;
    private com.islandstudio.apcare.presentation.component.shared.DoctorQualificationComponent doctorQualificationComponent;
    private javax.swing.JLabel medicalManagerDisplayLabel;
    private javax.swing.JLabel medicalManagerLabel;
    private com.islandstudio.apcare.presentation.component.shared.SpecializationComboBoxFieldComponent specializationComboBoxFieldComponent;
    private javax.swing.JLabel specializationLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updateDoctorInfoButton;
    // End of variables declaration//GEN-END:variables
}
