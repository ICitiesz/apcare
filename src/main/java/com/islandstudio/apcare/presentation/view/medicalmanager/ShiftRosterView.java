package com.islandstudio.apcare.presentation.view.medicalmanager;

import com.islandstudio.apcare.constant.Job;
import com.islandstudio.apcare.constant.Month;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.core.exception.DataRedundantException;
import com.islandstudio.apcare.core.exception.PastDateException;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.Roster;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.util.List;

public class ShiftRosterView extends javax.swing.JPanel implements ComponentConfiguration {
    
    private final DefaultTableModel rosterTable = new DefaultTableModel(){
        @Override
        // To make the table uneditable
        // lambda expression (parameter -> body to execute) is not possible as they work for only functional interfaces(action listener)
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };
    private final DefaultComboBoxModel monthComboBox = new DefaultComboBoxModel();
    private final DefaultComboBoxModel daySelected = new DefaultComboBoxModel();
    private final DefaultComboBoxModel doctorComboBox = new DefaultComboBoxModel();
    private final DefaultComboBoxModel jobComboBox = new DefaultComboBoxModel();
    private final String columnName[] = {"Date", "Task", "Doctor-in-charge"};
    private final MedicalManager medicalManager = AppContext.
                getContext().
                getMedicalManagerPersistenceHandler().
                getMedicalManagerByUserId(UserContext.
                        getInstance().
                        getCurrentActiveUser().
                        getUserId());
    private int row = -1;
    
    public ShiftRosterView() {
        rosterTable.setColumnIdentifiers(columnName);  
        for(Roster r : getRosters()){
            for (Doctor d : getDoctors()){
                if(r.getDoctorId().equals(d.getDoctorId())){
                    String value[] = {r.getDate().toString(),Job.formatValue(r.getJob().toString()), d.getFullName()};
                    rosterTable.addRow(value);
                    break;
                }
            }
        }
        String[] month = Month.getAllMonths();
        
        for(String m : month){
            monthComboBox.addElement(m);
        }
        
        for(String j : Job.getAllJobs()){
            jobComboBox.addElement(j);
        }
        
        for(Doctor d : getDoctors()){
            doctorComboBox.addElement(d.getFullName());
        } 
        initComponents();
        yearTf.setText(Integer.toString(LocalDate.now().getYear()));
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        jLabel1.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel1.setForeground(ColorPalette.POWDER_SKY);

        jLabel2.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel2.setForeground(ColorPalette.POWDER_SKY);

        jLabel3.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel3.setForeground(ColorPalette.POWDER_SKY);

        jLabel4.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel4.setForeground(ColorPalette.POWDER_SKY);

        jLabel5.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel5.setForeground(ColorPalette.POWDER_SKY);

        yearTf.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        yearTf.setForeground(ColorPalette.POWDER_SKY);

        monthCmb.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        monthCmb.setForeground(ColorPalette.POWDER_SKY);

        dayCmb.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        dayCmb.setForeground(ColorPalette.POWDER_SKY);

        jobCmb.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jobCmb.setForeground(ColorPalette.POWDER_SKY);

        doctorCmb.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        doctorCmb.setForeground(ColorPalette.POWDER_SKY);

        createBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        createBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        createBtn.setForeground(ColorPalette.POWDER_SKY);

        updateBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        updateBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        updateBtn.setForeground(ColorPalette.POWDER_SKY);

        deleteRoster.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        deleteRoster.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        deleteRoster.setForeground(ColorPalette.POWDER_SKY);
    }

    private List<Doctor> getDoctors(){
        return AppContext.
                getContext().
                getDoctorPersistenceHandler().
                getDoctorByMedicalManagerId(medicalManager.getMedicalManagerId());
    }
    
    private List<Roster> getRosters(){
        return AppContext.
                getContext().
                getRosterPersistenceHandler().
                getRostersByMedicalManagerId(medicalManager.getMedicalManagerId());        
    }
    
    private int convertMonthToInt(String month){
        switch(month){
            case "January":
                return 1;
            case "February":
                return 2;
            case "March":
                return 3;
            case "April":
                return 4;
            case "May":
                return 5;
            case "June":
                return 6;
            case "July":
                return 7;
            case "August":
                return 8;
            case "September":
                return 9;
            case "October":
                return 10;
            case "November":
                return 11;
            case "December":
                return 12;
        }
        return 0;
    }
    
