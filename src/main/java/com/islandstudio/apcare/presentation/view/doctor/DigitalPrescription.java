package com.islandstudio.apcare.presentation.view.doctor;

import com.islandstudio.apcare.constant.io.PersistenceFile;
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
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DigitalPrescription extends javax.swing.JPanel implements ComponentConfiguration
{
    private String selectedRecordId;
    private String selectedPatientId;
    private String editingPrescriptionId;

    public DigitalPrescription()
    {
        initComponents();
        configureTables();
        addComponentListener(new ComponentAdapter()
        {
            @Override
            public void componentShown(ComponentEvent event)
            {
                refreshPanelData();
            }
        });
        refreshPanelData();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        titleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(28f));
        titleLabel.setForeground(ColorPalette.POWDER_SKY);

        medicalRecordSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        medicalRecordSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        medicineSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        medicineSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        selectedMedicineSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        selectedMedicineSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        selectButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        selectButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        selectButton.setForeground(ColorPalette.POWDER_SKY);

        deleteButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        deleteButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        deleteButton.setForeground(ColorPalette.POWDER_SKY);

        saveButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        saveButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        saveButton.setForeground(ColorPalette.POWDER_SKY);
    }

    private void refreshPanelData()
    {
        selectedRecordId = null;
        selectedPatientId = null;
        editingPrescriptionId = null;
        medicalRecordTable.clearSelection();
        medicineTable.clearSelection();
        selectedRecordLabel.setText("");
        clearSelectedMedicines();
        saveButton.setText("Save");
        loadMedicalRecords();
        loadMedicines();
    }

    private void configureTables()
    {
        medicalRecordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        selectedMedicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        medicineTable.getSelectionModel().addListSelectionListener(event ->
        {
            if (!event.getValueIsAdjusting())
            {
                addSelectedMedicine();
            }
        });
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

    private void loadMedicalRecords()
    {
        DefaultTableModel model = (DefaultTableModel) medicalRecordTable.getModel();
        model.setRowCount(0);
        Doctor doctor = getCurrentDoctor();
        if (doctor == null)
        {
            return;
        }

        AppContext.getContext().getMedicalRecordPersistenceHandler().getAll().stream()
                .filter(record -> !record.isDeleted())
                .filter(record -> doctor.getDoctorId().equals(record.getDoctorId()))
                .forEach(record -> model.addRow(new Object[]{
                    record.getRecordId(), record.getRecordDate(),
                    record.getPatientId(), record.getDiagnosis()
                }));
    }

    private void loadMedicines()
    {
        DefaultTableModel model = (DefaultTableModel) medicineTable.getModel();
        model.setRowCount(0);

        try (BufferedReader reader = new BufferedReader(new FileReader(
                PersistenceFile.MEDICINE.getPersistenceFile())))
        {
            String dataRow;
            while ((dataRow = reader.readLine()) != null)
            {
                String[] medicineData = dataRow.split(",", -1);
                if (medicineData.length < 6)
                {
                    continue;
                }
                if (medicineData.length >= 9
                        && Boolean.parseBoolean(medicineData[8].trim()))
                {
                    continue;
                }

                model.addRow(new Object[]{
                    getMedicineValue(medicineData[0]),
                    getMedicineValue(medicineData[1]),
                    getMedicineValue(medicineData[2]),
                    getMedicineValue(medicineData[3]),
                    getMedicineValue(medicineData[4]),
                    getMedicineValue(medicineData[5])
                });
            }
        }
        catch (IOException exception)
        {
            showMessage("Unable to read medicine.txt.", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String getMedicineValue(String value)
    {
        String trimmedValue = value.trim();
        return trimmedValue.equalsIgnoreCase("NULL") ? "" : trimmedValue;
    }

    private void selectButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        int selectedRow = medicalRecordTable.getSelectedRow();
        if (selectedRow < 0)
        {
            showMessage("Select a medical record first.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        selectedRecordId = String.valueOf(medicalRecordTable.getValueAt(selectedRow, 0));
        selectedPatientId = String.valueOf(medicalRecordTable.getValueAt(selectedRow, 2));
        selectedRecordLabel.setText("Selected Record: " + selectedRecordId
                + "    Patient: " + selectedPatientId);
        loadExistingPrescription();
    }

    private void loadExistingPrescription()
    {
        clearSelectedMedicines();
        Prescription prescription = AppContext.getContext().getPrescriptionPersistenceHandler().getAll().stream()
                .filter(item -> !item.isDeleted() && selectedRecordId.equals(item.getRecordId()))
                .findFirst()
                .orElse(null);

        if (prescription == null)
        {
            editingPrescriptionId = null;
            saveButton.setText("Save");
            return;
        }

        editingPrescriptionId = prescription.getPrescriptionId();
        DefaultTableModel model = (DefaultTableModel) selectedMedicineTable.getModel();
        AppContext.getContext().getPrescriptionDetailPersistenceHandler().getAll().stream()
                .filter(detail -> !detail.isDeleted())
                .filter(detail -> editingPrescriptionId.equals(detail.getPrescriptionId()))
                .forEach(detail -> model.addRow(new Object[]{
                    detail.getMedicineId(), detail.getName(), detail.getDosage(),
                    detail.getFrequency(), detail.getDuration()
                }));
        saveButton.setText("Update");
    }

    private void addSelectedMedicine()
    {
        int selectedRow = medicineTable.getSelectedRow();
        if (selectedRow < 0)
        {
            return;
        }

        String medicineId = String.valueOf(medicineTable.getValueAt(selectedRow, 0));
        DefaultTableModel selectedModel = (DefaultTableModel) selectedMedicineTable.getModel();
        for (int row = 0; row < selectedModel.getRowCount(); row++)
        {
            if (medicineId.equals(String.valueOf(selectedModel.getValueAt(row, 0))))
            {
                medicineTable.clearSelection();
                return;
            }
        }

        selectedModel.addRow(new Object[]{
            medicineId,
            medicineTable.getValueAt(selectedRow, 1),
            medicineTable.getValueAt(selectedRow, 3),
            medicineTable.getValueAt(selectedRow, 4),
            medicineTable.getValueAt(selectedRow, 5)
        });
        medicineTable.clearSelection();
    }

    private void deleteButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        int selectedRow = selectedMedicineTable.getSelectedRow();
        if (selectedRow < 0)
        {
            showMessage("Select a medicine from the lower table first.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        ((DefaultTableModel) selectedMedicineTable.getModel()).removeRow(selectedRow);
    }

    private void saveButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        if (selectedRecordId == null)
        {
            showMessage("Select and confirm a medical record first.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (selectedMedicineTable.isEditing())
        {
            selectedMedicineTable.getCellEditor().stopCellEditing();
        }

        DefaultTableModel model = (DefaultTableModel) selectedMedicineTable.getModel();
        if (model.getRowCount() == 0)
        {
            showMessage("Add at least one medicine before saving.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        for (int row = 0; row < model.getRowCount(); row++)
        {
            if (isBlank(model.getValueAt(row, 2)) || isBlank(model.getValueAt(row, 3))
                    || isBlank(model.getValueAt(row, 4)))
            {
                showMessage("Dosage, frequency and duration cannot be empty.", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        Doctor doctor = getCurrentDoctor();
        MedicalRecord record = AppContext.getContext().getMedicalRecordPersistenceHandler().getById(selectedRecordId);
        if (doctor == null || record == null)
        {
            showMessage("Doctor or medical record could not be found.", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean isUpdate = editingPrescriptionId != null;
        String prescriptionId = isUpdate ? editingPrescriptionId : getNextPrescriptionId();
        Prescription prescription = new Prescription(
                prescriptionId, LocalDate.now(), selectedRecordId,
                selectedPatientId, doctor.getDoctorId()
        );
        AppContext.getContext().getPrescriptionPersistenceHandler().save(prescription, isUpdate);
        savePrescriptionDetails(prescriptionId, model);

        editingPrescriptionId = prescriptionId;
        saveButton.setText("Update");
        showMessage("Prescription " + prescriptionId
                + (isUpdate ? " updated" : " saved") + " successfully.",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void savePrescriptionDetails(String prescriptionId, DefaultTableModel model)
    {
        List<PrescriptionDetail> allDetails = AppContext.getContext()
                .getPrescriptionDetailPersistenceHandler().getAll();
        Map<String, PrescriptionDetail> existingByMedicineId = new HashMap<>();
        allDetails.stream()
                .filter(detail -> !detail.isDeleted())
                .filter(detail -> prescriptionId.equals(detail.getPrescriptionId()))
                .forEach(detail -> existingByMedicineId.put(detail.getMedicineId(), detail));

        for (int row = 0; row < model.getRowCount(); row++)
        {
            String medicineId = text(model.getValueAt(row, 0));
            PrescriptionDetail existingDetail = existingByMedicineId.remove(medicineId);
            String detailId = existingDetail == null
                    ? getNextPrescriptionDetailId() : existingDetail.getPrescriptionDetailId();
            PrescriptionDetail detail = new PrescriptionDetail(
                    detailId,
                    normalizeTextFileValue(text(model.getValueAt(row, 1))),
                    normalizeTextFileValue(text(model.getValueAt(row, 2))),
                    normalizeTextFileValue(text(model.getValueAt(row, 3))),
                    normalizeTextFileValue(text(model.getValueAt(row, 4))),
                    medicineId,
                    prescriptionId
            );
            AppContext.getContext().getPrescriptionDetailPersistenceHandler()
                    .save(detail, existingDetail != null);
        }

        existingByMedicineId.values().forEach(detail -> AppContext.getContext()
                .getPrescriptionDetailPersistenceHandler()
                .softDeleteById(detail.getPrescriptionDetailId()));
    }

    private String getNextPrescriptionId()
    {
        int maximum = AppContext.getContext().getPrescriptionPersistenceHandler().getAll().stream()
                .map(Prescription::getPrescriptionId)
                .filter(id -> id != null && id.matches("PRE\\d{5}"))
                .mapToInt(id -> Integer.parseInt(id.substring(3)))
                .max().orElse(0);
        return String.format("PRE%05d", maximum + 1);
    }

    private String getNextPrescriptionDetailId()
    {
        int maximum = AppContext.getContext().getPrescriptionDetailPersistenceHandler().getAll().stream()
                .map(PrescriptionDetail::getPrescriptionDetailId)
                .filter(id -> id != null && id.matches("PD\\d{5}"))
                .mapToInt(id -> Integer.parseInt(id.substring(2)))
                .max().orElse(0);
        return String.format("PD%05d", maximum + 1);
    }

    private void clearSelectedMedicines()
    {
        ((DefaultTableModel) selectedMedicineTable.getModel()).setRowCount(0);
    }

    private String normalizeTextFileValue(String value)
    {
        return value.replace(',', '|').replace('\r', ' ').replace('\n', ' ').trim();
    }

    private String text(Object value)
    {
        return value == null ? "" : String.valueOf(value).trim();
    }

    private boolean isBlank(Object value)
    {
        return text(value).isBlank();
    }

    private void showMessage(String message, int messageType)
    {
        JOptionPane.showMessageDialog(this, message, "Digital Prescription", messageType);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        medicalRecordSectionLabel = new javax.swing.JLabel();
        medicalRecordScrollPane = new javax.swing.JScrollPane();
        medicalRecordTable = new javax.swing.JTable();
        selectButton = new javax.swing.JButton();
        selectedRecordLabel = new javax.swing.JLabel();
        medicineSectionLabel = new javax.swing.JLabel();
        medicineScrollPane = new javax.swing.JScrollPane();
        medicineTable = new javax.swing.JTable();
        selectedMedicineSectionLabel = new javax.swing.JLabel();
        selectedMedicineScrollPane = new javax.swing.JScrollPane();
        selectedMedicineTable = new javax.swing.JTable();
        deleteButton = new javax.swing.JButton();
        saveButton = new javax.swing.JButton();

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Digital Prescription");

        medicalRecordSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        medicalRecordSectionLabel.setText("Medical Record Area");

        medicalRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Record ID", "Record Date", "Patient ID", "Diagnosis"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        medicalRecordScrollPane.setViewportView(medicalRecordTable);

        selectButton.setText("Select");
        selectButton.addActionListener(this::selectButtonActionPerformed);

        medicineSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        medicineSectionLabel.setText("Medicines Area");

        medicineTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medicine ID", "Name", "Function", "Dosage", "Frequency", "Duration"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        medicineScrollPane.setViewportView(medicineTable);

        selectedMedicineSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        selectedMedicineSectionLabel.setText("Prescription Area");

        selectedMedicineTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Medicine ID", "Name", "Dosage", "Frequency", "Duration"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        selectedMedicineScrollPane.setViewportView(selectedMedicineTable);

        deleteButton.setText("Delete");
        deleteButton.addActionListener(this::deleteButtonActionPerformed);

        saveButton.setText("Save");
        saveButton.addActionListener(this::saveButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(medicalRecordScrollPane)
                    .addComponent(medicineScrollPane)
                    .addComponent(selectedMedicineScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(medicalRecordSectionLabel)
                            .addComponent(selectedMedicineSectionLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(selectButton, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(medicineSectionLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(selectedRecordLabel)))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(deleteButton, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(saveButton, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
            .addGroup(layout.createSequentialGroup()
                .addGap(322, 322, 322)
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(316, 316, 316))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(titleLabel)
                .addGap(18, 18, 18)
                .addComponent(medicalRecordSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(medicalRecordScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectButton)
                    .addComponent(selectedRecordLabel))
                .addGap(16, 16, 16)
                .addComponent(medicineSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(medicineScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(16, 16, 16)
                .addComponent(selectedMedicineSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(selectedMedicineScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(deleteButton)
                    .addComponent(saveButton))
                .addGap(25, 25, 25))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton deleteButton;
    private javax.swing.JScrollPane medicalRecordScrollPane;
    private javax.swing.JLabel medicalRecordSectionLabel;
    private javax.swing.JTable medicalRecordTable;
    private javax.swing.JScrollPane medicineScrollPane;
    private javax.swing.JLabel medicineSectionLabel;
    private javax.swing.JTable medicineTable;
    private javax.swing.JButton saveButton;
    private javax.swing.JButton selectButton;
    private javax.swing.JScrollPane selectedMedicineScrollPane;
    private javax.swing.JLabel selectedMedicineSectionLabel;
    private javax.swing.JTable selectedMedicineTable;
    private javax.swing.JLabel selectedRecordLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
