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
import com.islandstudio.apcare.entity.domain.Appointment;
import com.islandstudio.apcare.entity.domain.Payment;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author ganho
 */
public class PatientPayment extends javax.swing.JPanel implements ComponentConfiguration {
    private String columnName[] = {"Payment ID", "Date", "Fee (Consult/Lab/Med)", "Insured", "Total Amount", "Status"};
    private DefaultTableModel model = new DefaultTableModel(columnName,0){
        @Override
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };

    /**
     * Creates new form PatientPayment
     */
    public PatientPayment() {
        initComponents();
        model.setColumnIdentifiers(columnName);
        jTable1.setModel(model);
        
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        initEvents();
        configureCustomComponent();
    }
    
    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        btnFilter.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        btnFilter.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnFilter.setForeground(ColorPalette.POWDER_SKY);

        btnPay.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        btnPay.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnPay.setForeground(ColorPalette.POWDER_SKY);

        jButton2.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jButton2.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        jButton2.setForeground(ColorPalette.POWDER_SKY);

        jLabel1.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel1.setForeground(ColorPalette.POWDER_SKY);
        jLabel2.setFont(FontManager.getGoogleSansSemiBold().deriveFont(18f));
        jLabel2.setForeground(ColorPalette.POWDER_SKY);
        jLabel3.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel3.setForeground(ColorPalette.POWDER_SKY);
        jLabel4.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel4.setForeground(ColorPalette.POWDER_SKY);
        jLabel5.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel5.setForeground(ColorPalette.POWDER_SKY);
        jLabel6.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel6.setForeground(ColorPalette.POWDER_SKY);
        jLabel7.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel7.setForeground(ColorPalette.POWDER_SKY);
        jLabel8.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel8.setForeground(ColorPalette.POWDER_SKY);
        jLabel9.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel9.setForeground(ColorPalette.POWDER_SKY);
        jLabel10.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel10.setForeground(ColorPalette.POWDER_SKY);
        jLabel11.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel11.setForeground(ColorPalette.POWDER_SKY);

        jcInsurance.setFont(FontManager.getGoogleSansMedium().deriveFont(13f));
        jcInsurance.setForeground(ColorPalette.POWDER_SKY);

        txtPaymentId.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtPaymentId.setForeground(ColorPalette.POWDER_SKY);
        txtAppointmentId.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtAppointmentId.setForeground(ColorPalette.POWDER_SKY);
        txtDoctorId.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtDoctorId.setForeground(ColorPalette.POWDER_SKY);
        txtConsultantFee.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtConsultantFee.setForeground(ColorPalette.POWDER_SKY);
        txtLabFee.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtLabFee.setForeground(ColorPalette.POWDER_SKY);
        txtMedicalFee.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtMedicalFee.setForeground(ColorPalette.POWDER_SKY);
        txtAmount.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtAmount.setForeground(ColorPalette.POWDER_SKY);
        txtDiscountAmount.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtDiscountAmount.setForeground(ColorPalette.POWDER_SKY);
        txtFinalAmount.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        txtFinalAmount.setForeground(ColorPalette.POWDER_SKY);
        
        jScrollPane1.putClientProperty(FlatClientProperties.STYLE, "arc: 5;");

        addComponentListener(new ComponentAdapter () {
            @Override
            public void componentShown(ComponentEvent e) {
                loadPayments();
            }
            
        
        });

        DefaultComboBoxModel<String> cbsStatusModel = new DefaultComboBoxModel<>();

        cbsStatusModel.addElement("All");
        cbsStatusModel.addAll(Arrays.stream(PaymentStatus.values()).map(PaymentStatus::toString).toList());