    private boolean rosterExistedCheck(LocalDate date, Job job, Doctor doctor, boolean isUpdate){
        List<Roster> rosterListOfTargetDate = getRosters().
                stream().
                filter(r -> r.getDate().isEqual(date)).
                toList();
        int row = jTable1.getSelectedRow();
        int count = 0;
        if(isUpdate){
            for(Roster r : rosterListOfTargetDate){
                // If the job or the doctor is the target roster to modify                
                // Ignores the target roster
                // But remove this condition when job or doctor repeat once
                // As we are looking by row, there must be a cell that is redundant
                // To avoid job and doctor redundant at the same time, the check is separated into by cells per row
                if (r.getJob().equals(Job.valueOf(
                        rosterTable.getValueAt(row,1).toString().toUpperCase()))   
                       && count == 0) {
                    count += 1;
                    continue;
                }
                if(r.getDoctorId().equals(doctor.getDoctorId()) && count == 0){
                    count += 1;
                    continue;                    
                }
                if(r.getJob().equals(job) || r.getDoctorId().equals(doctor.getDoctorId())){
                    return true;
                }
                else{
                    return false;
                }
            }
        }else{
            for(Roster r : rosterListOfTargetDate){
                // The job had been done by other doctors or the doctor is in-charge for other jobs
                if(r.getJob().equals(job) || r.getDoctorId().equals(doctor.getDoctorId())){
                    return true;
                }
                else{
                    return false;
                }
            }
        }
        return false;
        
    }
    
    private void refreshRosterTable(){
        rosterTable.setRowCount(0);
        for(Roster r : getRosters()){
            for (Doctor d : getDoctors()){
                if(r.getDoctorId().equals(d.getDoctorId())){
                    String value[] = {r.getDate().toString(),Job.formatValue(r.getJob().toString()), d.getFullName()};
                    rosterTable.addRow(value);
                    break;
                }
            }
        }
    }
    
