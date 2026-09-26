package com.islandstudio.apcare.presentation.view.medicalmanager;

import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.core.exception.DataRedundantException;
import com.islandstudio.apcare.entity.domain.Department;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class DepartmentView extends javax.swing.JPanel implements ComponentConfiguration {
    private final DefaultTableModel departmentTable = new DefaultTableModel()
    {
        @Override
        // To make the table uneditable
        // lambda expression (parameter -> body to execute) is not possible as they work for only  functional interfaces(action listener)
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };
    private final String columnName[] = {"Department", "Description"};
    private final DefaultTableModel doctorTable = new DefaultTableModel(){
        @Override
        public boolean isCellEditable(int row, int column){
            return false;
        }
    };
    private final String columnDoctor[]= {"Name", "Specialization"};
    private final DefaultComboBoxModel doctorWithoutDepartment = new DefaultComboBoxModel();
    // get the current user's object
    private final MedicalManager medicalManager = AppContext.
                getContext().
                getMedicalManagerPersistenceHandler().
                getMedicalManagerByUserId(UserContext.
                        getInstance().
                        getCurrentActiveUser().
                        getUserId());
    
    private List<Department> getDepartments(){
        return AppContext.
                getContext().
                getDepartmentPersistenceHandler().
                getAllDepartmentsByMedicalManagerId(medicalManager.getMedicalManagerId());
    }
    
    private List<Doctor> getDoctorsWithoutDepartment(){
        return AppContext.
                getContext().
                getDoctorPersistenceHandler().
                getDoctorWithoutDepartment(medicalManager.getMedicalManagerId());
    }
    
    private static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
    
    private void refreshDepartmentTable(){
        departmentTable.setRowCount(0);
        for(Department d : getDepartments()){
            String value[] = {d.getDepartmentName(),d.getDepartmentDescription()};
            departmentTable.addRow(value);
        }
    }
    
    private void refreshDoctorTable(int row){
        doctorTable.setRowCount(0);
        List<Doctor> doctors = AppContext.
                getContext().
                getDoctorPersistenceHandler().
                getDoctorsByDepartmentId(getDepartments().get(row).getDepartmentId());  
        
        for(Doctor d : doctors){
            String value[] = {d.getFullName(),d.getSpecialization().toString()};
            doctorTable.addRow(value);
        }
    }
    
    private void refreshDoctorComboBox(){
        doctorCmb.removeAllItems();
        for(Doctor d : getDoctorsWithoutDepartment()){
            doctorWithoutDepartment.addElement(d.getFullName());
        }  
    }
    
    public DepartmentView() {
        departmentTable.setColumnIdentifiers(columnName);
        for(Department d : getDepartments()){
            String value[] = {d.getDepartmentName(),d.getDepartmentDescription()};
            departmentTable.addRow(value);
        }
        doctorTable.setColumnIdentifiers(columnDoctor);
        for(Doctor d : getDoctorsWithoutDepartment()){
            doctorWithoutDepartment.addElement(d.getFullName());
        }

        initComponents();
        // lambda expression (parameter -> body to execute) 
        descriptionTf.addActionListener(e -> createBtn.doClick());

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

        nameTf.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        nameTf.setForeground(ColorPalette.POWDER_SKY);

        descriptionTf.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        descriptionTf.setForeground(ColorPalette.POWDER_SKY);

        doctorCmb.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        doctorCmb.setForeground(ColorPalette.POWDER_SKY);

        createBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        createBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        createBtn.setForeground(ColorPalette.POWDER_SKY);

        updateBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        updateBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        updateBtn.setForeground(ColorPalette.POWDER_SKY);

        deleteBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        deleteBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        deleteBtn.setForeground(ColorPalette.POWDER_SKY);

        assignBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        assignBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        assignBtn.setForeground(ColorPalette.POWDER_SKY);

        unassignBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        unassignBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        unassignBtn.setForeground(ColorPalette.POWDER_SKY);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        createBtn = new javax.swing.JButton();
        updateBtn = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        nameTf = new javax.swing.JTextField();
        descriptionTf = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jLabel3 = new javax.swing.JLabel();
        deleteBtn = new javax.swing.JButton();
        doctorCmb = new javax.swing.JComboBox<>();
        jLabel4 = new javax.swing.JLabel();
        assignBtn = new javax.swing.JButton();
        unassignBtn = new javax.swing.JButton();

        addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                formMouseClicked(evt);
            }
        });

        createBtn.setText("Create Department");
        createBtn.addActionListener(this::createBtnActionPerformed);

        updateBtn.setText("Update Department");
        updateBtn.addActionListener(this::updateBtnActionPerformed);

        jTable1.setModel(departmentTable);
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jTable1MouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(jTable1);

        jLabel1.setText("Department Name: ");

        jLabel2.setText("Department Description: ");

        jTable2.setModel(doctorTable);
        jScrollPane1.setViewportView(jTable2);

        jLabel3.setText("Doctors Assigned: ");

        deleteBtn.setText("Delete Department");
        deleteBtn.addActionListener(this::deleteBtnActionPerformed);

        doctorCmb.setModel(doctorWithoutDepartment);

        jLabel4.setText("Assign Doctor: ");

        assignBtn.setText("Assign Doctor");
        assignBtn.addActionListener(this::assignBtnActionPerformed);

        unassignBtn.setText("Unassign Doctor");
        unassignBtn.addActionListener(this::unassignBtnActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(createBtn)
                        .addGap(43, 43, 43)
                        .addComponent(updateBtn)
                        .addGap(44, 44, 44)
                        .addComponent(deleteBtn)
                        .addGap(79, 79, 79)
                        .addComponent(assignBtn)
                        .addGap(50, 50, 50)
                        .addComponent(unassignBtn))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(75, 75, 75)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel1)
                                        .addComponent(jLabel2))
                                    .addGap(26, 26, 26)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(descriptionTf, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(nameTf, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(jLabel4)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(doctorCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addGap(0, 42, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(nameTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(descriptionTf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(32, 32, 32)
                        .addComponent(jLabel3)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(doctorCmb, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 58, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(createBtn)
                    .addComponent(updateBtn)
                    .addComponent(deleteBtn)
                    .addComponent(assignBtn)
                    .addComponent(unassignBtn))
                .addGap(38, 38, 38))
        );
    }// </editor-fold>//GEN-END:initComponents

    
    private void updateBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_updateBtnActionPerformed
        try{
            int row = jTable1.getSelectedRow();
            if (row == -1){
                throw new NullPointerException();
            }
            String name = capitalize(nameTf.getText());
            String description = capitalize(descriptionTf.getText());
            
            if(name.matches("^[0-9]+$") || description.matches("^[0-9]+$")){
                //^[^0-9]+$ = 
                //    ^ (Anchors) "start",
                //    [0-9](negated character class) "any character that match 0 to 9",
                //    [^0-9](negated character class) "any character that does not match 0 to 9",
                //    + (Quantifier) "move to next character 1 or more times"
                //    $ (Anchors) "end"
                throw new NumberFormatException();
            }
            int count = 0;
            // Check if the input is already existed
            for (int i = 0; i < departmentTable.getRowCount(); i++){
                // If the name or the description is the target roster to modify                
                // Ignores the target roster
                // But remove this condition when name or description repeat once
                // As we are looking by row, there must be a cell that is redundant
                // To avoid name and description redundant at the same time, the check is separated into by cells per row
                if (name.equals(departmentTable.getValueAt(i, 0)) && count == 0){
                    count += 1;
                    continue;
                }
                if(description.equals(departmentTable.getValueAt(i, 1)) && count == 0){
                    count += 1;
                    continue;
                }
                
                if(name.equals(departmentTable.getValueAt(i,0)) 
                        ||
                        description.equals(departmentTable.getValueAt(i, 1))){
                // Self-made exception
                throw new DataRedundantException();
                }
                
            }
            // .trim() = remove spaces
            if(name.trim().isEmpty() || description.trim().isEmpty()){
                throw new NullPointerException();
            }else{
                Department department = AppContext.
                    getContext().
                    getDepartmentPersistenceHandler().
                    updateDepartment(getDepartments().get(jTable1.
                                getSelectedRow()).getDepartmentId(), 
                            name, description, medicalManager.getMedicalManagerId());
                refreshDepartmentTable();

                JOptionPane.showMessageDialog(null, "Department updated! \nName: " + 
                            department.getDepartmentName() + "\nDescription: " + 
                            department.getDepartmentDescription(),
                        "Info",
                        JOptionPane.INFORMATION_MESSAGE);
            }
            
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, 
                    "Numbers are entered! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(DataRedundantException e){
            JOptionPane.showMessageDialog(null, 
                    "Department existed! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }finally{
            nameTf.setText("");
            descriptionTf.setText("");
        }
    }//GEN-LAST:event_updateBtnActionPerformed

    

    private void createBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_createBtnActionPerformed
        try{
            String name = capitalize(nameTf.getText());
            String description = capitalize(descriptionTf.getText());
            
            if(name.matches("^[0-9]+$") || description.matches("^[0-9]+$")){
                //^[^0-9]+$ = 
                //    ^ (Anchors) "start",
                //    [0-9](character class) "any character that match 0 to 9",
                //    [^0-9](negated character class) "any character that does not match 0 to 9",
                //    + (Quantifier) "move to next character 1 or more times"
                //    $ (Anchors) "end"
                throw new NumberFormatException();
            }
            // Check if the input is already existed
            for (int i = 0; i < departmentTable.getRowCount(); i++){
                if(name.equals(departmentTable.getValueAt(i,0)) || description.equals(departmentTable.getValueAt(i, 1))){
                    // Self-made exception
                    throw new DataRedundantException();
                }
            }

            // .trim() = remove spaces
            if(name.trim().isEmpty() || description.trim().isEmpty()){
                throw new NullPointerException();
            }else{
                Department department = AppContext.
                        getContext().
                        getDepartmentPersistenceHandler().
                        createDepartment(name, description, medicalManager.getMedicalManagerId());
                refreshDepartmentTable();
                JOptionPane.showMessageDialog(null, "Department created! \nName: " + 
                                department.getDepartmentName() + "\nDescription: " + 
                                department.getDepartmentDescription(),
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);
            }
            
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            //When a string is converted to num (originally purpose for NumberFormatException)
        }catch(NumberFormatException e){
            JOptionPane.showMessageDialog(null, 
                    "Numbers are entered! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(DataRedundantException e){
            JOptionPane.showMessageDialog(null, 
                    "Department existed! ", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }finally{
            nameTf.setText("");
            descriptionTf.setText("");
        }
    }//GEN-LAST:event_createBtnActionPerformed

    private void assignBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_assignBtnActionPerformed
        try{
            int row = jTable1.getSelectedRow();
            if (row == -1){
                throw new NullPointerException();
            }else{
                String doctor = doctorCmb.getSelectedItem().toString();
                for(int i = 0;i < getDoctorsWithoutDepartment().size();i++){
                    Doctor value = getDoctorsWithoutDepartment().get(i);
                    if (value.getFullName().equals(doctor)){
                        AppContext.
                        getContext().
                        getDoctorPersistenceHandler().
                        updateDoctorForDepartment(value,
                                getDepartments().get(row).getDepartmentId());
                        refreshDoctorComboBox();
                        refreshDoctorTable(row);
                        JOptionPane.showMessageDialog(null, "Doctor assigned! \nName: " + 
                                doctor,
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);            
                    }
                }
            }
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_assignBtnActionPerformed

    private void deleteBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteBtnActionPerformed
        try{
            int row = jTable1.getSelectedRow();
            if (row == -1){
                throw new NullPointerException();
            }else{
            List<Doctor> doctors = AppContext.
                getContext().
                getDoctorPersistenceHandler().
                getDoctorsByDepartmentId(getDepartments().get(row).getDepartmentId());
            for(Doctor d : doctors){
                AppContext.getContext().getDoctorPersistenceHandler().updateDoctorForDepartment(d,null);
            }
            
            String currentDepId = getDepartments().get(row).getDepartmentId();
            
            AppContext.
                getContext().
                getDepartmentPersistenceHandler().
                softDeleteById(currentDepId);
            
            refreshDepartmentTable();
            refreshDoctorComboBox();
            doctorTable.setRowCount(0);
            nameTf.setText("");
            descriptionTf.setText("");
            JOptionPane.showMessageDialog(null, "Department deleted!",
                    "Info",
                    JOptionPane.INFORMATION_MESSAGE);
            }              
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_deleteBtnActionPerformed

    private void jTable1MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTable1MouseReleased
        int row = jTable1.getSelectedRow();
        
        String name = String.valueOf(departmentTable.getValueAt(row, 0));
        String description = String.valueOf(departmentTable.getValueAt(row, 1));
        nameTf.setText(name);
        descriptionTf.setText(description);
           
        refreshDoctorTable(row);
    }//GEN-LAST:event_jTable1MouseReleased

    private void unassignBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_unassignBtnActionPerformed
        try{
            int depRow = jTable1.getSelectedRow();
            int docRow = jTable2.getSelectedRow();
            if (depRow == -1 || docRow == -1){
                throw new NullPointerException();
            }else{
                String docName = String.valueOf(doctorTable.getValueAt(docRow, 0));

                List<Doctor> doctors = AppContext.
                        getContext().
                        getDoctorPersistenceHandler().
                        getDoctorsByDepartmentId(getDepartments().get(depRow).getDepartmentId());  

                for(int i = 0;i < doctors.size();i++){
                    Doctor value = doctors.get(i);
                    if (value.getFullName().equals(docName)){
                        AppContext.
                        getContext().
                        getDoctorPersistenceHandler().
                        updateDoctorForDepartment(value,
                                null);
                        refreshDoctorComboBox();
                        refreshDoctorTable(depRow);
                        JOptionPane.showMessageDialog(null, "Doctor unassigned! \nName: " + 
                                value.getFullName(),
                            "Info",
                            JOptionPane.INFORMATION_MESSAGE);            
                    }
                }
            }
            // No text field to retrieve (originally purpose for NullPointerException)
        }catch(NullPointerException e){
            JOptionPane.showMessageDialog(null, "Invalid information! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }catch(Exception e){
            JOptionPane.showMessageDialog(null, "Unexpected error occured! ",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_unassignBtnActionPerformed

    private void formMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_formMouseClicked
        // Remove selection of every table and text of every text field
        jTable1.clearSelection();
        jTable2.clearSelection();
        nameTf.setText("");
        descriptionTf.setText("");
    }//GEN-LAST:event_formMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton assignBtn;
    private javax.swing.JButton createBtn;
    private javax.swing.JButton deleteBtn;
    private javax.swing.JTextField descriptionTf;
    private javax.swing.JComboBox<String> doctorCmb;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTable jTable2;
    private javax.swing.JTextField nameTf;
    private javax.swing.JButton unassignBtn;
    private javax.swing.JButton updateBtn;
    // End of variables declaration//GEN-END:variables
}
