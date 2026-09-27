/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Appointment;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.entity.domain.Payment;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.admin.PaymentStatusComboBoxFieldComponent;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author Aaron
 */
public class PaymentDetailView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final PaymentManagementView paymentManagementView;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserCreationView
     */
    public PaymentDetailView() {
        this.mainPanel = null;
        this.paymentManagementView = null;
        this.navSectionComponentHandler = null;

        initComponents();
    }

    public PaymentDetailView(MainPanel mainPanel, PaymentManagementView paymentManagementView, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.paymentManagementView = paymentManagementView;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        paymentCreationTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        paymentCreationTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        paymentCreationTabHeading.setForeground(ColorPalette.POWDER_SKY);
        paymentCreationTabDesc.setForeground(ColorPalette.POWDER_SKY);

        selectedAppointmentInfoPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        paymentDetailPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        selectedAppointmentInfoPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        paymentDetailPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        selectedPaymentLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        selectedPaymentLabel.setForeground(ColorPalette.POWDER_SKY);
        doctorLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        doctorLabel.setForeground(ColorPalette.POWDER_SKY);
        patientLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        patientLabel.setForeground(ColorPalette.POWDER_SKY);
        paymentDateLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        paymentDateLabel.setForeground(ColorPalette.POWDER_SKY);
        paymentDateDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        paymentDateDisplay.setForeground(ColorPalette.POWDER_SKY);
        patientDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        patientDisplay.setForeground(ColorPalette.POWDER_SKY);
        doctorDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        doctorDisplay.setForeground(ColorPalette.POWDER_SKY);
        baseConsultationRateLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        baseConsultationRateLabel.setForeground(ColorPalette.POWDER_SKY);
        labFeeLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        labFeeLabel.setForeground(ColorPalette.POWDER_SKY);
        medicalFeeLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        medicalFeeLabel.setForeground(ColorPalette.POWDER_SKY);
        totalAmountLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        totalAmountLabel.setForeground(ColorPalette.POWDER_SKY);
        discountAmountLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        discountAmountLabel.setForeground(ColorPalette.POWDER_SKY);
        finalAmountLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        finalAmountLabel.setForeground(ColorPalette.POWDER_SKY);
        isIssueCheckbox.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        isIssueCheckbox.setForeground(ColorPalette.POWDER_SKY);
        insuranceCompanyLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        insuranceCompanyLabel.setForeground(ColorPalette.POWDER_SKY);
        insuranceCompanyDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        insuranceCompanyDisplay.setForeground(ColorPalette.POWDER_SKY);

        isIssueCheckbox.setEnabled(false);
        baseConsultanRateComponent.setCurrencyFieldEditable(false);
        totalAmountFieldComponent.setCurrencyFieldEditable(false);
        finalAmountFieldComponent.setCurrencyFieldEditable(false);

        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("Payment Detail", () -> true);
                loadPaymentInformation();
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                selectedPaymentLabel.setText("N/A");
                paymentDateDisplay.setText("N/A");
                patientDisplay.setText("N/A");
                doctorDisplay.setText("N/A");
                insuranceCompanyDisplay.setText("N/A");
                isIssueCheckbox.setSelected(false);

                baseConsultanRateComponent.setFieldValue(0.00);
                labFeeFieldComponent.setFieldValue(0.00);
                medicalFeeFieldComponent.setFieldValue(0.00);
                totalAmountFieldComponent.setFieldValue(0.00);
                discounrtAmountFieldComponent.setFieldValue(0.00);
                finalAmountFieldComponent.setFieldValue(0.00);

                paymentStatusComboBoxFieldComponent.resetComponent();
            }
        });

        paymentStatusComboBoxFieldComponent.onSelectionChange(selectedValue -> {
            isIssueCheckbox.setSelected(selectedValue.equals(PaymentStatus.PENDING_BY_INSURANCE.toString()) || selectedValue.equals(PaymentStatus.PAID_BY_INSURANCE.toString()));
        });

        labFeeFieldComponent.onFieldValueUpdate(this::calculateAmount);
        medicalFeeFieldComponent.onFieldValueUpdate(this::calculateAmount);
        discounrtAmountFieldComponent.onFieldValueUpdate(this::calculateAmount);

        updatePaymentBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                        paymentStatusComboBoxFieldComponent
                },
                () -> JOptionPane.showMessageDialog(mainPanel, "Please review the payment information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE),
                () -> {
                    int confirmation = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to update this payment?", "Update Payment Confirmation", JOptionPane.YES_NO_OPTION);

                    if (confirmation != JOptionPane.YES_OPTION) {
                        return;
                    }

                    Payment payment = paymentManagementView.getSelectedPayment();

                    payment.setLabFee(labFeeFieldComponent.getFieldValue());
                    payment.setMedicalFee(medicalFeeFieldComponent.getFieldValue());
                    payment.setDiscountAmount(discounrtAmountFieldComponent.getFieldValue());
                    payment.setPaymentStatus(PaymentStatus.fromString(paymentStatusComboBoxFieldComponent.getFieldValue()));
                    payment.setIsInsured(isIssueCheckbox.isSelected());

                    payment = AppContext.getContext().getPaymentPersistenceHandler().updatePayment(payment);

                    if (payment != null) {
                        JOptionPane.showMessageDialog(mainPanel, "Payment updated successfully!", "Update Payment", JOptionPane.INFORMATION_MESSAGE);
                        mainPanel.getContentDisplayComponent().switchContentView(PanelView.PAYMENT_MANAGEMENT_VIEW);
                    } else {
                        JOptionPane.showMessageDialog(mainPanel, "Error occurred while updating payment.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
        );
    }

    private void loadPaymentInformation() {
        Payment payment = paymentManagementView.getSelectedPayment();

        if (payment == null) return;

        selectedPaymentLabel.setText(payment.getPaymentId());
        paymentDateDisplay.setText(payment.getDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler().getById(payment.getAppointmentId());
        Patient patient = AppContext.getContext().getPatientPersistenceHandler().getById(appointment.getPatientId());
        Doctor doctor = AppContext.getContext().getDoctorPersistenceHandler().getById(payment.getDoctorId());

        patientDisplay.setText(patient.getFullName() == null ? "N/A" : patient.getFullName());
        doctorDisplay.setText(doctor.getFullName() == null ? "N/A" : doctor.getFullName());
        insuranceCompanyDisplay.setText(patient.getInsuranceCompany() == null ? "N/A" : patient.getInsuranceCompany());
        baseConsultanRateComponent.setFieldValue(payment.getConsultantFee());
        labFeeFieldComponent.setFieldValue(payment.getLabFee());
        medicalFeeFieldComponent.setFieldValue(payment.getMedicalFee());
        totalAmountFieldComponent.setFieldValue(payment.getTotalAmount());
        discounrtAmountFieldComponent.setFieldValue(payment.getDiscountAmount());
        finalAmountFieldComponent.setFieldValue(payment.getFinalAmount());

        isIssueCheckbox.setSelected(payment.getPaymentStatus() == PaymentStatus.PENDING_BY_INSURANCE || payment.getPaymentStatus() == PaymentStatus.PAID_BY_INSURANCE);
        paymentStatusComboBoxFieldComponent.setFieldValue(payment.getPaymentStatus().toString());

        calculateAmount();
    }

    private void calculateAmount() {
        double baseConsultationRate = baseConsultanRateComponent.getFieldValue();
        double labFee = labFeeFieldComponent.getFieldValue();
        double medicalFee = medicalFeeFieldComponent.getFieldValue();

        double totalAmount = baseConsultationRate + labFee + medicalFee;

        totalAmountFieldComponent.setFieldValue(totalAmount);

        double discountAmount = discounrtAmountFieldComponent.getFieldValue();
        double finalAmount = totalAmount - discountAmount;

        finalAmountFieldComponent.setFieldValue(finalAmount);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        paymentCreationTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        paymentCreationTabHeading = new javax.swing.JLabel();
        paymentCreationTabDesc = new javax.swing.JLabel();
        paymentInfoPanelContainer = new javax.swing.JPanel();
        selectedAppointmentInfoPanel = new javax.swing.JPanel();
        selectedPaymentLabel = new javax.swing.JLabel();
        doctorLabel = new javax.swing.JLabel();
        patientLabel = new javax.swing.JLabel();
        paymentDateLabel = new javax.swing.JLabel();
        paymentDateDisplay = new javax.swing.JLabel();
        patientDisplay = new javax.swing.JLabel();
        doctorDisplay = new javax.swing.JLabel();
        insuranceCompanyLabel = new javax.swing.JLabel();
        insuranceCompanyDisplay = new javax.swing.JLabel();
        paymentDetailPanel = new javax.swing.JPanel();
        baseConsultationRateLabel = new javax.swing.JLabel();
        labFeeLabel = new javax.swing.JLabel();
        medicalFeeLabel = new javax.swing.JLabel();
        totalAmountLabel = new javax.swing.JLabel();
        discountAmountLabel = new javax.swing.JLabel();
        finalAmountLabel = new javax.swing.JLabel();
        baseConsultanRateComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);
        paymentStatusComboBoxFieldComponent = new PaymentStatusComboBoxFieldComponent();
        updatePaymentBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.CREATE_PAYMENT, 150, 40);
        labFeeFieldComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);
        medicalFeeFieldComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);
        isIssueCheckbox = new javax.swing.JCheckBox();
        totalAmountFieldComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);
        discounrtAmountFieldComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);
        finalAmountFieldComponent = new com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent(150, 40);

        paymentCreationTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        paymentCreationTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        paymentCreationTabHeading.setText("Payment Detail");

        paymentCreationTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        paymentCreationTabDesc.setText("Manage payment detail and status");

        javax.swing.GroupLayout paymentCreationTabTitlePanelLayout = new javax.swing.GroupLayout(paymentCreationTabTitlePanel);
        paymentCreationTabTitlePanel.setLayout(paymentCreationTabTitlePanelLayout);
        paymentCreationTabTitlePanelLayout.setHorizontalGroup(
            paymentCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentCreationTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(paymentCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paymentCreationTabDesc)
                    .addComponent(paymentCreationTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(paymentCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        paymentCreationTabTitlePanelLayout.setVerticalGroup(
            paymentCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentCreationTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentCreationTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        paymentInfoPanelContainer.setOpaque(false);

        selectedPaymentLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        selectedPaymentLabel.setText("N/A");
        selectedPaymentLabel.setToolTipText("");
        selectedPaymentLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        selectedPaymentLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        selectedPaymentLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        doctorLabel.setText("Doctor:");
        doctorLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        doctorLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        doctorLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        patientLabel.setText("Patient:");
        patientLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        patientLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        patientLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        paymentDateLabel.setText("Date:");
        paymentDateLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        paymentDateLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        paymentDateLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        paymentDateDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paymentDateDisplay.setText("N/A");
        paymentDateDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        paymentDateDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        paymentDateDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        patientDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        patientDisplay.setText("N/A");
        patientDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        patientDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        patientDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        doctorDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        doctorDisplay.setText("N/A");
        doctorDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        doctorDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        doctorDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        insuranceCompanyLabel.setText("Insurance Company:");
        insuranceCompanyLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        insuranceCompanyDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        insuranceCompanyDisplay.setText("N/A");
        insuranceCompanyDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        insuranceCompanyDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        javax.swing.GroupLayout selectedAppointmentInfoPanelLayout = new javax.swing.GroupLayout(selectedAppointmentInfoPanel);
        selectedAppointmentInfoPanel.setLayout(selectedAppointmentInfoPanelLayout);
        selectedAppointmentInfoPanelLayout.setHorizontalGroup(
            selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(selectedAppointmentInfoPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(doctorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(patientLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(paymentDateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(insuranceCompanyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(doctorDisplay, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                    .addComponent(patientDisplay, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(paymentDateDisplay, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(insuranceCompanyDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(27, 27, 27))
            .addGroup(selectedAppointmentInfoPanelLayout.createSequentialGroup()
                .addGap(125, 125, 125)
                .addComponent(selectedPaymentLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(149, Short.MAX_VALUE))
        );
        selectedAppointmentInfoPanelLayout.setVerticalGroup(
            selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(selectedAppointmentInfoPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(selectedPaymentLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(paymentDateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paymentDateDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(patientDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(patientLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(doctorDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(doctorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(selectedAppointmentInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(insuranceCompanyLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(insuranceCompanyDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        baseConsultationRateLabel.setText("Base Consultation Rate:");
        baseConsultationRateLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        baseConsultationRateLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        baseConsultationRateLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        labFeeLabel.setText("Lab Fee:");
        labFeeLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        labFeeLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        labFeeLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        medicalFeeLabel.setText("Medical Fee:");
        medicalFeeLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        medicalFeeLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        medicalFeeLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        totalAmountLabel.setText("Total Amount:");
        totalAmountLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        totalAmountLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        totalAmountLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        discountAmountLabel.setText("Discount Amount:");
        discountAmountLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        discountAmountLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        discountAmountLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        finalAmountLabel.setText("Final Amount:");
        finalAmountLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        finalAmountLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        finalAmountLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        baseConsultanRateComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        updatePaymentBtn.setText("Update Payment");

        labFeeFieldComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        medicalFeeFieldComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        isIssueCheckbox.setText("Pay by Insurance");

        totalAmountFieldComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        discounrtAmountFieldComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        finalAmountFieldComponent.setPreferredSize(new java.awt.Dimension(150, 42));

        javax.swing.GroupLayout paymentDetailPanelLayout = new javax.swing.GroupLayout(paymentDetailPanel);
        paymentDetailPanel.setLayout(paymentDetailPanelLayout);
        paymentDetailPanelLayout.setHorizontalGroup(
            paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, paymentDetailPanelLayout.createSequentialGroup()
                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(isIssueCheckbox))
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addGap(27, 27, 27)
                        .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                                .addComponent(finalAmountLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGap(24, 24, 24))
                            .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(paymentStatusComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(discountAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(baseConsultationRateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(medicalFeeLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                                        .addComponent(labFeeLabel, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(totalAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 33, Short.MAX_VALUE)))
                        .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labFeeFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(medicalFeeFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(totalAmountFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(discounrtAmountFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(baseConsultanRateComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(finalAmountFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(updatePaymentBtn, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(27, 27, 27))
        );
        paymentDetailPanelLayout.setVerticalGroup(
            paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(baseConsultationRateLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(baseConsultanRateComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addComponent(labFeeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(medicalFeeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(paymentDetailPanelLayout.createSequentialGroup()
                        .addComponent(labFeeFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(medicalFeeFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paymentDetailPanelLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(totalAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(discountAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(finalAmountLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, paymentDetailPanelLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(totalAmountFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(discounrtAmountFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(finalAmountFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(isIssueCheckbox)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(paymentDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paymentStatusComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(updatePaymentBtn, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17))
        );

        javax.swing.GroupLayout paymentInfoPanelContainerLayout = new javax.swing.GroupLayout(paymentInfoPanelContainer);
        paymentInfoPanelContainer.setLayout(paymentInfoPanelContainerLayout);
        paymentInfoPanelContainerLayout.setHorizontalGroup(
            paymentInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentInfoPanelContainerLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(selectedAppointmentInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(68, 68, 68)
                .addComponent(paymentDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(104, Short.MAX_VALUE))
        );
        paymentInfoPanelContainerLayout.setVerticalGroup(
            paymentInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(paymentInfoPanelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(paymentInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(paymentDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(selectedAppointmentInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(170, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(paymentCreationTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(paymentInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(paymentCreationTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paymentInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent baseConsultanRateComponent;
    private javax.swing.JLabel baseConsultationRateLabel;
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent discounrtAmountFieldComponent;
    private javax.swing.JLabel discountAmountLabel;
    private javax.swing.JLabel doctorDisplay;
    private javax.swing.JLabel doctorLabel;
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent finalAmountFieldComponent;
    private javax.swing.JLabel finalAmountLabel;
    private javax.swing.JLabel insuranceCompanyDisplay;
    private javax.swing.JLabel insuranceCompanyLabel;
    private javax.swing.JCheckBox isIssueCheckbox;
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent labFeeFieldComponent;
    private javax.swing.JLabel labFeeLabel;
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent medicalFeeFieldComponent;
    private javax.swing.JLabel medicalFeeLabel;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JLabel patientDisplay;
    private javax.swing.JLabel patientLabel;
    private javax.swing.JLabel paymentCreationTabDesc;
    private javax.swing.JLabel paymentCreationTabHeading;
    private javax.swing.JPanel paymentCreationTabTitlePanel;
    private javax.swing.JLabel paymentDateDisplay;
    private javax.swing.JLabel paymentDateLabel;
    private javax.swing.JPanel paymentDetailPanel;
    private javax.swing.JPanel paymentInfoPanelContainer;
    private PaymentStatusComboBoxFieldComponent paymentStatusComboBoxFieldComponent;
    private javax.swing.JPanel selectedAppointmentInfoPanel;
    private javax.swing.JLabel selectedPaymentLabel;
    private com.islandstudio.apcare.presentation.component.admin.CurrencyFieldComponent totalAmountFieldComponent;
    private javax.swing.JLabel totalAmountLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updatePaymentBtn;
    // End of variables declaration//GEN-END:variables
}