    private void refreshDayComboBox(){
        switch(monthCmb.getSelectedItem().toString()){
            case "January", "March", "May", "July", "August", "October", "December":
                for(int i = 1 ; i <= 31; i++){
                    daySelected.addElement(i);
                }
                break;
            case "April", "June", "September", "November":
                for(int i = 1 ; i <= 30; i++){
                    daySelected.addElement(i);
                }
                break;
            case "February":
                int year = Integer.parseInt(yearTf.getText());
                int is_leap_year = 0;
                if(year%4 == 0 && year%400 == 0 && year %100 != 0)
                {
                    is_leap_year = 1;
                }
                if (is_leap_year == 0){
                    for(int i = 1 ; i <= 28; i++){
                        daySelected.addElement(i);
                    }
                    break; 
                }else{
                    for(int i = 1 ; i <= 29; i++){
                        daySelected.addElement(i);
                    }
                    break; 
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

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        monthCmb = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        doctorCmb = new javax.swing.JComboBox<>();
        jobCmb = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        dayCmb = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        yearTf = new javax.swing.JTextField();
        createBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        deleteRoster = new javax.swing.JButton();

        jTable1.setModel(rosterTable);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTable1MouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(jTable1);

        monthCmb.setModel(monthComboBox);
        monthCmb.addItemListener(this::monthCmbItemStateChanged);

        jLabel1.setText("Month: ");

        jLabel2.setText("Doctor: ");

        jLabel3.setText("Job: ");

        doctorCmb.setModel(doctorComboBox);

        jobCmb.setModel(jobComboBox
        );

        jLabel4.setText("Day: ");

        dayCmb.setModel(daySelected);

        jLabel5.setText("Year: ");

        createBtn.setText("Create Roster");
        createBtn.addActionListener(this::createBtnActionPerformed);

        updateBtn.setText("Update Roster");
        updateBtn.addActionListener(this::updateBtnActionPerformed);

        deleteRoster.setText("Delete Roster");
        deleteRoster.addActionListener(this::deleteRosterActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(137, 137, 137)
                        .addComponent(createBtn)
                        .addGap(185, 185, 185)
                        .addComponent(updateBtn)))
                .addGap(166, 166, 166)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(deleteRoster)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel5))
                                .addGap(76, 76, 76)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(monthCmb, 0, 77, Short.MAX_VALUE)
                                    .addComponent(yearTf)))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4))
                                .addGap(74, 74, 74)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dayCmb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(doctorCmb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(92, 92, 92)
                                .addComponent(jobCmb, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(213, 213, 213))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap(62, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(74, 74, 74)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(createBtn)
                    .addComponent(updateBtn)
                    .addComponent(deleteRoster))
                .addGap(63, 63, 63))
            .addGroup(layout.createSequentialGroup()
                .addGap(126, 126, 126)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(yearTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(48, 48, 48)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(monthCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1))
                .addGap(55, 55, 55)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(dayCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(52, 52, 52)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(jobCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(61, 61, 61)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(doctorCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void monthCmbItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_monthCmbItemStateChanged
        if (dayCmb.getItemCount() != 0){
            dayCmb.removeAllItems();
        }
        refreshDayComboBox();
    }//GEN-LAST:event_monthCmbItemStateChanged

    private void jTable1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseReleased
        int row = jTable1.getSelectedRow();
        
        LocalDate date = LocalDate.parse(String.valueOf(rosterTable.getValueAt(row, 0)));
        int year = date.getYear();
        Month month = Month.valueOf(date.getMonth().name());
        int day = date.getDayOfMonth();
        yearTf.setText(String.valueOf(year));
        monthCmb.setSelectedItem(Month.formatValue(month.toString()));
        dayCmb.setSelectedItem(day);
        
        String job = rosterTable.getValueAt(row, 1).toString();
        jobCmb.setSelectedItem(job);
        String name = rosterTable.getValueAt(row, 2).toString();
        doctorCmb.setSelectedItem(name);

    }//GEN-LAST:event_jTable1MouseReleased

    private void createBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createBtnActionPerformed
        try{
            int year = Integer.parseInt(yearTf.getText());
            int month = convertMonthToInt(monthCmb.getSelectedItem().toString());
            int day = Integer.parseInt(dayCmb.getSelectedItem().toString());
            LocalDate date = LocalDate.of(year,month,day);
            
            Job job = Job.valueOf(jobCmb.getSelectedItem().toString().toUpperCase());
            
            String name = doctorCmb.getSelectedItem().toString();
            String doctorId = null;
            
            for(Doctor d : getDoctors()){
                if(name.equals(d.getFullName())){
                    doctorId = d.getDoctorId();
                }else{
                    continue;
                }
                if(date.isBefore(LocalDate.now())){
                    throw new PastDateException();
                }else if(rosterExistedCheck(date, job, d, false)){
                    throw new DataRedundantException();
                }else{
                    Roster roster = AppContext.
                            getContext().
                            getRosterPersistenceHandler().
                            createRoster(date, 
                                    job, 
                                    doctorId, 
                                    medicalManager.getMedicalManagerId());
                    refreshRosterTable();
                    JOptionPane.showMessageDialog(null, "Roster created! \nDate: " + 
                                roster.getDate().toString() + "\nTask: " + 
                                Job.formatValue(roster.getJob().toString()) + "\nDoctor-in-charge: " +
                                name,
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                    yearTf.setText("");
                }
            }
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            //When a string is converted to num 
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, 
                    "Strings are entered! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(DataRedundantException e){
            JOptionPane.showMessageDialog(null, 
                    "Roster existed! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(PastDateException e){
            JOptionPane.showMessageDialog(null, 
                    e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_createBtnActionPerformed

    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        try{
            int year = Integer.parseInt(yearTf.getText());
            int month = convertMonthToInt(monthCmb.getSelectedItem().toString());
            int day = Integer.parseInt(dayCmb.getSelectedItem().toString());
            LocalDate date = LocalDate.of(year,month,day);
            
            Job job = Job.valueOf(jobCmb.getSelectedItem().toString().toUpperCase());
            
            String name = doctorCmb.getSelectedItem().toString();
            String doctorId = null;
            int row = jTable1.getSelectedRow();
            
            for(Doctor d : getDoctors()){
                if(name.equals(d.getFullName())){
                    doctorId = d.getDoctorId();
                }else{
                    continue;
                }            
                if(date.isBefore(LocalDate.now())){
                    throw new PastDateException();
                }else if(rosterExistedCheck(date, job, d, true)){
                    throw new DataRedundantException();
                }else{
                    Roster roster = AppContext.
                            getContext().
                            getRosterPersistenceHandler().
                            updateRoster(getRosters().get(row).getRosterId(),
                                    date, 
                                    job, 
                                    doctorId, 
                                    medicalManager.getMedicalManagerId());
                    refreshRosterTable();
                    JOptionPane.showMessageDialog(null, "Roster updated! \nDate: " + 
                                roster.getDate().toString() + "\nTask: " + 
                                Job.formatValue(roster.getJob().toString()) + "\nDoctor-in-charge: " +
                                name,
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);
                    yearTf.setText("");
                }
            }
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            //When a string is converted to num 
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, 
                    "Strings are entered! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(DataRedundantException e){
            JOptionPane.showMessageDialog(null, 
                    "Roster existed! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(PastDateException e){
            JOptionPane.showMessageDialog(null, 
                    e.getMessage(), 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    private void deleteRosterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteRosterActionPerformed
        try{
            int row = jTable1.getSelectedRow();
            if (row == -1){
                throw new NullPointerException();
            }else{
                String currentRosterId = getRosters().get(row).getRosterId();
                AppContext.
                        getContext().
                        getRosterPersistenceHandler().
                        softDeleteById(currentRosterId);
                refreshRosterTable();
                JOptionPane.showMessageDialog(null, "Roster deleted!",
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);
            }   
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteRosterActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton createBtn;
    private javax.swing.JComboBox<String> dayCmb;
    private javax.swing.JButton deleteRoster;
    private javax.swing.JComboBox<String> doctorCmb;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JComboBox<String> jobCmb;
    private javax.swing.JComboBox<String> monthCmb;
    private javax.swing.JButton updateBtn;
    private javax.swing.JTextField yearTf;
    // End of variables declaration//GEN-END:variables
}
