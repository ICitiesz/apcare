package com.islandstudio.apcare.presentation.view.doctor;

import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.*;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class LabRequest extends javax.swing.JPanel implements ComponentConfiguration
{
    private String selectedRecordId;
    private String selectedPatientId;
    private String editingRequestId;
    private List<TestType> availableTestTypes = new ArrayList<>();

    public LabRequest()
    {
        initComponents();
        medicalRecordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicalRecordTable.getSelectionModel().addListSelectionListener(event ->
        {
            if (!event.getValueIsAdjusting() && selectedRecordId != null)
            {
                int row = medicalRecordTable.getSelectedRow();
                if (row < 0 || !selectedRecordId.equals(
                        String.valueOf(medicalRecordTable.getValueAt(row, 0))))
                {
                    clearRequestForm();
                }
            }
        });
        requestDateChooser.setDateFormatString("yyyy-MM-dd");
        requestDateChooser.setDate(null);
        ((AbstractDocument) reasonTextField.getDocument()).setDocumentFilter(new DocumentFilter()
        {
            @Override
            public void insertString(FilterBypass bypass, int offset, String text, AttributeSet attributes)
                    throws BadLocationException
            {
                if (text != null && text.matches("[A-Za-z0-9]*"))
                {
                    super.insertString(bypass, offset, text, attributes);
                }
            }

            @Override
            public void replace(FilterBypass bypass, int offset, int length, String text,
                    AttributeSet attributes) throws BadLocationException
            {
                if (text != null && text.matches("[A-Za-z0-9]*"))
                {
                    super.replace(bypass, offset, length, text, attributes);
                }
            }
        });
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

        recordSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        recordSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        detailsSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        detailsSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        patientNameLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        patientNameLabel.setForeground(ColorPalette.POWDER_SKY);
        recordIdLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        recordIdLabel.setForeground(ColorPalette.POWDER_SKY);
        diagnosisLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        diagnosisLabel.setForeground(ColorPalette.POWDER_SKY);
        requestDateLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        requestDateLabel.setForeground(ColorPalette.POWDER_SKY);
        reasonLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        reasonLabel.setForeground(ColorPalette.POWDER_SKY);
        priorityLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        priorityLabel.setForeground(ColorPalette.POWDER_SKY);
        testTypeLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        testTypeLabel.setForeground(ColorPalette.POWDER_SKY);

        patientNameTextField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        patientNameTextField.setForeground(ColorPalette.POWDER_SKY);
        recordIdTextField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        recordIdTextField.setForeground(ColorPalette.POWDER_SKY);
        diagnosisTextField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        diagnosisTextField.setForeground(ColorPalette.POWDER_SKY);
        requestDateChooser.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        requestDateChooser.setForeground(ColorPalette.POWDER_SKY);
        reasonTextField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        reasonTextField.setForeground(ColorPalette.POWDER_SKY);
        testTypeComboBox.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        testTypeComboBox.setForeground(ColorPalette.POWDER_SKY);
        priorityComboBox.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        priorityComboBox.setForeground(ColorPalette.POWDER_SKY);

        selectButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        selectButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        selectButton.setForeground(ColorPalette.POWDER_SKY);

        requestButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        requestButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        requestButton.setForeground(ColorPalette.POWDER_SKY);
    }

    private void refreshPanelData()
    {
        medicalRecordTable.clearSelection();
        loadMedicalRecords();
        loadTestTypes();
        clearRequestForm();
    }

    private Doctor getCurrentDoctor()
    {
        User user = UserContext.getInstance().getCurrentActiveUser();
        if (user == null)
        {
            return null;
        }
        return AppContext.getContext().getDoctorPersistenceHandler()
                .getDoctorByUserId(user.getUserId());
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

        List<com.islandstudio.apcare.entity.domain.LabRequest> requests = AppContext
                .getContext().getLabRequestPersistenceHandler().getAll();
        AppContext.getContext().getMedicalRecordPersistenceHandler().getAll().stream()
                .filter(record -> !record.isDeleted())
                .filter(record -> doctor.getDoctorId().equals(record.getDoctorId()))
                .filter(record -> requests.stream().noneMatch(request ->
                        record.getRecordId().equals(request.getRecordId()))
                        || requests.stream().anyMatch(request -> !request.isDeleted()
                        && record.getRecordId().equals(request.getRecordId())
                        && "Pending".equalsIgnoreCase(request.getRequestStatus())))
                .forEach(record -> model.addRow(new Object[]{
                    record.getRecordId(), getPatientName(record.getPatientId()),
                    record.getDiagnosis(), record.getRecordDate()
                }));
    }

    private String getPatientName(String patientId)
    {
        Patient patient = AppContext.getContext().getPatientPersistenceHandler()
                .getById(patientId);
        return patient == null ? "" : patient.getFullName();
    }

    private void loadTestTypes()
    {
        availableTestTypes = AppContext.getContext().getTestTypePersistenceHandler()
                .getAll().stream().filter(testType -> !testType.isDeleted()).toList();
        testTypeComboBox.removeAllItems();
        testTypeComboBox.addItem("");
        for (TestType testType : availableTestTypes)
        {
            testTypeComboBox.addItem(testType.getName());
        }
    }

    private TestType getSelectedTestType()
    {
        int index = testTypeComboBox.getSelectedIndex() - 1;
        return index >= 0 && index < availableTestTypes.size()
                ? availableTestTypes.get(index) : null;
    }

    private com.islandstudio.apcare.entity.domain.LabRequest getPendingRequest(String recordId)
    {
        return AppContext.getContext().getLabRequestPersistenceHandler().getAll().stream()
                .filter(request -> !request.isDeleted())
                .filter(request -> recordId.equals(request.getRecordId()))
                .filter(request -> "Pending".equalsIgnoreCase(request.getRequestStatus()))
                .findFirst().orElse(null);
    }

    private void selectButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        int row = medicalRecordTable.getSelectedRow();
        if (row < 0)
        {
            showMessage("Select a medical record first.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        String recordId = String.valueOf(medicalRecordTable.getValueAt(row, 0));
        MedicalRecord record = AppContext.getContext().getMedicalRecordPersistenceHandler()
                .getById(recordId);
        Doctor doctor = getCurrentDoctor();
        if (record == null || record.isDeleted() || doctor == null
                || !doctor.getDoctorId().equals(record.getDoctorId()))
        {
            showMessage("The selected medical record is unavailable.", JOptionPane.ERROR_MESSAGE);
            return;
        }

        selectedRecordId = record.getRecordId();
        selectedPatientId = record.getPatientId();
        patientNameTextField.setText(getPatientName(selectedPatientId));
        recordIdTextField.setText(selectedRecordId);
        diagnosisTextField.setText(record.getDiagnosis());
        com.islandstudio.apcare.entity.domain.LabRequest pendingRequest =
                getPendingRequest(selectedRecordId);
        if (pendingRequest == null)
        {
            editingRequestId = null;
            requestDateChooser.setDate(null);
            reasonTextField.setText("");
            priorityComboBox.setSelectedIndex(1);
            testTypeComboBox.setSelectedIndex(0);
            requestButton.setText("Request");
            return;
        }

        editingRequestId = pendingRequest.getRequestId();
        requestDateChooser.setDate(pendingRequest.getRequestDate() == null ? null
                : Date.from(pendingRequest.getRequestDate().atStartOfDay(
                        ZoneId.systemDefault()).toInstant()));
        reasonTextField.setText(pendingRequest.getReason());
        priorityComboBox.setSelectedItem(pendingRequest.getPriority());
        testTypeComboBox.setSelectedIndex(0);
        for (int index = 0; index < availableTestTypes.size(); index++)
        {
            if (availableTestTypes.get(index).getTestTypeId()
                    .equals(pendingRequest.getTestTypeId()))
            {
                testTypeComboBox.setSelectedIndex(index + 1);
                break;
            }
        }
    }

    private String getNextRequestId()
    {
        int maximum = AppContext.getContext().getLabRequestPersistenceHandler().getAll()
                .stream().map(com.islandstudio.apcare.entity.domain.LabRequest::getRequestId)
                .filter(id -> id != null && id.matches("REQ\\d{5}"))
                .mapToInt(id -> Integer.parseInt(id.substring(3)))
                .max().orElse(0);
        return String.format("REQ%05d", maximum + 1);
    }

    private void requestButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        if (selectedRecordId == null)
        {
            showMessage("Need to Select a Record.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Date date = requestDateChooser.getDate();
        if (date == null)
        {
            showMessage("Need to Select a Request Date.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String reason = reasonTextField.getText().trim();
        if (reason.isEmpty())
        {
            showMessage("Need to Fill in a Reason.", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!reason.matches("[A-Za-z0-9]+"))
        {
            showMessage("Reason can only contain letters and numbers.",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        TestType testType = getSelectedTestType();
        if (testType == null)
        {
            showMessage("Need to Select a Test Type.", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Doctor doctor = getCurrentDoctor();
        if (doctor == null)
        {
            showMessage("Doctor account could not be found.", JOptionPane.ERROR_MESSAGE);
            return;
        }
        MedicalRecord record = AppContext.getContext().getMedicalRecordPersistenceHandler()
                .getById(selectedRecordId);
        if (record == null || record.isDeleted()
                || !doctor.getDoctorId().equals(record.getDoctorId())
                || !selectedPatientId.equals(record.getPatientId()))
        {
            showMessage("The selected medical record is unavailable.", JOptionPane.ERROR_MESSAGE);
            return;
        }

        TestType currentTestType = AppContext.getContext().getTestTypePersistenceHandler()
                .getById(testType.getTestTypeId());
        if (currentTestType == null || currentTestType.isDeleted())
        {
            showMessage("The selected test type is no longer available.",
                    JOptionPane.WARNING_MESSAGE);
            loadTestTypes();
            return;
        }

        com.islandstudio.apcare.entity.domain.LabRequest previousRequest =
                editingRequestId == null ? null : AppContext.getContext()
                        .getLabRequestPersistenceHandler().getById(editingRequestId);
        if (editingRequestId != null && (previousRequest == null
                || previousRequest.isDeleted()
                || !"Pending".equalsIgnoreCase(previousRequest.getRequestStatus())
                || !selectedRecordId.equals(previousRequest.getRecordId())
                || !doctor.getDoctorId().equals(previousRequest.getDoctorId())))
        {
            showMessage("This lab request is no longer Pending. Select the record again.",
                    JOptionPane.WARNING_MESSAGE);
            loadMedicalRecords();
            clearRequestForm();
            return;
        }
        if (editingRequestId == null && AppContext.getContext()
                .getLabRequestPersistenceHandler().getAll().stream()
                .anyMatch(request -> selectedRecordId.equals(request.getRecordId())))
        {
            showMessage("A lab request already exists. Select the record again to edit a Pending request.",
                    JOptionPane.WARNING_MESSAGE);
            loadMedicalRecords();
            clearRequestForm();
            return;
        }

        LocalDate requestDate = date.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        boolean isUpdate = previousRequest != null;
        com.islandstudio.apcare.entity.domain.LabRequest request =
                new com.islandstudio.apcare.entity.domain.LabRequest(
                        isUpdate ? previousRequest.getRequestId() : getNextRequestId(),
                        requestDate,
                        (String) priorityComboBox.getSelectedItem(),
                        reason,
                        "Pending",
                        selectedPatientId,
                        doctor.getDoctorId(),
                        testType.getTestTypeId(),
                        selectedRecordId,
                        isUpdate ? previousRequest.getRoomId() : null
                );
        try
        {
            AppContext.getContext().getLabRequestPersistenceHandler().save(request, isUpdate);
        }
        catch (RuntimeException exception)
        {
            showMessage("Unable to save the lab request: " + exception.getMessage(),
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        showMessage("Lab request " + request.getRequestId()
                + (isUpdate ? " updated" : " saved") + " as Pending.",
                JOptionPane.INFORMATION_MESSAGE);
        clearRequestForm();
        medicalRecordTable.clearSelection();
        loadMedicalRecords();
    }

    private void clearRequestForm()
    {
        selectedRecordId = null;
        selectedPatientId = null;
        editingRequestId = null;
        patientNameTextField.setText("");
        recordIdTextField.setText("");
        diagnosisTextField.setText("");
        reasonTextField.setText("");
        requestDateChooser.setDate(null);
        priorityComboBox.setSelectedIndex(1);
        testTypeComboBox.setSelectedIndex(0);
        requestButton.setText("Request");
    }

    private void showMessage(String message, int type)
    {
        JOptionPane.showMessageDialog(this, message, "Lab Request", type);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        recordSectionLabel = new javax.swing.JLabel();
        recordScrollPane = new javax.swing.JScrollPane();
        medicalRecordTable = new javax.swing.JTable();
        selectButton = new javax.swing.JButton();
        detailsSectionLabel = new javax.swing.JLabel();
        patientNameLabel = new javax.swing.JLabel();
        patientNameTextField = new javax.swing.JTextField();
        recordIdLabel = new javax.swing.JLabel();
        recordIdTextField = new javax.swing.JTextField();
        diagnosisLabel = new javax.swing.JLabel();
        diagnosisTextField = new javax.swing.JTextField();
        requestDateLabel = new javax.swing.JLabel();
        requestDateChooser = new com.toedter.calendar.JDateChooser();
        reasonLabel = new javax.swing.JLabel();
        reasonTextField = new javax.swing.JTextField();
        priorityLabel = new javax.swing.JLabel();
        priorityComboBox = new javax.swing.JComboBox();
        testTypeLabel = new javax.swing.JLabel();
        testTypeComboBox = new javax.swing.JComboBox();
        requestButton = new javax.swing.JButton();

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Issue Lab Request");

        recordSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        recordSectionLabel.setText("Medical Records Area");

        medicalRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Record ID", "Patient Name", "Diagnostic", "Record Date"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        recordScrollPane.setViewportView(medicalRecordTable);
        medicalRecordTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        if (medicalRecordTable.getColumnModel().getColumnCount() > 0) {
            medicalRecordTable.getColumnModel().getColumn(0).setMinWidth(90);
            medicalRecordTable.getColumnModel().getColumn(0).setPreferredWidth(100);
            medicalRecordTable.getColumnModel().getColumn(0).setMaxWidth(120);
            medicalRecordTable.getColumnModel().getColumn(1).setMinWidth(140);
            medicalRecordTable.getColumnModel().getColumn(1).setPreferredWidth(200);
            medicalRecordTable.getColumnModel().getColumn(2).setMinWidth(200);
            medicalRecordTable.getColumnModel().getColumn(2).setPreferredWidth(350);
            medicalRecordTable.getColumnModel().getColumn(3).setMinWidth(110);
            medicalRecordTable.getColumnModel().getColumn(3).setPreferredWidth(120);
            medicalRecordTable.getColumnModel().getColumn(3).setMaxWidth(140);
        }

        selectButton.setText("Select");
        selectButton.addActionListener(this::selectButtonActionPerformed);

        detailsSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        detailsSectionLabel.setText("Lab Request Area");

        patientNameLabel.setText("Patient Name");

        patientNameTextField.setEditable(false);

        recordIdLabel.setText("Record ID");

        recordIdTextField.setEditable(false);

        diagnosisLabel.setText("Diagnosis");

        diagnosisTextField.setEditable(false);

        requestDateLabel.setText("Request Date");

        reasonLabel.setText("Reason");

        priorityLabel.setText("Priority");

        priorityComboBox.setModel(new javax.swing.DefaultComboBoxModel(new String[] { "High", "Normal", "Low" }));

        testTypeLabel.setText("Test Type");

        requestButton.setText("Request");
        requestButton.addActionListener(this::requestButtonActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(recordScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(patientNameLabel)
                            .addComponent(recordIdLabel)
                            .addComponent(diagnosisLabel)
                            .addComponent(requestDateLabel)
                            .addComponent(reasonLabel)
                            .addComponent(priorityLabel)
                            .addComponent(testTypeLabel))
                        .addGap(22, 22, 22)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(patientNameTextField)
                            .addComponent(recordIdTextField)
                            .addComponent(diagnosisTextField)
                            .addComponent(requestDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(reasonTextField)
                            .addComponent(priorityComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(testTypeComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(recordSectionLabel)
                            .addComponent(detailsSectionLabel)
                            .addComponent(selectButton, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(requestButton, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(30, 30, 30))
            .addGroup(layout.createSequentialGroup()
                .addGap(293, 293, 293)
                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, 522, Short.MAX_VALUE)
                .addGap(315, 315, 315))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(titleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(recordSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(recordScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(selectButton)
                .addGap(18, 18, 18)
                .addComponent(detailsSectionLabel)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(patientNameLabel)
                    .addComponent(patientNameTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(recordIdLabel)
                    .addComponent(recordIdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(diagnosisLabel)
                    .addComponent(diagnosisTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.CENTER)
                    .addComponent(requestDateLabel)
                    .addComponent(requestDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(reasonLabel)
                    .addComponent(reasonTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(priorityLabel)
                    .addComponent(priorityComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(testTypeLabel)
                    .addComponent(testTypeComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(requestButton)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel detailsSectionLabel;
    private javax.swing.JLabel diagnosisLabel;
    private javax.swing.JTextField diagnosisTextField;
    private javax.swing.JTable medicalRecordTable;
    private javax.swing.JLabel patientNameLabel;
    private javax.swing.JTextField patientNameTextField;
    private javax.swing.JComboBox priorityComboBox;
    private javax.swing.JLabel priorityLabel;
    private javax.swing.JLabel reasonLabel;
    private javax.swing.JTextField reasonTextField;
    private javax.swing.JLabel recordIdLabel;
    private javax.swing.JTextField recordIdTextField;
    private javax.swing.JScrollPane recordScrollPane;
    private javax.swing.JLabel recordSectionLabel;
    private javax.swing.JButton requestButton;
    private com.toedter.calendar.JDateChooser requestDateChooser;
    private javax.swing.JLabel requestDateLabel;
    private javax.swing.JButton selectButton;
    private javax.swing.JComboBox testTypeComboBox;
    private javax.swing.JLabel testTypeLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
