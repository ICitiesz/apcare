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
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 *
 * @author ganho
 */
public class PatientFeedback extends javax.swing.JPanel implements ComponentConfiguration {
    private String columnName[] = {"Payment ID", "Appointment ID", "Date", "Amount (RM)", "Status"};
    private DefaultTableModel model = new DefaultTableModel(columnName,0){
        @Override
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };
    
    
    /**
     * Creates new form PatientFeedback
     */
    public PatientFeedback() {
        initComponents();
        
        jTable1.setModel(model);
        jTable1.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        btnSubmit.setEnabled(false);
        ((JSpinner.DefaultEditor) spnRate.getEditor()).getTextField().setEditable(false);
        
                txtComment.addKeyListener(new KeyAdapter(){
            @Override
            public void keyTyped(KeyEvent e){
                if(e.getKeyChar()==','){
                    e.consume();
                }
            }
        });
        initEvents();        
        configureCustomComponent(); 
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        btnClear.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnClear.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        btnClear.setForeground(ColorPalette.POWDER_SKY);
        btnSubmit.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnSubmit.setForeground(ColorPalette.POWDER_SKY);

        jLabel1.setFont(FontManager.getGoogleSansSemiBold().deriveFont(18f));
        jLabel1.setForeground(ColorPalette.POWDER_SKY);
        jLabel2.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel2.setForeground(ColorPalette.POWDER_SKY);
        jLabel3.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel3.setForeground(ColorPalette.POWDER_SKY);
        jLabel4.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel4.setForeground(ColorPalette.POWDER_SKY);
        jLabel5.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel5.setForeground(ColorPalette.POWDER_SKY);

        lblSelectedPaymentId.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblSelectedPaymentId.setForeground(ColorPalette.POWDER_SKY);
        
        jScrollPane1.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");

        addComponentListener(new ComponentAdapter () {
            @Override
            public void componentShown(ComponentEvent e) {
                loadPaidPayments();
            }
            
        
        });
    }
    
    
    public void loadPaidPayments(){
        model.setRowCount(0);
        
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if (currentUser == null) return;
        
        List<Payment> allPayments = AppContext.getContext().getPaymentPersistenceHandler().getAll();
        
        for (Payment p : allPayments){
            if(!p.isDeleted() && p.getPaymentStatus() == PaymentStatus.PAID){
                
                Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler().getById(p.getAppointmentId());
                boolean ownPayment = appointment != null && currentUser.getUserId().equals(appointment.getPatientId());
                
                if (ownPayment){
                    boolean hasFeedback = AppContext.getContext().
                        getFeedbackPersistenceHandler().
                        getFeedbackByPaymentId(p.getPaymentId()) != null;
                
                if(!hasFeedback){
                    model.addRow(new Object[]{
                    p.getPaymentId(),
                    p.getAppointmentId(),
                    p.getDate() !=null ? p.getDate().toLocalDate().toString() : "",
                        "$" + p.getFinalAmount(),
                        p.getPaymentStatus().name()
                        });
                    }
                }
                
            }
        }
    }
    
