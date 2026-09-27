/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.patient;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.*;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.renderer.category.LineAndShapeRenderer;
import org.jfree.data.category.DefaultCategoryDataset;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 *
 * @author ganho
 */
public class PatientHome extends javax.swing.JPanel implements ComponentConfiguration {
    private Patient patient;

    /**
     * Creates new form PatientHome
     */
    public PatientHome() {
        initComponents();
        loadDashBoard();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        lblWelcome.setFont(FontManager.getGoogleSansSemiBold().deriveFont(36f));
        lblWelcome.setForeground(ColorPalette.POWDER_SKY);

        jPanel5.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        jPanel6.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        pnlAppCard.setBackground(ColorPalette.COSMIC_NAVY);
        pnlPayCard.setBackground(ColorPalette.COSMIC_NAVY);
        pnlMetricsCard.setBackground(ColorPalette.COSMIC_NAVY);
        pnlMedicineCard.setBackground(ColorPalette.COSMIC_NAVY);

        lblAppDate.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblAppDate.setForeground(ColorPalette.POWDER_SKY);
        lblAppDoctor.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblAppDoctor.setForeground(ColorPalette.POWDER_SKY);
        lblAppStatus.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblAppStatus.setForeground(ColorPalette.POWDER_SKY);

        lblPayAmount.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblPayAmount.setForeground(ColorPalette.POWDER_SKY);
        lblPayStatus.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblPayStatus.setForeground(ColorPalette.POWDER_SKY);

        lblMedName.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblMedName.setForeground(ColorPalette.POWDER_SKY);
        lblMedDosage.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblMedDosage.setForeground(ColorPalette.POWDER_SKY);
        lblMedDoctor.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblMedDoctor.setForeground(ColorPalette.POWDER_SKY);
        
        
        pnlAppCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        pnlPayCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        pnlMedicineCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        pnlMetricsCard.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        btnQuickPay.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        btnQuickPay.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnQuickPay.setForeground(ColorPalette.POWDER_SKY);
    }

    public void loadDashBoard(){
        
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if (currentUser ==null)return;
        
        this.patient = AppContext.getContext().getPatientPersistenceHandler().getPatientByUserId(currentUser.getUserId());
        if(patient == null)return;
        
        lblWelcome.setText("Welcome to APCare " + currentUser.getFullName() + " !");
        
        
        
        loadAppCard();
        loadPaymentCard();
        loadMedicenRecord();
        loadHealthMetrics();
    }
    
    private void loadAppCard(){      
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if(currentUser == null)return;
        
        List<Appointment> appointment = AppContext.getContext()
                .getAppointmentPersistenceHandler()
                .getAppointmentsByPatientId(currentUser.getUserId());
        
        Appointment nextAppointment = appointment.stream()
                .filter(a -> !a.isDeleted() && a.getDate().isAfter(LocalDateTime.now()))
                .min(Comparator.comparing(Appointment::getDate))
                .orElse(null);
        
        if (nextAppointment!= null){
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            lblAppDate.setText("Date: " + nextAppointment.getDate().format(formatter));
            lblAppStatus.setText("Status: "+ nextAppointment.getStatus().name());
            
            Doctor doctor = AppContext.getContext()
                    .getDoctorPersistenceHandler()
                    .getById(nextAppointment.getDoctorId());
            if (doctor != null){
                User doctorUser = AppContext.getContext()
                        .getUserPersistenceHandler()
                        .getById(doctor.getUserId());
                String doctorName = doctorUser.getFullName();
                lblAppDoctor.setText("Doctor: Dr. "+ doctorName);
            }
        }
    }
    
    private void loadPaymentCard(){
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if(currentUser == null)return;
        
        List <Appointment> appointment = AppContext.getContext()
                .getAppointmentPersistenceHandler()
                .getAppointmentsByPatientId(currentUser.getUserId());
        
        Payment payment = AppContext.getContext()
                .getPaymentPersistenceHandler().getAll().stream()
                .filter(p ->!p.isDeleted() && p.getPaymentStatus() == PaymentStatus.PENDING)
                .filter(p -> appointment.stream().anyMatch(a -> a.getAppointmentId().equals(p.getAppointmentId())))
                .findFirst()
                .orElse(null);
        
        if (payment != null){
            lblPayAmount.setText(String.format("Amount Due: RM%.2f", payment.getFinalAmount()));
            lblPayStatus.setText("Status: PENDING");
            btnQuickPay.setEnabled(true);
        }
    }
    
