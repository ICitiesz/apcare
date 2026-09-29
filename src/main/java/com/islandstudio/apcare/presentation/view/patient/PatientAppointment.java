/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.patient;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.Appointment;
import com.islandstudio.apcare.entity.Doctor;
import com.islandstudio.apcare.entity.Patient;
import com.islandstudio.apcare.entity.User;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author ganho
 */
public class PatientAppointment extends javax.swing.JPanel implements ComponentConfiguration {
    private DefaultTableModel modelAvailable;
    private DefaultTableModel modelMyAppointment;
    private static final int MAX_DAILY_APPOINTMENTS = 5;

    /**
     * Creates new form PatientAppointment
     */
    public PatientAppointment() {
        initComponents();
        
        initTable();
        initEvent();

        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        btnSearch.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnSearch.setForeground(ColorPalette.POWDER_SKY);
        btnSearch.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));

        btnReset.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnReset.setForeground(ColorPalette.POWDER_SKY);
        btnReset.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));

        btnBook.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        btnBook.setForeground(ColorPalette.POWDER_SKY);
        btnBook.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));

        jLabel1.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel1.setForeground(ColorPalette.POWDER_SKY);

        jLabel2.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel2.setForeground(ColorPalette.POWDER_SKY);

        jPanel3.setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        jPanel4.setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        jPanel5.setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        
        jScrollPane1.putClientProperty(FlatClientProperties.STYLE, "arc: 5;");
        jScrollPane3.putClientProperty(FlatClientProperties.STYLE, "arc: 5;");
        txtDate.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        txtDoctor.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
    }

    private long getBookedCountAsDate(String doctorId, LocalDate selectedDate){
        List<Appointment> allDoctorAppointments = AppContext.getContext()
                .getAppointmentPersistenceHandler()
                .getAppointmentsByDoctorId(doctorId);
        
        return allDoctorAppointments.stream().filter(app ->!app.isDeleted())
                .filter(app -> app.getStatus() !=AppointmentStatus.CANCELLED)
                .filter(app ->app.getDate() !=null && app.getDate().toLocalDate().equals(selectedDate))
                .count();
    }
    
    private void initTable(){
        //Tab Appointment
        String[] columnAvailable = {"Doctor ID", "Doctor Name", "Specialization", "Date", "Availability Status"};
        modelAvailable = new DefaultTableModel(columnAvailable, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        tblAvailable.setModel(modelAvailable);
        
        //Tab MyAppointment
        String[] columnMyAppointment = {"Appointment ID", "Doctor ID", "Date", "Status"};
        modelMyAppointment = new DefaultTableModel(columnMyAppointment, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        jTable1.setModel(modelMyAppointment);
    }
    
    private void search(){
        modelAvailable.setRowCount(0);
        String dateSelected = txtDate.getText();
        
        if (dateSelected =="yyy-mm-dd" || dateSelected.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please enter a date(yyyy-mm-dd)");
        } 
        
        LocalDate selecteDate;
        try{
            selecteDate = LocalDate.parse(dateSelected);
        }catch (Exception e){
            JOptionPane.showMessageDialog(this, "Invalid date format! Use YYYY-MM-DD", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (selecteDate.isBefore(LocalDate.now())) {
        JOptionPane.showMessageDialog(
            this,
            "Cannot search appointments for past dates!",
            "Invalid Date",
            JOptionPane.WARNING_MESSAGE
        );
        return;
        }
        
        String doctorName = txtDoctor.getText().trim().toLowerCase();
               
        List<Doctor> doctor = AppContext.getContext().getDoctorPersistenceHandler().getAllWithUserDetail();
        
        for (Doctor d:doctor){
            if(!d.isDeleted()){
                
                String fullName = d.getFullName() != null ? d.getFullName() : "";
                
                if (!doctorName.isEmpty() && !fullName.toLowerCase().contains(doctorName)){
                    continue;
                }
                
                long bookCount = getBookedCountAsDate(d.getDoctorId(), selecteDate);
                
                String availability;
                if (bookCount >= MAX_DAILY_APPOINTMENTS){
                    availability = "FULL";
                }else{
                    availability = "AVAILABLE";
                }
                
                modelAvailable.addRow(new Object[]{
                    d.getDoctorId(),
                    d.getFullName(),
                    d.getSpecialization(),
                    selecteDate.toString(),
                    availability
                });
            }
        }
    }
    
    private void handleAppointment(){
        int selectedRow = tblAvailable.getSelectedRow();
        
        if (selectedRow == -1){
            JOptionPane.showMessageDialog(this, "Please select a doctor for appointment!");
            return;
        }
        
        Patient currentUser = (Patient) UserContext.getInstance().getCurrentActiveUser();
        if (currentUser == null) return;
        
        String doctorId = (String) modelAvailable.getValueAt(selectedRow, 0);
        String doctorName = (String) modelAvailable.getValueAt(selectedRow, 1);
        String dateSelected = (String) modelAvailable.getValueAt(selectedRow, 3);
        String status = (String) modelAvailable.getValueAt(selectedRow, 4);
        
        if (status !=null && status.contains("FULL") ){
            JOptionPane.showMessageDialog(this, "Sorry!" + doctorName + "is FULL on" + dateSelected + "Please select another doctor or date",
            "Booking FULL",
            JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        LocalDate localDate;
        try {
            localDate = LocalDate.parse(dateSelected);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid date format selected!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (localDate.isBefore(LocalDate.now())) {
        JOptionPane.showMessageDialog(
            this,
            "Cannot book an appointment for a past date! Please select today or a future date.",
            "Invalid Date",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }
        
        boolean alreadyBooked = AppContext.getContext()
            .getAppointmentPersistenceHandler()
            .hasPatientBookedDoctorOnDate(currentUser.getPatientId(), doctorId, localDate);
        
        if (alreadyBooked) {
        JOptionPane.showMessageDialog(
            this,
            "You have already booked an appointment with " + doctorName + " on " + dateSelected + "!\n" +
            "You can only book the same doctor once per day.",
            "Duplicate Booking Limit",
            JOptionPane.WARNING_MESSAGE
        );
        return;
    }
        
        
        int confirm = JOptionPane.showConfirmDialog(this, "Confirm book with " + doctorName + " on" + dateSelected + "?",
        "Confirm Booking",
        JOptionPane.YES_NO_OPTION);
        
        if (confirm ==JOptionPane.YES_OPTION){
            LocalDateTime appointmentDateTime = localDate.atTime(9, 0);
            
            Appointment newAppointment = AppContext.getContext().getAppointmentPersistenceHandler().createAppointment(appointmentDateTime, AppointmentStatus.PENDING_APPROVAL, currentUser.getUserId(), doctorId);
            
            if (newAppointment != null){
                JOptionPane.showMessageDialog(this, "Appointment Booked Successfull! ID: "+ newAppointment.getAppointmentId());
                
                search();
                loadMyAppointment();
            }
        }
        
    }
    
    private void loadMyAppointment(){
        modelMyAppointment.setRowCount(0);
        
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if (currentUser ==null) return;
        
        List<Appointment> list  = AppContext.getContext().getAppointmentPersistenceHandler()
                .getAppointmentsByPatientId(currentUser.getUserId());
        
        for (Appointment ap : list){
            modelMyAppointment.addRow(new Object[]{
                ap.getAppointmentId(),
                ap.getDoctorId(),
                ap.getDate(),
                ap.getStatus()
            });
        }
    }
    
    private void cancelAppointment(){
        int selectedRow = jTable1.getSelectedRow();
        
        if(selectedRow == -1){
            JOptionPane.showMessageDialog(this, "Please select an appointment to cancel!");
            return;
        }
        
        String appointmentId = (String) modelMyAppointment.getValueAt(selectedRow, 0);
        Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler().getById(appointmentId);
        
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            JOptionPane.showMessageDialog(this, "This appointment has already been cancelled!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        
        
        if (appointment !=null){
            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel appointment " + appointmentId + "?",
                    "Confirm Cancel",
                    JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION){
                appointment.setStatus(AppointmentStatus.CANCELLED);
                AppContext.getContext().getAppointmentPersistenceHandler().save(appointment, true);
                
                JOptionPane.showMessageDialog(this, "Appointment Cancelled!");
                loadMyAppointment();
                
                
                
            }
        }
        
    }
    
    private void reschedueAppointment() {
    int rowSelected = jTable1.getSelectedRow();
    if (rowSelected == -1) {
        JOptionPane.showMessageDialog(this, "Please select an appointment to reschedule!");
        return;
    }

    String appointmentId = (String) modelMyAppointment.getValueAt(rowSelected, 0);
    Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler().getById(appointmentId);

    if (appointment == null) return;

    if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
        JOptionPane.showMessageDialog(this, "This appointment is already cancelled!", "Warning", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String currentDate = appointment.getDate() != null ? appointment.getDate().toLocalDate().toString() : "";
    String newDate = JOptionPane.showInputDialog(this, "Enter new appointment date (yyyy-mm-dd):", currentDate);

    if (newDate == null || newDate.trim().isEmpty()) {
        return;
    }

    LocalDate newLocalDate;
    try {
        newLocalDate = LocalDate.parse(newDate.trim());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Invalid date format! Please enter as YYYY-MM-DD (e.g. 2026-09-30)");
        return;
    }

    if (newLocalDate.isBefore(LocalDate.now())) {
        JOptionPane.showMessageDialog(
                this,
                "Cannot reschedule an appointment to a past date!",
                "Invalid Date",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    long bookedCount = getBookedCountAsDate(appointment.getDoctorId(), newLocalDate);
    if (bookedCount >= MAX_DAILY_APPOINTMENTS) {
        JOptionPane.showMessageDialog(
                this, 
                "Doctor is FULL on " + newDate.trim() + "! Please select another date.",
                "Doctor FULL",
                JOptionPane.WARNING_MESSAGE
        );
        return;
    }

    LocalDateTime newLocalDateTime = newLocalDate.atTime(9, 0);
    appointment.setDate(newLocalDateTime);
    appointment.setStatus(AppointmentStatus.PENDING_APPROVAL);

    AppContext.getContext().getAppointmentPersistenceHandler().save(appointment, true);

    JOptionPane.showMessageDialog(this, "Appointment rescheduled successfully to " + newDate.trim() + "!");

    loadMyAppointment();
    
    if (txtDate.getText() != null && !txtDate.getText().equals("yyyy-mm-dd") && !txtDate.getText().trim().isEmpty()) {
        try {
            search();
        } catch (Exception e) {}
    }
}
    
    private void initEvent(){
        jTabbedPane1.addChangeListener(e -> {
            if( jTabbedPane1.getSelectedIndex() == 1){
                loadMyAppointment();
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

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtDoctor = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        btnSearch = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        txtDate = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblAvailable = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        btnBook = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        btnCancel = new javax.swing.JButton();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setText("Doctor: ");

        txtDoctor.setBackground(new java.awt.Color(204, 204, 204));
        txtDoctor.setForeground(new java.awt.Color(0, 0, 0));

        jLabel2.setText("Date: ");

        btnSearch.setBackground(new java.awt.Color(0, 85, 165));
        btnSearch.setForeground(new java.awt.Color(176, 224, 230));
        btnSearch.setText("Search");
        btnSearch.addActionListener(this::btnSearchActionPerformed);

        btnReset.setBackground(new java.awt.Color(0, 85, 165));
        btnReset.setForeground(new java.awt.Color(176, 224, 230));
        btnReset.setText("Reset");
        btnReset.addActionListener(this::btnResetActionPerformed);

        txtDate.setBackground(new java.awt.Color(204, 204, 204));
        txtDate.setForeground(new java.awt.Color(0, 0, 0));
        txtDate.setText("yyyy-mm-dd");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(62, 62, 62)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDoctor, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                    .addComponent(txtDate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 341, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnSearch, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnReset, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(53, 53, 53))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtDoctor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSearch))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2)
                        .addComponent(txtDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnReset))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        tblAvailable.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane3.setViewportView(tblAvailable);

        jPanel1.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        btnBook.setBackground(new java.awt.Color(0, 85, 165));
        btnBook.setForeground(new java.awt.Color(176, 224, 230));
        btnBook.setText("Book Appointment");
        btnBook.addActionListener(this::btnBookActionPerformed);

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(290, Short.MAX_VALUE)
                .addComponent(btnBook)
                .addGap(292, 292, 292))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addComponent(btnBook)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        jPanel1.add(jPanel4, java.awt.BorderLayout.PAGE_END);

        jTabbedPane1.addTab("Book Appointment", jPanel1);

        jPanel2.setLayout(new java.awt.BorderLayout());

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

        jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jButton1.setBackground(new java.awt.Color(0, 85, 165));
        jButton1.setForeground(new java.awt.Color(176, 224, 230));
        jButton1.setText("Reschedule");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        btnCancel.setBackground(new java.awt.Color(0, 85, 165));
        btnCancel.setForeground(new java.awt.Color(176, 224, 230));
        btnCancel.setText("Cancel");
        btnCancel.addActionListener(this::btnCancelActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(216, 216, 216)
                .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(122, 122, 122)
                .addComponent(btnCancel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(216, 216, 216))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(btnCancel))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        jPanel2.add(jPanel5, java.awt.BorderLayout.PAGE_END);

        jTabbedPane1.addTab("My Appointment", jPanel2);

        add(jTabbedPane1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtDate.setText("yyyy-mm-dd");
        txtDoctor.setText(" ");
        
        modelAvailable.setRowCount(0);
        tblAvailable.clearSelection();       
    }//GEN-LAST:event_btnResetActionPerformed

    private void btnCancelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelActionPerformed
        cancelAppointment();
    }//GEN-LAST:event_btnCancelActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        reschedueAppointment();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void btnSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSearchActionPerformed
        search();
    }//GEN-LAST:event_btnSearchActionPerformed

    private void btnBookActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBookActionPerformed
        handleAppointment();
    }//GEN-LAST:event_btnBookActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBook;
    private javax.swing.JButton btnCancel;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnSearch;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable tblAvailable;
    private javax.swing.JTextField txtDate;
    private javax.swing.JTextField txtDoctor;
    // End of variables declaration//GEN-END:variables
}
