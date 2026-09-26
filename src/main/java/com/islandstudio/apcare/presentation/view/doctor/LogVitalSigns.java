package com.islandstudio.apcare.presentation.view.doctor;

import com.islandstudio.apcare.constant.AppointmentStatus;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.Appointment;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalRecord;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;

public class LogVitalSigns extends javax.swing.JPanel implements ComponentConfiguration
{
    private String editingRecordId;

    public LogVitalSigns()
    {
        initComponents();
        configureForm();
        loadAppointments();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        titleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(28f));
        titleLabel.setForeground(ColorPalette.POWDER_SKY);

        detailsSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        detailsSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        patientIdLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        patientIdLabel.setForeground(ColorPalette.POWDER_SKY);

        appointmentIdLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        appointmentIdLabel.setForeground(ColorPalette.POWDER_SKY);

        recordDateLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        recordDateLabel.setForeground(ColorPalette.POWDER_SKY);

        vitalSignsLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        vitalSignsLabel.setForeground(ColorPalette.POWDER_SKY);

        diagnosisLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        diagnosisLabel.setForeground(ColorPalette.POWDER_SKY);

        notesLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        notesLabel.setForeground(ColorPalette.POWDER_SKY);

        saveButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        saveButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        saveButton.setForeground(ColorPalette.POWDER_SKY);
    }

    private void configureForm()
    {
        appointmentTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        appointmentTable.getSelectionModel().addListSelectionListener(event ->
        {
            if (!event.getValueIsAdjusting())
            {
                populateSelectedAppointment();
            }
        });
        recordDateChooser.setDateFormatString("yyyy-MM-dd");
        recordDateChooser.setDate(new Date());
        vitalSignsTextArea.setText("BP: ");
        diagnosisTextArea.setText("Field in Symptom");
        consultationNotesTextArea.setText("Description");
    }

    private Doctor getCurrentDoctor()
    {
        User user = UserContext.getInstance().getCurrentActiveUser();
        if (user == null)
        {
            return null;
        }
        return AppContext.getContext().getDoctorPersistenceHandler().getDoctorByUserId(user.getUserId());
    }

    private void loadAppointments()
    {
        DefaultTableModel model = (DefaultTableModel) appointmentTable.getModel();
        model.setRowCount(0);
        Doctor doctor = getCurrentDoctor();
        if (doctor == null)
        {
            return;
        }

        try
        {
            AppContext.getContext().getAppointmentPersistenceHandler().getAll().stream()
                    .filter(appointment -> doctor.getDoctorId().equals(appointment.getDoctorId()))
                    .filter(appointment -> appointment.getStatus() == AppointmentStatus.APPROVED
                            || appointment.getStatus() == AppointmentStatus.COMPLETED)
                    .forEach(appointment -> model.addRow(new Object[]{appointment.getAppointmentId(), appointment.getDate(), appointment.getStatus(), appointment.getPatientId()}));
        }
        catch (Exception exception)
        {
            JOptionPane.showMessageDialog(this, "Unable to read appointments.", "Appointment Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void populateSelectedAppointment()
    {
        int row = appointmentTable.getSelectedRow();
        if (row < 0)
        {
            return;
        }
        appointmentIdTextField.setText(String.valueOf(appointmentTable.getValueAt(row, 0)));
        patientIdTextField.setText(String.valueOf(appointmentTable.getValueAt(row, 3)));
        loadMedicalRecordForSelectedAppointment();
    }

    private void loadMedicalRecordForSelectedAppointment()
    {
        String appointmentId = appointmentIdTextField.getText();
        MedicalRecord existingRecord = AppContext.getContext().getMedicalRecordPersistenceHandler().getAll().stream()
                .filter(record -> !record.isDeleted() && appointmentId.equals(record.getAppointmentId()))
                .findFirst()
                .orElse(null);

        if (existingRecord == null)
        {
            editingRecordId = null;
            recordDateChooser.setDate(new Date());
            vitalSignsTextArea.setText("BP: ");
            diagnosisTextArea.setText("Field in Symptom");
            consultationNotesTextArea.setText("Description");
            saveButton.setText("Save");
            return;
        }

        editingRecordId = existingRecord.getRecordId();
        recordDateChooser.setDate(Date.from(existingRecord.getRecordDate().atStartOfDay(ZoneId.systemDefault()).toInstant()));
        vitalSignsTextArea.setText(existingRecord.getVitalSigns());
        diagnosisTextArea.setText(existingRecord.getDiagnosis());
        consultationNotesTextArea.setText(existingRecord.getConsultationNotes());
        saveButton.setText("Update");
    }

    private String getNextRecordId()
    {
        int maximum = AppContext.getContext().getMedicalRecordPersistenceHandler().getAll().stream()
                .map(MedicalRecord::getRecordId).filter(id -> id != null && id.matches("REC\\d{5}"))
                .mapToInt(id -> Integer.parseInt(id.substring(3))).max().orElse(0);
        return String.format("REC%05d", maximum + 1);
    }

    private String normalizeTextFileValue(String value)
    {
        return value.replace(',', '|').replace('\r', ' ').replace('\n', ' ').trim();
    }

    private boolean markAppointmentComplete(String appointmentId)
    {
        Appointment appointment = AppContext.getContext().getAppointmentPersistenceHandler()
                .updateAppointmentStatus(appointmentId, AppointmentStatus.COMPLETED);

        return appointment != null;
    }

    private void clearRecordForm()
    {
        editingRecordId = null;
        appointmentTable.clearSelection();
        patientIdTextField.setText("");
        appointmentIdTextField.setText("");
        recordDateChooser.setDate(new Date());
        vitalSignsTextArea.setText("BP: ");
        diagnosisTextArea.setText("Field in Symptom");
        consultationNotesTextArea.setText("Description");
        saveButton.setText("Save");
    }

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        Doctor doctor = getCurrentDoctor();
        if (doctor == null || patientIdTextField.getText().isBlank() || appointmentIdTextField.getText().isBlank())
        {
            JOptionPane.showMessageDialog(this, "Select an appointment before saving.", "Missing Appointment", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String vitalSigns = vitalSignsTextArea.getText().trim();
        String diagnosis = diagnosisTextArea.getText().trim();
        String notes = consultationNotesTextArea.getText().trim();
        if (vitalSigns.isBlank() || vitalSigns.equalsIgnoreCase("BP:")
                || diagnosis.isBlank() || diagnosis.equalsIgnoreCase("Field in Symptom")
                || notes.isBlank() || notes.equalsIgnoreCase("Description"))
        {
            JOptionPane.showMessageDialog(this, "Complete Vital Signs, Diagnosis and Notes before saving.", "Missing Information", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Date selectedDate = recordDateChooser.getDate();
        if (selectedDate == null)
        {
            JOptionPane.showMessageDialog(this, "Select a record date.", "Missing Date", JOptionPane.WARNING_MESSAGE);
            return;
        }
        LocalDate recordDate = selectedDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        boolean isUpdate = editingRecordId != null;
        String recordId = isUpdate ? editingRecordId : getNextRecordId();
        MedicalRecord record = new MedicalRecord(recordId, recordDate,
                normalizeTextFileValue(vitalSigns), normalizeTextFileValue(diagnosis), normalizeTextFileValue(notes),
                appointmentIdTextField.getText(), patientIdTextField.getText(), doctor.getDoctorId());
        AppContext.getContext().getMedicalRecordPersistenceHandler().save(record, isUpdate);
        boolean appointmentCompleted = markAppointmentComplete(record.getAppointmentId());
        JOptionPane.showMessageDialog(this, "Medical record " + record.getRecordId() + (isUpdate ? " updated" : " saved") + " successfully.");
        if (!appointmentCompleted)
        {
            JOptionPane.showMessageDialog(this, "The record was saved, but the appointment status could not be changed to COMPLETED.", "Appointment Status", JOptionPane.WARNING_MESSAGE);
        }
        clearRecordForm();
        loadAppointments();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        appointmentSectionLabel = new javax.swing.JLabel();
        appointmentScrollPane = new javax.swing.JScrollPane();
        appointmentTable = new javax.swing.JTable();
        detailsSectionLabel = new javax.swing.JLabel();
        patientIdLabel = new javax.swing.JLabel();
        patientIdTextField = new javax.swing.JTextField();
        appointmentIdLabel = new javax.swing.JLabel();
        appointmentIdTextField = new javax.swing.JTextField();
        recordDateLabel = new javax.swing.JLabel();
        recordDateChooser = new com.toedter.calendar.JDateChooser();
        vitalSignsLabel = new javax.swing.JLabel();
        vitalSignsScrollPane = new javax.swing.JScrollPane();
        vitalSignsTextArea = new javax.swing.JTextArea();
        diagnosisLabel = new javax.swing.JLabel();
        diagnosisScrollPane = new javax.swing.JScrollPane();
        diagnosisTextArea = new javax.swing.JTextArea();
        notesLabel = new javax.swing.JLabel();
        notesScrollPane = new javax.swing.JScrollPane();
        consultationNotesTextArea = new javax.swing.JTextArea();
        saveButton = new javax.swing.JButton();

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Log Patient Vital Signs");

        appointmentTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Appointment ID", "Date & Time", "Status", "Patient ID"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        appointmentScrollPane.setViewportView(appointmentTable);

        detailsSectionLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        detailsSectionLabel.setText("——————— Record Details Area———————");

        patientIdLabel.setText("Patient ID");

        patientIdTextField.setEditable(false);

        appointmentIdLabel.setText("Appointment ID");

        appointmentIdTextField.setEditable(false);

        recordDateLabel.setText("Record Date");

        vitalSignsLabel.setText("Vital Signs");

        vitalSignsTextArea.setRows(3);
        vitalSignsScrollPane.setViewportView(vitalSignsTextArea);

        diagnosisLabel.setText("Diagnosis");

        diagnosisTextArea.setRows(3);
        diagnosisScrollPane.setViewportView(diagnosisTextArea);

        notesLabel.setText("Notes");

        consultationNotesTextArea.setRows(3);
        notesScrollPane.setViewportView(consultationNotesTextArea);

        saveButton.setText("Save");
        saveButton.addActionListener(this::saveButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(appointmentScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(patientIdLabel)
                            .addComponent(appointmentIdLabel)
                            .addComponent(recordDateLabel)
                            .addComponent(vitalSignsLabel)
                            .addComponent(diagnosisLabel)
                            .addComponent(notesLabel))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(patientIdTextField)
                            .addComponent(appointmentIdTextField)
                            .addComponent(recordDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(vitalSignsScrollPane)
                            .addComponent(diagnosisScrollPane)
                            .addComponent(notesScrollPane)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(saveButton))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(appointmentSectionLabel)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(30, 30, 30))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(275, 275, 275)
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(268, 268, 268))
            .addGroup(layout.createSequentialGroup()
                .addGap(276, 276, 276)
                .addComponent(detailsSectionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(291, 291, 291))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(titleLabel)
                .addGap(18, 18, 18)
                .addComponent(appointmentSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(appointmentScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(detailsSectionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(patientIdLabel)
                    .addComponent(patientIdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(appointmentIdLabel)
                    .addComponent(appointmentIdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(recordDateLabel)
                    .addComponent(recordDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(vitalSignsLabel)
                    .addComponent(vitalSignsScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(diagnosisLabel)
                    .addComponent(diagnosisScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(notesLabel)
                    .addComponent(notesScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(saveButton)
                .addGap(25, 25, 25))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel appointmentIdLabel;
    private javax.swing.JTextField appointmentIdTextField;
    private javax.swing.JScrollPane appointmentScrollPane;
    private javax.swing.JLabel appointmentSectionLabel;
    private javax.swing.JTable appointmentTable;
    private javax.swing.JTextArea consultationNotesTextArea;
    private javax.swing.JLabel detailsSectionLabel;
    private javax.swing.JLabel diagnosisLabel;
    private javax.swing.JScrollPane diagnosisScrollPane;
    private javax.swing.JTextArea diagnosisTextArea;
    private javax.swing.JLabel notesLabel;
    private javax.swing.JScrollPane notesScrollPane;
    private javax.swing.JLabel patientIdLabel;
    private javax.swing.JTextField patientIdTextField;
    private com.toedter.calendar.JDateChooser recordDateChooser;
    private javax.swing.JLabel recordDateLabel;
    private javax.swing.JButton saveButton;
    private javax.swing.JLabel titleLabel;
    private javax.swing.JLabel vitalSignsLabel;
    private javax.swing.JScrollPane vitalSignsScrollPane;
    private javax.swing.JTextArea vitalSignsTextArea;
    // End of variables declaration//GEN-END:variables
}