    private void loadMedicenRecord(){
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if (currentUser == null) return;
        
        String patientId = this.patient.getPatientId();
        String userId = currentUser.getUserId();
        
        Prescription prescription = AppContext.getContext()
                    .getPrescriptionPersistenceHandler()
                    .getAll().stream()
                    .filter(p -> p != null && !p.isDeleted()) 
                    .filter(p -> p.getPatientId() != null && 
                            (p.getPatientId().equalsIgnoreCase(patientId) || p.getPatientId().equalsIgnoreCase(userId))) 
                    .filter(p -> p.getIssueDate() != null) 
                    .max(Comparator.comparing(Prescription::getIssueDate))
                    .orElse(null);
        
        if (prescription != null){
            List<PrescriptionDetail> details = AppContext.getContext()
                    .getPrescriptionDetailPersistenceHandler()
                    .getAll().stream()
                    .filter(pd -> !pd.isDeleted() && pd.getPrescriptionId().equals(prescription.getPrescriptionId()))
                    .collect(Collectors.toList());
            
            String doctorName = "Unknown";
            Doctor doctor = AppContext.getContext()
                    .getDoctorPersistenceHandler().getById(prescription.getDoctorId());
            
            if(doctor != null) {
                User doctorUser = AppContext.getContext().getUserPersistenceHandler().getById(doctor.getUserId());
                if (doctorUser != null){
                    doctorName = doctorUser.getFullName();
                }
            }
            
            if (!details.isEmpty()){
                PrescriptionDetail firstMed = details.get(0);
                
                String medTitle = (details.size()>1)
                        ? firstMed.getName() + " (+" + (details.size() - 1) + " more)" 
                        : firstMed.getName();
                lblMedDoctor.setText("Prescribed by: Dr. " + doctorName);
                lblMedName.setText("Medication: " + medTitle);
                lblMedDosage.setText(String.format("Dosage: %s | %s (%s)", 
                        firstMed.getDosage(), firstMed.getFrequency(), firstMed.getDuration()));
            }
        }
    }
    
    private double parseVitalValue(String vitalSign, String key, double defaultValue){
        if (vitalSign == null || vitalSign.isEmpty()){
            return defaultValue;
        }
        try{
            if(vitalSign.contains("BP:") || vitalSign.contains("BP=")){
                Pattern bpPattern = Pattern.compile("BP[:=]?(\\d+)/(\\d+)");
                Matcher matcher = bpPattern.matcher(vitalSign);
                if(matcher.find()){
                    if ("SYS".equalsIgnoreCase(key)) return Double.parseDouble(matcher.group(1));
                    if ("DIA".equalsIgnoreCase(key)) return Double.parseDouble(matcher.group(2));
                }
            }
            
            Pattern keyPattern = Pattern.compile(key+"[:=]?(\\d+)");
            Matcher keyMatcher = keyPattern.matcher(vitalSign);
            if(keyMatcher.find()){
                return Double.parseDouble(keyMatcher.group(1));
            }
        }catch(Exception e){
            
        }
        return defaultValue;
        
    }
    
