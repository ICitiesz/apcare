/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.patient;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.*;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.List;

/**
 *
 * @author ganho
 */
public class PatientMedicineRecord extends javax.swing.JPanel implements ComponentConfiguration{
    
    private String columnName[] = {"Prescription ID", "Issue Date", "Medicine Name", "Dosage", "Frequency", "Duration"};
    private DefaultTableModel model = new DefaultTableModel(columnName, 0){
       @Override
       public boolean isCellEditable(int row, int column){
           return false;
       }
   };
   
    /**
     * Creates new form PatientMedicineRecord
     */
    public PatientMedicineRecord() {
        initComponents();
        
        tblMedicine.setModel(model);
        tblMedicine.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        
        configureCustomComponent();
        initEvent();
    }
    
    @Override
    public void configureCustomComponent(){
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        jPanel1.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        jPanel2.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        lblPrescriptionId.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblIssueDate.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblDoctorName.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblDiagnosis.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblDoctorNote.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        lblPresMed.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        jLabel1.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));

        lblPrescriptionId.setForeground(ColorPalette.POWDER_SKY);
        lblIssueDate.setForeground(ColorPalette.POWDER_SKY);
        lblDoctorName.setForeground(ColorPalette.POWDER_SKY);
        lblDiagnosis.setForeground(ColorPalette.POWDER_SKY);
        lblDoctorNote.setForeground(ColorPalette.POWDER_SKY);
        lblPresMed.setForeground(ColorPalette.POWDER_SKY);
        jLabel1.setForeground(ColorPalette.POWDER_SKY);
        
        jPanel1.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        jPanel2.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        jScrollPane1.putClientProperty(FlatClientProperties.STYLE, "arc: 5;");

        addComponentListener(new ComponentAdapter(){
            @Override
            public void componentShown(ComponentEvent e) {
                loadMedicineData();
            }
        });
    }
    
    public void loadMedicineData(){
        model.setRowCount(0);
        
        User currentUser = UserContext.getInstance().getCurrentActiveUser();
        if(currentUser == null)return;
        
        Patient patient = AppContext.getContext().getPatientPersistenceHandler()
                .getPatientByUserId(currentUser.getUserId());
        
        String patientId = (patient != null) ? patient.getPatientId() : null;
        String userId = currentUser.getUserId();
        
        List<Prescription> prescriptions = AppContext.getContext()
                .getPrescriptionPersistenceHandler().getAll();
        
        List<PrescriptionDetail> prescriptionDetails = AppContext.getContext()
                .getPrescriptionDetailPersistenceHandler().getAll();
        
        for (Prescription p : prescriptions){
            if (p != null && !p.isDeleted()){
                boolean ownPrescription = p.getPatientId() != null &&
                        (p.getPatientId().equalsIgnoreCase(patientId) || p.getPatientId().equalsIgnoreCase(userId));
                
                if (ownPrescription){
                    String date = p.getIssueDate().toString();
                    
                    for (PrescriptionDetail d : prescriptionDetails){
                        if (d != null && !d.isDeleted() && p.getPrescriptionId().equalsIgnoreCase(d.getPrescriptionId())){
                            model.addRow(new Object[]{
                                p.getPrescriptionId(),
                                date,
                                d.getName(),
                                d.getDosage(),
                                d.getFrequency(),
                                d.getDuration()                               
                            });
                        }
                    }
                }
            }
        }    
    }
    
    private void initEvent(){
        tblMedicine.getSelectionModel().addListSelectionListener(e ->{
            if(!e.getValueIsAdjusting()){
                int selectedRow = tblMedicine.getSelectedRow();
                if (selectedRow !=-1){
                    lblPrescriptionId.setText("Prescription ID: "+ tblMedicine.getValueAt(selectedRow, 0));
                    lblIssueDate.setText("Issue Date: "+ tblMedicine.getValueAt(selectedRow, 1).toString());
                    lblPresMed.setText(tblMedicine.getValueAt(selectedRow, 2).toString());   
                    
                    updatePrescriptionDetails(tblMedicine.getValueAt(selectedRow, 0).toString());
                }
                
            }
        });
    }

    private void updatePrescriptionDetails(String prescriptionId){
        Prescription prescription = AppContext.getContext()
                .getPrescriptionPersistenceHandler().getById(prescriptionId);
        
        if(prescription != null){
            Doctor doctor = AppContext.getContext()
                    .getDoctorPersistenceHandler().getById(prescription.getDoctorId());
            
            if(doctor !=null){
                User doctorUser = AppContext.getContext()
                        .getUserPersistenceHandler().getById(doctor.getUserId());
                
                if(doctorUser != null){
                    lblDoctorName.setText("Prescribed By: Dr."+doctorUser.getFullName());
                }else{
                    lblDoctorName.setText("Prescribed By: Dr."+doctorUser.getUserId());
                }
            }
            
            MedicalRecord record = AppContext.getContext()
                    .getMedicalRecordPersistenceHandler().getById(prescription.getRecordId());
            
            if (record !=null){
                lblDiagnosis.setText("Diagnosis: " + (record.getDiagnosis() != null ? record.getDiagnosis() : "--"));
                String notes = record.getConsultationNotes();
                lblDoctorNote.setText("Doctor Note: "+record.getConsultationNotes() != null ? record.getConsultationNotes() : "N/A");
            } else{
                lblDiagnosis.setText("Diagnosis: --");
                lblDoctorNote.setText("Doctor Note: N/A");                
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

        jPanel1 = new javax.swing.JPanel();
        lblPrescriptionId = new javax.swing.JLabel();
        lblIssueDate = new javax.swing.JLabel();
        lblDoctorName = new javax.swing.JLabel();
        lblDiagnosis = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMedicine = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        lblDoctorNote = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        lblPresMed = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        setLayout(new java.awt.BorderLayout(5, 5));

        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Prescription Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 18))); // NOI18N
        jPanel1.setLayout(new java.awt.GridLayout(2, 2, 10, 10));

        lblPrescriptionId.setText("Prescription ID: --");
        jPanel1.add(lblPrescriptionId);

        lblIssueDate.setText("Issue Date: --");
        jPanel1.add(lblIssueDate);

        lblDoctorName.setText("Prescribed By: Dr. --");
        jPanel1.add(lblDoctorName);

        lblDiagnosis.setText("Diagnosis: --");
        jPanel1.add(lblDiagnosis);

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        tblMedicine.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblMedicine);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Detailed Consultation View", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Microsoft YaHei UI", 1, 18))); // NOI18N
        jPanel2.setLayout(new java.awt.GridLayout(3, 1, 5, 5));

        lblDoctorNote.setText("Doctor Note: --");
        jPanel2.add(lblDoctorNote);

        jLabel1.setText("Prescribed Medications:");
        jPanel2.add(jLabel1);

        lblPresMed.setText("--");
        jPanel2.add(lblPresMed);

        add(jPanel2, java.awt.BorderLayout.PAGE_END);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDiagnosis;
    private javax.swing.JLabel lblDoctorName;
    private javax.swing.JLabel lblDoctorNote;
    private javax.swing.JLabel lblIssueDate;
    private javax.swing.JLabel lblPresMed;
    private javax.swing.JLabel lblPrescriptionId;
    private javax.swing.JTable tblMedicine;
    // End of variables declaration//GEN-END:variables
}