        cbStatus.setModel(cbsStatusModel);
    }
    
    
    
    private void loadPayments(){
        filter();
    }
    
    private void initEvents(){
        jTable1.getSelectionModel().addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {
            int selectedRow = jTable1.getSelectedRow();
            if (selectedRow != -1) {
                String paymentId = (String) model.getValueAt(selectedRow, 0);
                Payment payment = AppContext.getContext().getPaymentPersistenceHandler().getById(paymentId);
                
                
                if (payment != null) {
                    displayPaymentDetails(payment);
                    btnPay.setEnabled("PENDING".equalsIgnoreCase(payment.getPaymentStatus().name()));
                    jButton2.setEnabled(payment.getIsInsured());
                }
               
            }else{
                btnPay.setEnabled(false);
                jButton2.setEnabled(false);
            }
        }
    });

    }
    
    private void displayPaymentDetails(Payment p){
        txtPaymentId.setText(p.getPaymentId());
        txtAppointmentId.setText(p.getAppointmentId());
        txtDoctorId.setText(p.getDoctorId());
        txtConsultantFee.setText(String.valueOf(p.getConsultantFee()));
        txtLabFee.setText(String.valueOf(p.getLabFee()));
        txtMedicalFee.setText(String.valueOf(p.getMedicalFee()));
        txtAmount.setText(String.valueOf(p.getTotalAmount()));
        txtDiscountAmount.setText(String.valueOf(p.getDiscountAmount()));
        txtFinalAmount.setText(String.valueOf(p.getFinalAmount()));
        jcInsurance.setSelected(p.getIsInsured());
    }
    
    private void handlePayment(){
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1) return;
        
        String paymentId = (String) model.getValueAt(selectedRow, 0);
        Payment payment = AppContext.getContext().getPaymentPersistenceHandler().getById(paymentId);
        
        if (payment != null) {
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Confirm payment of RM" + payment.getFinalAmount() + "?",
                    "Payment Confirmation",
                    JOptionPane.YES_NO_OPTION);
            
            if(confirm == JOptionPane.YES_OPTION){
                payment.setPaymentStatus(PaymentStatus.PAID);
                AppContext.getContext().getPaymentPersistenceHandler().save(payment, true);
                JOptionPane.showMessageDialog(this, "Payment complete!");
                loadPayments();
            }
        }
    }
    
    private void filter(){
        String status = (String) cbStatus.getSelectedItem();
        if (status ==null) status = "All";
        
        model.setRowCount(0);
        
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if(currentUser == null) return;
        
        List<Payment> paymentList = AppContext.getContext().getPaymentPersistenceHandler().getAll();
        
        PaymentStatus selectedStatus = PaymentStatus.fromString(status);
        
        for (Payment p : paymentList){
            if(!p.isDeleted()){
                
                Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler().getById(p.getAppointmentId());
                
                boolean ownPayment = appointment != null && currentUser.getUserId().equals(appointment.getPatientId());
                
                if(ownPayment){
                    boolean matchFilter = "All".equalsIgnoreCase(status) || p.getPaymentStatus() == selectedStatus;
                    
                    if (matchFilter){
                    String feeSummary = String.format("C:RM%.2f | L:RM%.2f | M:RM%.2f",
                        p.getConsultantFee(), p.getLabFee(), p.getMedicalFee());
                    
                    model.addRow(new Object[]{
                    p.getPaymentId(),
                    p.getDate() != null ? p.getDate().toLocalDate().toString() : "",
                    feeSummary,
                    p.getIsInsured(),
                    "RM" + p.getFinalAmount(),
                    p.getPaymentStatus()
                    });
                }
                }
   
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
        java.awt.GridBagConstraints gridBagConstraints;

        jSplitPane2 = new javax.swing.JSplitPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbStatus = new javax.swing.JComboBox<>();
        btnFilter = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtPaymentId = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtAppointmentId = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtDoctorId = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtConsultantFee = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtLabFee = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtMedicalFee = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtAmount = new javax.swing.JTextField();
        jcInsurance = new javax.swing.JCheckBox();
        jLabel10 = new javax.swing.JLabel();
        txtDiscountAmount = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtFinalAmount = new javax.swing.JTextField();
        btnPay = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jSplitPane2.setResizeWeight(0.5);
        jSplitPane2.setOpaque(false);

        jPanel1.setOpaque(false);
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setOpaque(false);
        jPanel2.setPreferredSize(new java.awt.Dimension(443, 45));

        jLabel1.setText("Status: ");

        cbStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "PENDING", "PAID", "PENDING_BY_INSURANCE", "ALL", " " }));

        btnFilter.setBackground(new java.awt.Color(0, 85, 165));
        btnFilter.setForeground(new java.awt.Color(176, 224, 230));
        btnFilter.setText("Filter");
        btnFilter.addActionListener(this::btnFilterActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnFilter)
                .addGap(33, 33, 33))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFilter))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        jPanel1.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jSplitPane2.setLeftComponent(jPanel1);

        jPanel4.setOpaque(false);
        jPanel4.setLayout(new java.awt.GridBagLayout());

        jLabel2.setFont(new java.awt.Font("Microsoft YaHei UI", 1, 14)); // NOI18N
        jLabel2.setText("Payment Details & Settlement");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel2, gridBagConstraints);

        jLabel3.setText("Payment ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel3, gridBagConstraints);

        txtPaymentId.setEditable(false);
        txtPaymentId.setText("Payment ID");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtPaymentId, gridBagConstraints);

        jLabel4.setText("Appointment ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel4, gridBagConstraints);

        txtAppointmentId.setEditable(false);
        txtAppointmentId.setText("AppointmentID");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtAppointmentId, gridBagConstraints);

        jLabel5.setText("Doctor ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel5, gridBagConstraints);

        txtDoctorId.setEditable(false);
        txtDoctorId.setText("DoctorID");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtDoctorId, gridBagConstraints);

        jLabel6.setText("Consultant Fee:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel6, gridBagConstraints);

        txtConsultantFee.setEditable(false);
        txtConsultantFee.setText("Consultant Fee");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtConsultantFee, gridBagConstraints);

        jLabel7.setText("Lab Fee:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel7, gridBagConstraints);

        txtLabFee.setEditable(false);
        txtLabFee.setText("Lab Fee");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 5;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtLabFee, gridBagConstraints);

        jLabel8.setText("Medical Fee:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel8, gridBagConstraints);

        txtMedicalFee.setEditable(false);
        txtMedicalFee.setText("Medical Fee");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 6;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtMedicalFee, gridBagConstraints);

        jLabel9.setText("Total Amount:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel9, gridBagConstraints);

        txtAmount.setEditable(false);
        txtAmount.setText("Total Amount");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 7;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtAmount, gridBagConstraints);

        jcInsurance.setText("Insurance");
        jcInsurance.setEnabled(false);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 8;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jcInsurance, gridBagConstraints);

        jLabel10.setText("Discount Amount:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel10, gridBagConstraints);

        txtDiscountAmount.setEditable(false);
        txtDiscountAmount.setText("Discount Amount");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 9;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtDiscountAmount, gridBagConstraints);

        jLabel11.setText("Final Amount");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jLabel11, gridBagConstraints);

        txtFinalAmount.setEditable(false);
        txtFinalAmount.setText("Final Amount");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 10;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(txtFinalAmount, gridBagConstraints);

        btnPay.setBackground(new java.awt.Color(0, 85, 165));
        btnPay.setForeground(new java.awt.Color(176, 224, 230));
        btnPay.setText("Pay");
        btnPay.addActionListener(this::btnPayActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 11;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(btnPay, gridBagConstraints);

        jButton2.setBackground(new java.awt.Color(0, 85, 165));
        jButton2.setForeground(new java.awt.Color(176, 224, 230));
        jButton2.setText("Apply Insurance");
        jButton2.addActionListener(this::jButton2ActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 11;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel4.add(jButton2, gridBagConstraints);

        jSplitPane2.setRightComponent(jPanel4);

        add(jSplitPane2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnPayActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPayActionPerformed
        handlePayment();
    }//GEN-LAST:event_btnPayActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
     
        int selectedRow = jTable1.getSelectedRow();
        if (selectedRow == -1)return;
            JOptionPane.showMessageDialog(this, "We will contact with your insurance company, please wait 3-4 working days...");  
            
            String paymentId = (String) model.getValueAt(selectedRow, 0);
            Payment payment = AppContext.getContext().getPaymentPersistenceHandler().getById(paymentId);
            payment.setPaymentStatus(PaymentStatus.PENDING_BY_INSURANCE);
            AppContext.getContext().getPaymentPersistenceHandler().save(payment, true);
            
            
            loadPayments();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btnFilterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFilterActionPerformed
        filter();
    }//GEN-LAST:event_btnFilterActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFilter;
    private javax.swing.JButton btnPay;
    private javax.swing.JComboBox<String> cbStatus;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSplitPane jSplitPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JCheckBox jcInsurance;
    private javax.swing.JTextField txtAmount;
    private javax.swing.JTextField txtAppointmentId;
    private javax.swing.JTextField txtConsultantFee;
    private javax.swing.JTextField txtDiscountAmount;
    private javax.swing.JTextField txtDoctorId;
    private javax.swing.JTextField txtFinalAmount;
    private javax.swing.JTextField txtLabFee;
    private javax.swing.JTextField txtMedicalFee;
    private javax.swing.JTextField txtPaymentId;
    // End of variables declaration//GEN-END:variables
}