    private void loadHealthMetrics(){     
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if (currentUser == null) return;
        
        String patientId = this.patient.getPatientId();
        String userId = currentUser.getUserId();
        
        List<MedicalRecord> medicalRecords = AppContext.getContext()
                    .getMedicalRecordPersistenceHandler()
                    .getAll().stream()
                    .filter(r -> r != null && !r.isDeleted()) 
                    .filter(r -> r.getPatientId() != null && 
                            (r.getPatientId().equalsIgnoreCase(patientId) || r.getPatientId().equalsIgnoreCase(userId)))
                    .filter(r -> r.getRecordDate() != null) 
                    .sorted(Comparator.comparing(MedicalRecord::getRecordDate)) 
                    .collect(Collectors.toList());
        
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        if (!medicalRecords.isEmpty()){
            for (MedicalRecord record : medicalRecords){
                String date = record.getRecordDate().toString();
                String vitalSign = record.getVitalSigns();
                
                double systolic = parseVitalValue(vitalSign,"SYS",00);
                double diastolic = parseVitalValue(vitalSign,"DIA",00);
                double heartRate = parseVitalValue(vitalSign,"HR",00);
                
                dataset.addValue(systolic, "Systolic BP", date);
                dataset.addValue(diastolic, "Diastolic BP", date);
                dataset.addValue(heartRate, "Heart Rate", date);
            }
        }
        
        JFreeChart lineChart = ChartFactory.createLineChart(
            null,       
            "Date",         //x
            "Value",        //y
            dataset,        //ddataset
            PlotOrientation.VERTICAL,
            true,           //show Legend
            true,           //Tooltips
            false           //not generate URL
        );
        
        CategoryPlot plot = lineChart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(245, 247, 250)); //background color
        plot.setRangeGridlinePaint(Color.DARK_GRAY);
        
        LineAndShapeRenderer renderer = (LineAndShapeRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(220, 53, 69));   //Systolic (red)
        renderer.setSeriesPaint(1, new Color(255, 193, 7));   //Diastolic (yellow)
        renderer.setSeriesPaint(2, new Color(40, 167, 69));   //Heart Rate (green)
        
        ChartPanel chartPanel = new ChartPanel(lineChart);
        chartPanel.setMouseWheelEnabled(true);
        
