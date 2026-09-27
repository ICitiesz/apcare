/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.LabRequestPriority;
import com.islandstudio.apcare.constant.LabRequestStatus;
import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.LabRequest;
import com.islandstudio.apcare.entity.Payment;
import com.islandstudio.apcare.entity.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;

/**
 *
 * @author Aaron
 */
public class AdminHomeView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;

    /**
     * Creates new form AdminHomeView
     */
    public AdminHomeView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        greetingPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        greetingPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        greetingLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(36f));
        greetingLabel.setForeground(ColorPalette.POWDER_SKY);
        userLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(36f));
        userLabel.setForeground(ColorPalette.POWDER_SKY);
        userStatisticOverviewLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(24f));
        userStatisticOverviewLabel.setForeground(ColorPalette.POWDER_SKY);
        paymentStatisticOverviewLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(24f));
        paymentStatisticOverviewLabel.setForeground(ColorPalette.POWDER_SKY);
        labRequestStatisticOverviewLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(24f));
        labRequestStatisticOverviewLabel.setForeground(ColorPalette.POWDER_SKY);

        configureUserStatisticPanel();
        configurePaymentStatisticPanel();
        configureLabRequestStatisticPanel();

        mainPanel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateUserLabel();
                updateUserStatisticalPanel();
                updatePaymentStatisticalPanel();
                updateLabRequestStatisticalPanel();
            }
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateUserLabel();
                updateUserStatisticalPanel();
                updatePaymentStatisticalPanel();
                updateLabRequestStatisticalPanel();
            }
        });
    }

    private void updateUserLabel() {
        User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

        if (currentActiveUser != null) {
            userLabel.setText(currentActiveUser.getFullName());
        }
    }

    private void updateUserStatisticalPanel() {
        List<User> allUser = AppContext.getContext().getUserPersistenceHandler().getAll();

        totalUserCount.setText(String.valueOf(allUser.size()));
        totalAdminCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.ADMIN).count()));
        totalDoctorCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.DOCTOR).count()));
        totalMedicalManagerCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.MEDICAL_MANAGER).count()));
        totalPatientCount.setText(String.valueOf(allUser.stream().filter(x -> x.getRole() == Role.PATIENT).count()));
    }

    private void updatePaymentStatisticalPanel() {
        List<Payment> allPayment = AppContext.getContext().getPaymentPersistenceHandler().getAll();

        totalPaymentCount.setText(String.valueOf(allPayment.size()));
        totalPaymentPendingCount.setText(String.valueOf(allPayment.stream().filter(x -> x.getPaymentStatus() == PaymentStatus.PENDING).count()));
        totalPaymentPendingByInsuranceCount.setText(String.valueOf(allPayment.stream().filter(x -> x.getPaymentStatus() == PaymentStatus.PENDING_BY_INSURANCE).count()));
        totalPaymentPaidCount.setText(String.valueOf(allPayment.stream().filter(x -> x.getPaymentStatus() == PaymentStatus.PAID).count()));
        totalPaymentPaidByInsuranceCount.setText(String.valueOf(allPayment.stream().filter(x -> x.getPaymentStatus() == PaymentStatus.PAID_BY_INSURANCE).count()));
    }

    private void updateLabRequestStatisticalPanel() {
        List<LabRequest> allLabRequest = AppContext.getContext().getLabRequestPersistenceHandler().getAll().stream()
                .filter(labRequest -> labRequest.getRequestStatus().equalsIgnoreCase(LabRequestStatus.PENDING.toString())
                        || labRequest.getRequestStatus().equalsIgnoreCase(LabRequestStatus.REJECTED.toString()))
                .toList();

        totalLabRequestCount.setText(String.valueOf(allLabRequest.size()));
        totalLowPriorityCount.setText(String.valueOf(allLabRequest.stream().filter(x -> x.getPriority().equalsIgnoreCase(LabRequestPriority.LOW.toString())).count()));
        totalNormalPriorityCount.setText(String.valueOf(allLabRequest.stream().filter(x -> x.getPriority().equalsIgnoreCase(LabRequestPriority.NORMAL.toString())).count()));
        totalHighPriorityCount.setText(String.valueOf(allLabRequest.stream().filter(x -> x.getPriority().equalsIgnoreCase(LabRequestPriority.HIGH.toString())).count()));
    }

    private void configureUserStatisticPanel() {
        userStatisticPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        userStatisticPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalUserCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalAdminCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalDoctorCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalMedicalManagerCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPatientCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalUserCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalUserCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalUserCount.setForeground(ColorPalette.POWDER_SKY);

        totalAdminCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalAdminCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalAdminCount.setForeground(ColorPalette.POWDER_SKY);

        totalDoctorCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalDoctorCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalDoctorCount.setForeground(ColorPalette.POWDER_SKY);

        totalMedicalManagerCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalMedicalManagerCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalMedicalManagerCount.setForeground(ColorPalette.POWDER_SKY);

        totalPatientCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPatientCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPatientCount.setForeground(ColorPalette.POWDER_SKY);

        totalUserCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalUserCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalAdminCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalAdminCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalDoctorCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalDoctorCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalMedicalManagerCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalMedicalManagerCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPatientCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPatientCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
    }

    private void configurePaymentStatisticPanel() {
        paymentStatisticPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        paymentStatisticPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalPaymentCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPaymentPendingCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPaymentPendingByInsuranceCountCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPaymentPaidCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalPaymentPaidByInsuranceCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalPaymentCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPaymentCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPaymentCount.setForeground(ColorPalette.POWDER_SKY);

        totalPaymentPendingCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPaymentPendingCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPaymentPendingCount.setForeground(ColorPalette.POWDER_SKY);

        totalPaymentPendingByInsuranceCountCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPaymentPendingByInsuranceCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPaymentPendingByInsuranceCount.setForeground(ColorPalette.POWDER_SKY);

        totalPaymentPaidCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPaymentPaidCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPaymentPaidCount.setForeground(ColorPalette.POWDER_SKY);

        totalPaymentPaidByInsuranceCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalPaymentPaidByInsuranceCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalPaymentPaidByInsuranceCount.setForeground(ColorPalette.POWDER_SKY);

        totalPaymentCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPendingCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPendingCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPendingByInsuranceCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPendingByInsuranceCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPaidCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPaidCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPaidByInsuranceCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalPaymentPaidByInsuranceCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
    }

    private void configureLabRequestStatisticPanel() {
        labRequestStatisticPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        labRequestStatisticPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalLabRequestCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalLowPriorityCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalNormalPriorityCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        totalHighPriorityCountPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        totalLabRequestCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalLabRequestCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalLabRequestCount.setForeground(ColorPalette.POWDER_SKY);

        totalLowPriorityCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalLowPriorityCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalLowPriorityCount.setForeground(ColorPalette.POWDER_SKY);

        totalNormalPriorityCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalNormalPriorityCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalNormalPriorityCount.setForeground(ColorPalette.POWDER_SKY);

        totalHighPriorityCountPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        totalHighPriorityCountLabel.setForeground(ColorPalette.POWDER_SKY);
        totalHighPriorityCount.setForeground(ColorPalette.POWDER_SKY);

        totalLabRequestCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalLabRequestCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalLowPriorityCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalLowPriorityCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalNormalPriorityCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalNormalPriorityCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalHighPriorityCountLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
        totalHighPriorityCount.setFont(FontManager.getGoogleSansSemiBold().deriveFont(22f));
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        greetingPanel = new javax.swing.JPanel();
        greetingLabel = new javax.swing.JLabel();
        userLabel = new javax.swing.JLabel();
        userStatisticPanel = new javax.swing.JPanel();
        totalUserCountPanel = new javax.swing.JPanel();
        totalUserCountLabel = new javax.swing.JLabel();
        totalUserCount = new javax.swing.JLabel();
        totalAdminCountPanel = new javax.swing.JPanel();
        totalAdminCountLabel = new javax.swing.JLabel();
        totalAdminCount = new javax.swing.JLabel();
        totalMedicalManagerCountPanel = new javax.swing.JPanel();
        totalMedicalManagerCountLabel = new javax.swing.JLabel();
        totalMedicalManagerCount = new javax.swing.JLabel();
        totalDoctorCountPanel = new javax.swing.JPanel();
        totalDoctorCountLabel = new javax.swing.JLabel();
        totalDoctorCount = new javax.swing.JLabel();
        totalPatientCountPanel = new javax.swing.JPanel();
        totalPatientCountLabel = new javax.swing.JLabel();
        totalPatientCount = new javax.swing.JLabel();
        paymentStatisticPanel = new javax.swing.JPanel();
        totalPaymentCountPanel = new javax.swing.JPanel();
        totalPaymentCountLabel = new javax.swing.JLabel();
        totalPaymentCount = new javax.swing.JLabel();
        totalPaymentPendingCountPanel = new javax.swing.JPanel();
        totalPaymentPendingCountLabel = new javax.swing.JLabel();
        totalPaymentPendingCount = new javax.swing.JLabel();
        totalPaymentPendingByInsuranceCountCountPanel = new javax.swing.JPanel();
        totalPaymentPendingByInsuranceCountLabel = new javax.swing.JLabel();
        totalPaymentPendingByInsuranceCount = new javax.swing.JLabel();
        totalPaymentPaidCountPanel = new javax.swing.JPanel();
        totalPaymentPaidCountLabel = new javax.swing.JLabel();
        totalPaymentPaidCount = new javax.swing.JLabel();
        totalPaymentPaidByInsuranceCountPanel = new javax.swing.JPanel();
        totalPaymentPaidByInsuranceCountLabel = new javax.swing.JLabel();
        totalPaymentPaidByInsuranceCount = new javax.swing.JLabel();
        labRequestStatisticPanel = new javax.swing.JPanel();
        totalLabRequestCountPanel = new javax.swing.JPanel();
        totalLabRequestCountLabel = new javax.swing.JLabel();
        totalLabRequestCount = new javax.swing.JLabel();
        totalLowPriorityCountPanel = new javax.swing.JPanel();
        totalLowPriorityCountLabel = new javax.swing.JLabel();
        totalLowPriorityCount = new javax.swing.JLabel();
        totalNormalPriorityCountPanel = new javax.swing.JPanel();
        totalNormalPriorityCountLabel = new javax.swing.JLabel();
        totalNormalPriorityCount = new javax.swing.JLabel();
        totalHighPriorityCountPanel = new javax.swing.JPanel();
        totalHighPriorityCountLabel = new javax.swing.JLabel();
        totalHighPriorityCount = new javax.swing.JLabel();
        userStatisticOverviewLabel = new javax.swing.JLabel();
        paymentStatisticOverviewLabel = new javax.swing.JLabel();
        labRequestStatisticOverviewLabel = new javax.swing.JLabel();

        greetingLabel.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        greetingLabel.setText("Welcome back,");

        userLabel.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        userLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userLabel.setText("User");
        userLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);

        javax.swing.GroupLayout greetingPanelLayout = new javax.swing.GroupLayout(greetingPanel);
        greetingPanel.setLayout(greetingPanelLayout);
        greetingPanelLayout.setHorizontalGroup(
            greetingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(greetingPanelLayout.createSequentialGroup()
                .addGroup(greetingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(greetingPanelLayout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(greetingLabel))
                    .addGroup(greetingPanelLayout.createSequentialGroup()
                        .addGap(169, 169, 169)
                        .addComponent(userLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        greetingPanelLayout.setVerticalGroup(
            greetingPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(greetingPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(greetingLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        userStatisticPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        userStatisticPanel.setPreferredSize(new java.awt.Dimension(0, 120));
        userStatisticPanel.setLayout(new java.awt.GridLayout(1, 5, 15, 0));

        totalUserCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalUserCountPanel.setLayout(new java.awt.BorderLayout());

        totalUserCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalUserCountLabel.setText("Total User");
        totalUserCountPanel.add(totalUserCountLabel, java.awt.BorderLayout.PAGE_START);

        totalUserCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalUserCount.setText("0");
        totalUserCountPanel.add(totalUserCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalUserCountPanel);

        totalAdminCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalAdminCountPanel.setLayout(new java.awt.BorderLayout());

        totalAdminCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalAdminCountLabel.setText("Admin");
        totalAdminCountPanel.add(totalAdminCountLabel, java.awt.BorderLayout.PAGE_START);

        totalAdminCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalAdminCount.setText("0");
        totalAdminCountPanel.add(totalAdminCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalAdminCountPanel);

        totalMedicalManagerCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalMedicalManagerCountPanel.setLayout(new java.awt.BorderLayout());

        totalMedicalManagerCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalMedicalManagerCountLabel.setText("Medical Manager");
        totalMedicalManagerCountPanel.add(totalMedicalManagerCountLabel, java.awt.BorderLayout.PAGE_START);

        totalMedicalManagerCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalMedicalManagerCount.setText("0");
        totalMedicalManagerCountPanel.add(totalMedicalManagerCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalMedicalManagerCountPanel);

        totalDoctorCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalDoctorCountPanel.setLayout(new java.awt.BorderLayout());

        totalDoctorCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalDoctorCountLabel.setText("Doctor");
        totalDoctorCountPanel.add(totalDoctorCountLabel, java.awt.BorderLayout.PAGE_START);

        totalDoctorCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalDoctorCount.setText("0");
        totalDoctorCountPanel.add(totalDoctorCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalDoctorCountPanel);

        totalPatientCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPatientCountPanel.setLayout(new java.awt.BorderLayout());

        totalPatientCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPatientCountLabel.setText("Patient");
        totalPatientCountPanel.add(totalPatientCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPatientCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPatientCount.setText("0");
        totalPatientCountPanel.add(totalPatientCount, java.awt.BorderLayout.CENTER);

        userStatisticPanel.add(totalPatientCountPanel);

        paymentStatisticPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        paymentStatisticPanel.setOpaque(false);
        paymentStatisticPanel.setPreferredSize(new java.awt.Dimension(0, 120));
        paymentStatisticPanel.setLayout(new java.awt.GridLayout(1, 5, 15, 0));

        totalPaymentCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPaymentCountPanel.setOpaque(false);
        totalPaymentCountPanel.setLayout(new java.awt.BorderLayout());

        totalPaymentCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentCountLabel.setText("Total Payment");
        totalPaymentCountPanel.add(totalPaymentCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPaymentCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentCount.setText("0");
        totalPaymentCountPanel.add(totalPaymentCount, java.awt.BorderLayout.CENTER);

        paymentStatisticPanel.add(totalPaymentCountPanel);

        totalPaymentPendingCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPaymentPendingCountPanel.setOpaque(false);
        totalPaymentPendingCountPanel.setLayout(new java.awt.BorderLayout());

        totalPaymentPendingCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPendingCountLabel.setText("Pending");
        totalPaymentPendingCountPanel.add(totalPaymentPendingCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPaymentPendingCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPendingCount.setText("0");
        totalPaymentPendingCountPanel.add(totalPaymentPendingCount, java.awt.BorderLayout.CENTER);

        paymentStatisticPanel.add(totalPaymentPendingCountPanel);

        totalPaymentPendingByInsuranceCountCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPaymentPendingByInsuranceCountCountPanel.setOpaque(false);
        totalPaymentPendingByInsuranceCountCountPanel.setLayout(new java.awt.BorderLayout());

        totalPaymentPendingByInsuranceCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPendingByInsuranceCountLabel.setText("Pending by Insurance");
        totalPaymentPendingByInsuranceCountCountPanel.add(totalPaymentPendingByInsuranceCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPaymentPendingByInsuranceCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPendingByInsuranceCount.setText("0");
        totalPaymentPendingByInsuranceCountCountPanel.add(totalPaymentPendingByInsuranceCount, java.awt.BorderLayout.CENTER);

        paymentStatisticPanel.add(totalPaymentPendingByInsuranceCountCountPanel);

        totalPaymentPaidCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPaymentPaidCountPanel.setOpaque(false);
        totalPaymentPaidCountPanel.setLayout(new java.awt.BorderLayout());

        totalPaymentPaidCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPaidCountLabel.setText("Paid");
        totalPaymentPaidCountPanel.add(totalPaymentPaidCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPaymentPaidCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPaidCount.setText("0");
        totalPaymentPaidCountPanel.add(totalPaymentPaidCount, java.awt.BorderLayout.CENTER);

        paymentStatisticPanel.add(totalPaymentPaidCountPanel);

        totalPaymentPaidByInsuranceCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalPaymentPaidByInsuranceCountPanel.setOpaque(false);
        totalPaymentPaidByInsuranceCountPanel.setLayout(new java.awt.BorderLayout());

        totalPaymentPaidByInsuranceCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPaidByInsuranceCountLabel.setText("Paid by Insurance");
        totalPaymentPaidByInsuranceCountPanel.add(totalPaymentPaidByInsuranceCountLabel, java.awt.BorderLayout.PAGE_START);

        totalPaymentPaidByInsuranceCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalPaymentPaidByInsuranceCount.setText("0");
        totalPaymentPaidByInsuranceCountPanel.add(totalPaymentPaidByInsuranceCount, java.awt.BorderLayout.CENTER);

        paymentStatisticPanel.add(totalPaymentPaidByInsuranceCountPanel);

        labRequestStatisticPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        labRequestStatisticPanel.setOpaque(false);
        labRequestStatisticPanel.setPreferredSize(new java.awt.Dimension(0, 120));
        labRequestStatisticPanel.setLayout(new java.awt.GridLayout(1, 5, 15, 0));

        totalLabRequestCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalLabRequestCountPanel.setOpaque(false);
        totalLabRequestCountPanel.setLayout(new java.awt.BorderLayout());

        totalLabRequestCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalLabRequestCountLabel.setText("Total Lab Request");
        totalLabRequestCountPanel.add(totalLabRequestCountLabel, java.awt.BorderLayout.PAGE_START);

        totalLabRequestCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalLabRequestCount.setText("0");
        totalLabRequestCountPanel.add(totalLabRequestCount, java.awt.BorderLayout.CENTER);

        labRequestStatisticPanel.add(totalLabRequestCountPanel);

        totalLowPriorityCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalLowPriorityCountPanel.setOpaque(false);
        totalLowPriorityCountPanel.setLayout(new java.awt.BorderLayout());

        totalLowPriorityCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalLowPriorityCountLabel.setText("Low");
        totalLowPriorityCountPanel.add(totalLowPriorityCountLabel, java.awt.BorderLayout.PAGE_START);

        totalLowPriorityCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalLowPriorityCount.setText("0");
        totalLowPriorityCountPanel.add(totalLowPriorityCount, java.awt.BorderLayout.CENTER);

        labRequestStatisticPanel.add(totalLowPriorityCountPanel);

        totalNormalPriorityCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalNormalPriorityCountPanel.setOpaque(false);
        totalNormalPriorityCountPanel.setLayout(new java.awt.BorderLayout());

        totalNormalPriorityCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalNormalPriorityCountLabel.setText("Normal");
        totalNormalPriorityCountPanel.add(totalNormalPriorityCountLabel, java.awt.BorderLayout.PAGE_START);

        totalNormalPriorityCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalNormalPriorityCount.setText("0");
        totalNormalPriorityCountPanel.add(totalNormalPriorityCount, java.awt.BorderLayout.CENTER);

        labRequestStatisticPanel.add(totalNormalPriorityCountPanel);

        totalHighPriorityCountPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 0, 0, 0));
        totalHighPriorityCountPanel.setOpaque(false);
        totalHighPriorityCountPanel.setLayout(new java.awt.BorderLayout());

        totalHighPriorityCountLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalHighPriorityCountLabel.setText("High");
        totalHighPriorityCountPanel.add(totalHighPriorityCountLabel, java.awt.BorderLayout.PAGE_START);

        totalHighPriorityCount.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalHighPriorityCount.setText("0");
        totalHighPriorityCountPanel.add(totalHighPriorityCount, java.awt.BorderLayout.CENTER);

        labRequestStatisticPanel.add(totalHighPriorityCountPanel);

        userStatisticOverviewLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        userStatisticOverviewLabel.setText("User Statistic Overview");

        paymentStatisticOverviewLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        paymentStatisticOverviewLabel.setText("Payment Statistic Overview");

        labRequestStatisticOverviewLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        labRequestStatisticOverviewLabel.setText("Pending Lab Request Statistic Overview");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(userStatisticOverviewLabel)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(userStatisticPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(paymentStatisticPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1004, Short.MAX_VALUE)
                            .addComponent(labRequestStatisticPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 1004, Short.MAX_VALUE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(greetingPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(30, 30, 30))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labRequestStatisticOverviewLabel)
                            .addComponent(paymentStatisticOverviewLabel))
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(greetingPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(userStatisticOverviewLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(paymentStatisticOverviewLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paymentStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25)
                .addComponent(labRequestStatisticOverviewLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labRequestStatisticPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(113, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel greetingLabel;
    private javax.swing.JPanel greetingPanel;
    private javax.swing.JLabel labRequestStatisticOverviewLabel;
    private javax.swing.JPanel labRequestStatisticPanel;
    private javax.swing.JLabel paymentStatisticOverviewLabel;
    private javax.swing.JPanel paymentStatisticPanel;
    private javax.swing.JLabel totalAdminCount;
    private javax.swing.JLabel totalAdminCountLabel;
    private javax.swing.JPanel totalAdminCountPanel;
    private javax.swing.JLabel totalDoctorCount;
    private javax.swing.JLabel totalDoctorCountLabel;
    private javax.swing.JPanel totalDoctorCountPanel;
    private javax.swing.JLabel totalHighPriorityCount;
    private javax.swing.JLabel totalHighPriorityCountLabel;
    private javax.swing.JPanel totalHighPriorityCountPanel;
    private javax.swing.JLabel totalLabRequestCount;
    private javax.swing.JLabel totalLabRequestCountLabel;
    private javax.swing.JPanel totalLabRequestCountPanel;
    private javax.swing.JLabel totalLowPriorityCount;
    private javax.swing.JLabel totalLowPriorityCountLabel;
    private javax.swing.JPanel totalLowPriorityCountPanel;
    private javax.swing.JLabel totalMedicalManagerCount;
    private javax.swing.JLabel totalMedicalManagerCountLabel;
    private javax.swing.JPanel totalMedicalManagerCountPanel;
    private javax.swing.JLabel totalNormalPriorityCount;
    private javax.swing.JLabel totalNormalPriorityCountLabel;
    private javax.swing.JPanel totalNormalPriorityCountPanel;
    private javax.swing.JLabel totalPatientCount;
    private javax.swing.JLabel totalPatientCountLabel;
    private javax.swing.JPanel totalPatientCountPanel;
    private javax.swing.JLabel totalPaymentCount;
    private javax.swing.JLabel totalPaymentCountLabel;
    private javax.swing.JPanel totalPaymentCountPanel;
    private javax.swing.JLabel totalPaymentPaidByInsuranceCount;
    private javax.swing.JLabel totalPaymentPaidByInsuranceCountLabel;
    private javax.swing.JPanel totalPaymentPaidByInsuranceCountPanel;
    private javax.swing.JLabel totalPaymentPaidCount;
    private javax.swing.JLabel totalPaymentPaidCountLabel;
    private javax.swing.JPanel totalPaymentPaidCountPanel;
    private javax.swing.JLabel totalPaymentPendingByInsuranceCount;
    private javax.swing.JPanel totalPaymentPendingByInsuranceCountCountPanel;
    private javax.swing.JLabel totalPaymentPendingByInsuranceCountLabel;
    private javax.swing.JLabel totalPaymentPendingCount;
    private javax.swing.JLabel totalPaymentPendingCountLabel;
    private javax.swing.JPanel totalPaymentPendingCountPanel;
    private javax.swing.JLabel totalUserCount;
    private javax.swing.JLabel totalUserCountLabel;
    private javax.swing.JPanel totalUserCountPanel;
    private javax.swing.JLabel userLabel;
    private javax.swing.JLabel userStatisticOverviewLabel;
    private javax.swing.JPanel userStatisticPanel;
    // End of variables declaration//GEN-END:variables
}
