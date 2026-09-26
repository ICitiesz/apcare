package com.islandstudio.apcare.presentation.view.doctor;

import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.MedicalRecord;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Comparator;

public class PatientMedicalRecord extends javax.swing.JPanel implements ComponentConfiguration
{
    private String selectedPatientId;
    private String searchQuery = "";

    public PatientMedicalRecord()
    {
        showPatientList();
    }

    private void showPatientList()
    {
        removeAll();
        initComponents();
        patientNameSearchField.setText(searchQuery);
        configurePatientList();
        loadPatients();
        if (selectedPatientId != null)
        {
            loadMedicalRecords();
        }
        revalidate();
        repaint();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        titleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(28f));
        titleLabel.setForeground(ColorPalette.POWDER_SKY);

        searchLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        searchLabel.setForeground(ColorPalette.POWDER_SKY);

        patientNameSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        searchButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));

        patientSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        patientSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        recordSectionLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(17f));
        recordSectionLabel.setForeground(ColorPalette.POWDER_SKY);

        searchButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        searchButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        searchButton.setForeground(ColorPalette.POWDER_SKY);

        selectButton.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        selectButton.setFont(FontManager.getGoogleSansMedium().deriveFont(16f));
        selectButton.setForeground(ColorPalette.POWDER_SKY);
    }

    private void configurePatientList()
    {
        patientTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        medicalRecordTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        ((AbstractDocument) patientNameSearchField.getDocument()).setDocumentFilter(new DocumentFilter()
        {
            @Override
            public void insertString(FilterBypass bypass, int offset, String text,
                    AttributeSet attributes) throws BadLocationException
            {
                if (text != null && text.matches("[A-Za-z ]*"))
                {
                    super.insertString(bypass, offset, text, attributes);
                }
            }

            @Override
            public void replace(FilterBypass bypass, int offset, int length, String text,
                    AttributeSet attributes) throws BadLocationException
            {
                if (text != null && text.matches("[A-Za-z ]*"))
                {
                    super.replace(bypass, offset, length, text, attributes);
                }
            }
        });
        patientNameSearchField.addActionListener(event -> searchButtonActionPerformed(event));
        patientTable.getSelectionModel().addListSelectionListener(event ->
        {
            if (!event.getValueIsAdjusting() && selectedPatientId != null)
            {
                int row = patientTable.getSelectedRow();
                if (row >= 0 && !selectedPatientId.equals(
                        String.valueOf(patientTable.getValueAt(row, 0))))
                {
                    selectedPatientId = null;
                    selectedPatientLabel.setText("No patient selected");
                    ((DefaultTableModel) medicalRecordTable.getModel()).setRowCount(0);
                }
            }
        });
        medicalRecordTable.addMouseListener(new MouseAdapter()
        {
            @Override
            public void mouseClicked(MouseEvent event)
            {
                int row = medicalRecordTable.rowAtPoint(event.getPoint());
                if (row >= 0)
                {
                    showRecordDetails(String.valueOf(
                            medicalRecordTable.getValueAt(row, 0)));
                }
            }
        });
    }

    private void loadPatients()
    {
        DefaultTableModel model = (DefaultTableModel) patientTable.getModel();
        model.setRowCount(0);
        String query = searchQuery.toLowerCase();
        AppContext.getContext().getPatientPersistenceHandler().getAllWithUserDetail()
                .stream()
                .filter(patient -> !patient.isDeleted())
                .filter(patient -> patient.getFullName() != null)
                .filter(patient -> patient.getFullName().toLowerCase().contains(query))
                .sorted(Comparator.comparing(Patient::getFullName,
                        String.CASE_INSENSITIVE_ORDER))
                .forEach(patient -> model.addRow(new Object[]{
                    patient.getPatientId(), patient.getFullName(),
                    patient.getGender(), patient.getContactNum()
                }));
    }

    private void loadMedicalRecords()
    {
        DefaultTableModel model = (DefaultTableModel) medicalRecordTable.getModel();
        model.setRowCount(0);
        if (selectedPatientId == null)
        {
            selectedPatientLabel.setText("No patient selected");
            return;
        }
        Patient patient = AppContext.getContext().getPatientPersistenceHandler()
                .getById(selectedPatientId);
        selectedPatientLabel.setText(patient == null
                ? "Patient: " + selectedPatientId
                : "Patient: " + patient.getFullName() + " (" + selectedPatientId + ")");
        AppContext.getContext().getMedicalRecordPersistenceHandler().getAll()
                .stream()
                .filter(record -> !record.isDeleted())
                .filter(record -> selectedPatientId.equals(record.getPatientId()))
                .sorted(Comparator.comparing(MedicalRecord::getRecordDate,
                        Comparator.nullsLast(Comparator.reverseOrder()))
                        .thenComparing(MedicalRecord::getRecordId,
                                Comparator.nullsLast(Comparator.reverseOrder())))
                .forEach(record -> model.addRow(new Object[]{
                    record.getRecordId(), record.getRecordDate(),
                    record.getDiagnosis(), record.getDoctorId()
                }));
    }

    private void showRecordDetails(String recordId)
    {
        MedicalRecord record = AppContext.getContext()
                .getMedicalRecordPersistenceHandler().getById(recordId);
        if (record == null || record.isDeleted() || selectedPatientId == null
                || !selectedPatientId.equals(record.getPatientId()))
        {
            JOptionPane.showMessageDialog(this, "This medical record is unavailable.",
                    "Medical Records", JOptionPane.WARNING_MESSAGE);
            return;
        }
        removeAll();
        setLayout(new BorderLayout());
        add(new javax.swing.JScrollPane(
                new PatientMedicalRecordDetails(recordId, this::showPatientList)),
                BorderLayout.CENTER);
        revalidate();
        repaint();
    }

    private void searchButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        searchQuery = patientNameSearchField.getText().trim();
        selectedPatientId = null;
        selectedPatientLabel.setText("No patient selected");
        ((DefaultTableModel) medicalRecordTable.getModel()).setRowCount(0);
        loadPatients();
    }

    private void selectButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        int row = patientTable.getSelectedRow();
        if (row < 0)
        {
            JOptionPane.showMessageDialog(this, "Need to Select a Patient.",
                    "Medical Records", JOptionPane.WARNING_MESSAGE);
            return;
        }
        selectedPatientId = String.valueOf(patientTable.getValueAt(row, 0));
        loadMedicalRecords();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        titleLabel = new javax.swing.JLabel();
        searchLabel = new javax.swing.JLabel();
        patientNameSearchField = new javax.swing.JTextField();
        searchButton = new javax.swing.JButton();
        patientSectionLabel = new javax.swing.JLabel();
        patientScrollPane = new javax.swing.JScrollPane();
        patientTable = new javax.swing.JTable();
        selectButton = new javax.swing.JButton();
        selectedPatientLabel = new javax.swing.JLabel();
        recordSectionLabel = new javax.swing.JLabel();
        recordScrollPane = new javax.swing.JScrollPane();
        medicalRecordTable = new javax.swing.JTable();
        recordHintLabel = new javax.swing.JLabel();

        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        titleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titleLabel.setText("Patient Medical Records");

        searchLabel.setText("Name :");

        searchButton.setText("Search");
        searchButton.addActionListener(this::searchButtonActionPerformed);

        patientSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        patientSectionLabel.setText("Patients Area");

        patientTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Patient ID", "Patient Name", "Gender", "Contact"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        patientScrollPane.setViewportView(patientTable);

        selectButton.setText("Select");
        selectButton.addActionListener(this::selectButtonActionPerformed);

        recordSectionLabel.setFont(new java.awt.Font("Segoe UI", 1, 17)); // NOI18N
        recordSectionLabel.setText("Medical Record History");

        medicalRecordTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Record ID", "Record Date", "Diagnosis", "Doctor ID"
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(searchLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(patientNameSearchField)
                        .addGap(12, 12, 12)
                        .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(patientScrollPane)
                    .addComponent(recordScrollPane)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(patientSectionLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(selectButton, javax.swing.GroupLayout.PREFERRED_SIZE, 104, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(37, 37, 37)
                                .addComponent(selectedPatientLabel))
                            .addComponent(recordSectionLabel)
                            .addComponent(recordHintLabel)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(205, 205, 205)
                                .addComponent(titleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                        .addGap(259, 259, 259)))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(titleLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(searchLabel)
                    .addComponent(patientNameSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(searchButton, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addComponent(patientSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(patientScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(selectButton)
                    .addComponent(selectedPatientLabel))
                .addGap(22, 22, 22)
                .addComponent(recordSectionLabel)
                .addGap(8, 8, 8)
                .addComponent(recordScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addComponent(recordHintLabel)
                .addGap(24, 24, 24))
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable medicalRecordTable;
    private javax.swing.JTextField patientNameSearchField;
    private javax.swing.JScrollPane patientScrollPane;
    private javax.swing.JLabel patientSectionLabel;
    private javax.swing.JTable patientTable;
    private javax.swing.JLabel recordHintLabel;
    private javax.swing.JScrollPane recordScrollPane;
    private javax.swing.JLabel recordSectionLabel;
    private javax.swing.JButton searchButton;
    private javax.swing.JLabel searchLabel;
    private javax.swing.JButton selectButton;
    private javax.swing.JLabel selectedPatientLabel;
    private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
}
