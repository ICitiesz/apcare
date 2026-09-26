package com.islandstudio.apcare.presentation.view.doctor;

import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.*;
import com.islandstudio.apcare.entity.domain.LabRequest;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class PatientMedicalRecordDetails extends javax.swing.JPanel implements ComponentConfiguration
{
    private Runnable closeAction;

    public PatientMedicalRecordDetails()
    {
        initComponents();
    }

    public PatientMedicalRecordDetails(String recordId, Runnable closeAction)
    {
        this();
        this.closeAction = closeAction;
        loadDetails(recordId);
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
    }

    private void loadDetails(String recordId)
    {
        MedicalRecord record = AppContext.getContext()
                .getMedicalRecordPersistenceHandler().getById(recordId);
        if (record == null || record.isDeleted())
        {
            JOptionPane.showMessageDialog(this, "This medical record is unavailable.",
                    "Medical Record Details", JOptionPane.WARNING_MESSAGE);
            return;
        }

        medicalRecordIdField.setText(display(record.getRecordId()));
        recordDateField.setText(display(record.getRecordDate()));
        vitalSignsArea.setText(display(record.getVitalSigns()));
        diagnosisArea.setText(display(record.getDiagnosis()));
        notesArea.setText(display(record.getConsultationNotes()));
        appointmentIdField.setText(display(record.getAppointmentId()));
        doctorIdField.setText(display(record.getDoctorId()));
        loadPrescriptions(recordId);
        loadLabRequest(recordId);
    }

    private void loadPrescriptions(String recordId)
    {
        DefaultTableModel model = (DefaultTableModel) prescriptionTable.getModel();
        model.setRowCount(0);
        List<Prescription> prescriptions = AppContext.getContext()
                .getPrescriptionPersistenceHandler().getAll().stream()
                .filter(prescription -> !prescription.isDeleted())
                .filter(prescription -> recordId.equals(prescription.getRecordId()))
                .toList();
        prescriptionSummaryLabel.setText(prescriptions.isEmpty()
                ? "No prescription" : "Prescription ID: " + prescriptions.stream()
                        .map(Prescription::getPrescriptionId)
                        .reduce((first, second) -> first + ", " + second).orElse(""));

        List<PrescriptionDetail> details = AppContext.getContext()
                .getPrescriptionDetailPersistenceHandler().getAll();
        for (Prescription prescription : prescriptions)
        {
            details.stream()
                    .filter(detail -> !detail.isDeleted())
                    .filter(detail -> prescription.getPrescriptionId()
                            .equals(detail.getPrescriptionId()))
                    .forEach(detail -> model.addRow(new Object[]{
                        prescription.getPrescriptionId(),
                        detail.getMedicineId(),
                        detail.getName(),
                        detail.getDosage(),
                        detail.getFrequency(),
                        detail.getDuration()
                    }));
        }
    }

    private void loadLabRequest(String recordId)
    {
        LabRequest request = AppContext.getContext().getLabRequestPersistenceHandler()
                .getAll().stream()
                .filter(item -> !item.isDeleted())
                .filter(item -> recordId.equals(item.getRecordId()))
                .findFirst().orElse(null);
        if (request == null)
        {
            return;
        }

        TestType testType = AppContext.getContext().getTestTypePersistenceHandler()
                .getById(request.getTestTypeId());
        requestIdField.setText(display(request.getRequestId()));
        requestDateField.setText(display(request.getRequestDate()));
        testTypeNameField.setText(testType == null
                ? display(request.getTestTypeId()) : display(testType.getName()));
        statusField.setText(display(request.getRequestStatus()));
        reasonField.setText(display(request.getReason()));
        labDoctorIdField.setText(display(request.getDoctorId()));
    }

    private String display(Object value)
    {
        return value == null ? "" : String.valueOf(value);
    }

    private void closeDetailsButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        if (closeAction != null)
        {
            closeAction.run();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        closeDetailsButton = new javax.swing.JButton();
        recordSectionLabel = new javax.swing.JLabel();
        medicalRecordIdLabel = new javax.swing.JLabel();
        medicalRecordIdField = new javax.swing.JTextField();
        recordDateLabel = new javax.swing.JLabel();
        recordDateField = new javax.swing.JTextField();
        vitalSignsLabel = new javax.swing.JLabel();
        vitalSignsScrollPane = new javax.swing.JScrollPane();
        vitalSignsArea = new javax.swing.JTextArea();
        diagnosisLabel = new javax.swing.JLabel();
        diagnosisScrollPane = new javax.swing.JScrollPane();
        diagnosisArea = new javax.swing.JTextArea();
        notesLabel = new javax.swing.JLabel();
        notesScrollPane = new javax.swing.JScrollPane();
        notesArea = new javax.swing.JTextArea();
        appointmentIdLabel = new javax.swing.JLabel();
        appointmentIdField = new javax.swing.JTextField();
        doctorIdLabel = new javax.swing.JLabel();
        doctorIdField = new javax.swing.JTextField();
        prescriptionSectionLabel = new javax.swing.JLabel();
        prescriptionSummaryLabel = new javax.swing.JLabel();
        prescriptionScrollPane = new javax.swing.JScrollPane();
        prescriptionTable = new javax.swing.JTable();
        labSectionLabel = new javax.swing.JLabel();
        requestIdLabel = new javax.swing.JLabel();
        requestIdField = new javax.swing.JTextField();
        requestDateLabel = new javax.swing.JLabel();
        requestDateField = new javax.swing.JTextField();
        testTypeNameLabel = new javax.swing.JLabel();
        testTypeNameField = new javax.swing.JTextField();
        statusLabel = new javax.swing.JLabel();
        statusField = new javax.swing.JTextField();
        reasonLabel = new javax.swing.JLabel();
        reasonField = new javax.swing.JTextField();
        labDoctorIdLabel = new javax.swing.JLabel();
        labDoctorIdField = new javax.swing.JTextField();

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        titleLabel.setText("Medical Record Details");

        closeDetailsButton.setText("Close Details");
        closeDetailsButton.addActionListener(this::closeDetailsButtonActionPerformed);

        recordSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        recordSectionLabel.setText("Medical Record Information :");

        medicalRecordIdLabel.setText("Medical Record ID");

        medicalRecordIdField.setEditable(false);

        recordDateLabel.setText("Record Date");

        recordDateField.setEditable(false);

        vitalSignsLabel.setText("Vital Signs");

        vitalSignsArea.setEditable(false);
        vitalSignsArea.setLineWrap(true);
        vitalSignsArea.setRows(2);
        vitalSignsArea.setWrapStyleWord(true);
        vitalSignsScrollPane.setViewportView(vitalSignsArea);

        diagnosisLabel.setText("Diagnosis");

        diagnosisArea.setEditable(false);
        diagnosisArea.setLineWrap(true);
        diagnosisArea.setRows(2);
        diagnosisArea.setWrapStyleWord(true);
        diagnosisScrollPane.setViewportView(diagnosisArea);

        notesLabel.setText("Notes");

        notesArea.setEditable(false);
        notesArea.setLineWrap(true);
        notesArea.setRows(2);
        notesArea.setWrapStyleWord(true);
        notesScrollPane.setViewportView(notesArea);

        appointmentIdLabel.setText("Appointment ID");

        appointmentIdField.setEditable(false);

        doctorIdLabel.setText("Doctor ID");

        doctorIdField.setEditable(false);

        prescriptionSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        prescriptionSectionLabel.setText("Digital Prescription Information :");

        prescriptionTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Prescription ID", "Medicine ID", "Name", "Dosage", "Frequency", "Duration"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        prescriptionScrollPane.setViewportView(prescriptionTable);

        labSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        labSectionLabel.setText("Lab Information :");

        requestIdLabel.setText("Request ID");

        requestIdField.setEditable(false);

        requestDateLabel.setText("Request Date");

        requestDateField.setEditable(false);

        testTypeNameLabel.setText("Test Type Name");

        testTypeNameField.setEditable(false);

        statusLabel.setText("Status");

        statusField.setEditable(false);

        reasonLabel.setText("Reason");

        reasonField.setEditable(false);

        labDoctorIdLabel.setText("Doctor ID");

        labDoctorIdField.setEditable(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(titleLabel)
                        .addGap(139, 139, 139)
                        .addComponent(closeDetailsButton))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(medicalRecordIdLabel)
                            .addComponent(recordDateLabel)
                            .addComponent(vitalSignsLabel)
                            .addComponent(diagnosisLabel)
                            .addComponent(notesLabel)
                            .addComponent(appointmentIdLabel)
                            .addComponent(doctorIdLabel))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(medicalRecordIdField)
                            .addComponent(recordDateField)
                            .addComponent(vitalSignsScrollPane)
                            .addComponent(diagnosisScrollPane)
                            .addComponent(notesScrollPane)
                            .addComponent(appointmentIdField)
                            .addComponent(doctorIdField)))
                    .addComponent(prescriptionScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(requestIdLabel)
                            .addComponent(requestDateLabel)
                            .addComponent(testTypeNameLabel)
                            .addComponent(statusLabel)
                            .addComponent(reasonLabel)
                            .addComponent(labDoctorIdLabel))
                        .addGap(24, 24, 24)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(requestIdField)
                            .addComponent(requestDateField)
                            .addComponent(testTypeNameField)
                            .addComponent(statusField)
                            .addComponent(reasonField)
                            .addComponent(labDoctorIdField)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(recordSectionLabel)
                            .addComponent(prescriptionSectionLabel)
                            .addComponent(prescriptionSummaryLabel)
                            .addComponent(labSectionLabel))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(titleLabel)
                    .addComponent(closeDetailsButton))
                .addGap(18, 18, 18)
                .addComponent(recordSectionLabel)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(medicalRecordIdLabel)
                    .addComponent(medicalRecordIdField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(recordDateLabel)
                    .addComponent(recordDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(vitalSignsLabel)
                    .addComponent(vitalSignsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(diagnosisLabel)
                    .addComponent(diagnosisScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(notesLabel)
                    .addComponent(notesScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(appointmentIdLabel)
                    .addComponent(appointmentIdField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(doctorIdLabel)
                    .addComponent(doctorIdField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(prescriptionSectionLabel)
                .addGap(5, 5, 5)
                .addComponent(prescriptionSummaryLabel)
                .addGap(8, 8, 8)
                .addComponent(prescriptionScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labSectionLabel)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(requestIdLabel)
                    .addComponent(requestIdField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(requestDateLabel)
                    .addComponent(requestDateField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(testTypeNameLabel)
                    .addComponent(testTypeNameField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(statusLabel)
                    .addComponent(statusField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(reasonLabel)
                    .addComponent(reasonField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labDoctorIdLabel)
                    .addComponent(labDoctorIdField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField appointmentIdField;
    private javax.swing.JLabel appointmentIdLabel;
    private javax.swing.JButton closeDetailsButton;
    private javax.swing.JTextArea diagnosisArea;
    private javax.swing.JLabel diagnosisLabel;
    private javax.swing.JScrollPane diagnosisScrollPane;
    private javax.swing.JTextField doctorIdField;
    private javax.swing.JLabel doctorIdLabel;
    private javax.swing.JTextField labDoctorIdField;
    private javax.swing.JLabel labDoctorIdLabel;
    private javax.swing.JLabel labSectionLabel;
    private javax.swing.JTextField medicalRecordIdField;
    private javax.swing.JLabel medicalRecordIdLabel;
    private javax.swing.JTextArea notesArea;
    private javax.swing.JLabel notesLabel;
    private javax.swing.JScrollPane notesScrollPane;
    private javax.swing.JScrollPane prescriptionScrollPane;
    private javax.swing.JLabel prescriptionSectionLabel;
    private javax.swing.JLabel prescriptionSummaryLabel;
    private javax.swing.JTable prescriptionTable;
    private javax.swing.JTextField reasonField;
    private javax.swing.JLabel reasonLabel;
    private javax.swing.JTextField recordDateField;
    private javax.swing.JLabel recordDateLabel;
    private javax.swing.JLabel recordSectionLabel;
    private javax.swing.JTextField requestDateField;
    private javax.swing.JLabel requestDateLabel;
    private javax.swing.JTextField requestIdField;
    private javax.swing.JLabel requestIdLabel;
    private javax.swing.JTextField statusField;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField testTypeNameField;
    private javax.swing.JLabel testTypeNameLabel;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JTextArea vitalSignsArea;
    private javax.swing.JLabel vitalSignsLabel;
    private javax.swing.JScrollPane vitalSignsScrollPane;
    // End of variables declaration//GEN-END:variables
}