    private void initEvents() {
        jTable1.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int selectedRow = jTable1.getSelectedRow();
                if (selectedRow != -1) {
                    String selectedPaymentId = jTable1.getValueAt(selectedRow, 0).toString();
                    lblSelectedPaymentId.setText(selectedPaymentId);
                    btnSubmit.setEnabled(true);
                } else {
                    lblSelectedPaymentId.setText("None selected");
                    btnSubmit.setEnabled(false);
                }
            }
        });
    }
    
    private void clear(){
        jTable1.clearSelection();
        lblSelectedPaymentId.setText("None selected");
        spnRate.setValue(1);
        txtComment.setText("");
        btnSubmit.setEnabled(false);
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

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblSelectedPaymentId = new javax.swing.JLabel();
        spnRate = new javax.swing.JSpinner();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtComment = new javax.swing.JTextArea();
        btnSubmit = new javax.swing.JButton();
        btnClear = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setLayout(new java.awt.BorderLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Patient Feedback & Rating Service");
        add(jLabel1, java.awt.BorderLayout.PAGE_START);

        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(828, 200));
        java.awt.GridBagLayout jPanel1Layout = new java.awt.GridBagLayout();
        jPanel1Layout.columnWidths = new int[] {0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0, 5, 0};
        jPanel1Layout.rowHeights = new int[] {0, 5, 0, 5, 0, 5, 0};
        jPanel1.setLayout(jPanel1Layout);

        jLabel2.setText("Selected Payment ID:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 11;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel1.add(jLabel2, gridBagConstraints);

        lblSelectedPaymentId.setText("None selected");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 14;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel1.add(lblSelectedPaymentId, gridBagConstraints);

        spnRate.setModel(new javax.swing.SpinnerNumberModel(1, 1, 5, 1));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 14;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel1.add(spnRate, gridBagConstraints);

        jLabel3.setText("Rating (1 - 5):");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.gridwidth = 11;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel1.add(jLabel3, gridBagConstraints);

        jLabel4.setText("Comment:");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 11;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weighty = 0.3;
        gridBagConstraints.insets = new java.awt.Insets(5, 5, 5, 5);
        jPanel1.add(jLabel4, gridBagConstraints);

        txtComment.setBackground(new java.awt.Color(204, 204, 204));
        txtComment.setColumns(20);
        txtComment.setForeground(new java.awt.Color(0, 0, 0));
        txtComment.setRows(5);
        jScrollPane2.setViewportView(txtComment);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 14;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.gridwidth = 3;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipady = 1;
        gridBagConstraints.insets = new java.awt.Insets(2, 4, 2, 4);
        jPanel1.add(jScrollPane2, gridBagConstraints);

        btnSubmit.setBackground(new java.awt.Color(0, 85, 165));
        btnSubmit.setForeground(new java.awt.Color(176, 224, 230));
        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(this::btnSubmitActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 32;
        gridBagConstraints.gridy = 4;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(5, 200, 5, 5);
        jPanel1.add(btnSubmit, gridBagConstraints);

        btnClear.setBackground(new java.awt.Color(0, 85, 165));
        btnClear.setForeground(new java.awt.Color(176, 224, 230));
        btnClear.setText("Clear");
        btnClear.addActionListener(this::btnClearActionPerformed);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 32;
        gridBagConstraints.gridy = 2;
        gridBagConstraints.insets = new java.awt.Insets(5, 200, 5, 5);
        jPanel1.add(btnClear, gridBagConstraints);

        jLabel5.setText("Do not insert  ' , ' in the comment");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 14;
        gridBagConstraints.gridy = 6;
        jPanel1.add(jLabel5, gridBagConstraints);

        add(jPanel1, java.awt.BorderLayout.PAGE_END);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(jTable1);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnClearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClearActionPerformed
        clear();
    }//GEN-LAST:event_btnClearActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
        String paymentId = lblSelectedPaymentId.getText();
        if("None selected".equals(paymentId) || paymentId.trim().isEmpty()){
            JOptionPane.showMessageDialog(this, "Please select a payment from the table!");
            return;
        }
        
        int rate =(int) spnRate.getValue();
        String comment = txtComment.getText().trim();
        if (comment.isEmpty()){
            comment = "No comment";
        }
        
        try{
            AppContext.getContext().getFeedbackPersistenceHandler().createFeedback(comment, rate, paymentId);
            
            JOptionPane.showMessageDialog(this, "Feedback submitted successfull!");
            
            clear();
            loadPaidPayments();
        }catch (HeadlessException e){
            JOptionPane.showMessageDialog(this, "Submitted fail: " + e.getMessage());
        }
    }//GEN-LAST:event_btnSubmitActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClear;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel lblSelectedPaymentId;
    private javax.swing.JSpinner spnRate;
    private javax.swing.JTextArea txtComment;
    // End of variables declaration//GEN-END:variables
}