        pnlMetricsCard.removeAll();
        pnlMetricsCard.setLayout(new BorderLayout());
        pnlMetricsCard.add(chartPanel, BorderLayout.CENTER);
        pnlMetricsCard.revalidate();
        pnlMetricsCard.repaint();
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        pnlAppCard = new javax.swing.JPanel();
        lblAppDate = new javax.swing.JLabel();
        lblAppDoctor = new javax.swing.JLabel();
        lblAppStatus = new javax.swing.JLabel();
        pnlPayCard = new javax.swing.JPanel();
        lblPayAmount = new javax.swing.JLabel();
        lblPayStatus = new javax.swing.JLabel();
        btnQuickPay = new javax.swing.JButton();
        pnlMetricsCard = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        pnlMedicineCard = new javax.swing.JPanel();
        lblMedName = new javax.swing.JLabel();
        lblMedDosage = new javax.swing.JLabel();
        lblMedDoctor = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblWelcome = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new java.awt.BorderLayout());

        jPanel6.setLayout(new java.awt.GridLayout(2, 2, 15, 15));

        pnlAppCard.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Upcoming Appointment", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 16))); // NOI18N
        pnlAppCard.setLayout(new java.awt.GridLayout(3, 1));

        lblAppDate.setText("Date : --");
        pnlAppCard.add(lblAppDate);

        lblAppDoctor.setText("Doctor: --");
        pnlAppCard.add(lblAppDoctor);

        lblAppStatus.setText("Status: --");
        pnlAppCard.add(lblAppStatus);

        jPanel6.add(pnlAppCard);

        pnlPayCard.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Pending Payment", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 16))); // NOI18N
        pnlPayCard.setLayout(new java.awt.GridLayout(3, 1));

        lblPayAmount.setText("Amount Due: RM0.00");
        pnlPayCard.add(lblPayAmount);

        lblPayStatus.setText("Status: No Pending Payment");
        pnlPayCard.add(lblPayStatus);

        btnQuickPay.setBackground(new java.awt.Color(0, 85, 165));
        btnQuickPay.setFont(new java.awt.Font("Microsoft YaHei", 1, 12)); // NOI18N
        btnQuickPay.setForeground(new java.awt.Color(176, 224, 230));
        btnQuickPay.setText("Pay Now");
        btnQuickPay.setEnabled(false);
        btnQuickPay.setMaximumSize(new java.awt.Dimension(104, 50));
        btnQuickPay.setMinimumSize(new java.awt.Dimension(104, 15));
        btnQuickPay.setPreferredSize(new java.awt.Dimension(140, 50));
        btnQuickPay.addActionListener(this::btnQuickPayActionPerformed);
        pnlPayCard.add(btnQuickPay);

        jPanel6.add(pnlPayCard);

        pnlMetricsCard.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Health Metrics", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 16))); // NOI18N
        pnlMetricsCard.setLayout(new java.awt.BorderLayout());

        jLabel1.setText("Chart Loading...");
        pnlMetricsCard.add(jLabel1, java.awt.BorderLayout.CENTER);

        jPanel6.add(pnlMetricsCard);

        pnlMedicineCard.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Recent Medicine Record", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 16))); // NOI18N
        pnlMedicineCard.setLayout(new java.awt.GridLayout(3, 1));

        lblMedName.setText("Medication: --");
        pnlMedicineCard.add(lblMedName);

        lblMedDosage.setText("Dosage: --");
        pnlMedicineCard.add(lblMedDosage);

        lblMedDoctor.setText("Prescribed by: --");
        pnlMedicineCard.add(lblMedDoctor);

        jPanel6.add(pnlMedicineCard);

        add(jPanel6, java.awt.BorderLayout.CENTER);

        jPanel5.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        lblWelcome.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 24)); // NOI18N
        lblWelcome.setText("Welcome to APCare");
        jPanel5.add(lblWelcome);

        add(jPanel5, java.awt.BorderLayout.PAGE_START);
    }// </editor-fold>//GEN-END:initComponents

    private void btnQuickPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQuickPayActionPerformed
        User currentUser= UserContext.getInstance().getCurrentActiveUser();
        String patientId = (this.patient != null) ? this.patient.getPatientId() : "";
        String userId = currentUser.getUserId();
        
        Set<String> patientAppIds = AppContext.getContext()
            .getAppointmentPersistenceHandler()
            .getAll().stream()
            .filter(a -> a != null && !a.isDeleted())
            .filter(a -> a.getPatientId() != null && 
                    (a.getPatientId().equalsIgnoreCase(patientId) || a.getPatientId().equalsIgnoreCase(userId)))
            .map(Appointment::getAppointmentId)
            .collect(Collectors.toSet());
        
        Payment payment = AppContext.getContext()
            .getPaymentPersistenceHandler()
            .getAll().stream()
            .filter(p -> p != null && !p.isDeleted())
            .filter(p -> p.getPaymentStatus() == PaymentStatus.PENDING)
            .filter(p -> patientAppIds.contains(p.getAppointmentId()))
            .findFirst()
            .orElse(null);
        
        if (payment != null) {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Confirm payment of RM" + payment.getFinalAmount() + "?",
                "Payment Confirmation",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            payment.setPaymentStatus(PaymentStatus.PAID);
            AppContext.getContext().getPaymentPersistenceHandler().save(payment, true);
            JOptionPane.showMessageDialog(this, "Payment complete!");
            loadPaymentCard();
        }
    } else {
        JOptionPane.showMessageDialog(this, "No pending payment found.");
    }
    }//GEN-LAST:event_btnQuickPayActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnQuickPay;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JLabel lblAppDate;
    private javax.swing.JLabel lblAppDoctor;
    private javax.swing.JLabel lblAppStatus;
    private javax.swing.JLabel lblMedDoctor;
    private javax.swing.JLabel lblMedDosage;
    private javax.swing.JLabel lblMedName;
    private javax.swing.JLabel lblPayAmount;
    private javax.swing.JLabel lblPayStatus;
    private javax.swing.JLabel lblWelcome;
    private javax.swing.JPanel pnlAppCard;
    private javax.swing.JPanel pnlMedicineCard;
    private javax.swing.JPanel pnlMetricsCard;
    private javax.swing.JPanel pnlPayCard;
    // End of variables declaration//GEN-END:variables
}
