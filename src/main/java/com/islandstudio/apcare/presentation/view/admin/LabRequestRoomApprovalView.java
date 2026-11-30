/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.LabRequestPriority;
import com.islandstudio.apcare.constant.LabRequestStatus;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.*;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.LabRequestResult;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class LabRequestRoomApprovalView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private final RoomDetailView roomDetailView;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserCreationView
     */
    public LabRequestRoomApprovalView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;
        this.roomDetailView = null;

        initComponents();
    }

    public LabRequestRoomApprovalView(MainPanel mainPanel, RoomDetailView roomDetailView, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = navSectionComponentHandler;
        this.roomDetailView = roomDetailView;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        labRequestSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Lab Request");
        labRequestSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        labRequestListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        testTypeInfoPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        approvedLabRequestDetail.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        selectedLabRequestInfoPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        labRequestIdDisplay.setFont(FontManager.getGoogleSansMedium().deriveFont(20f));
        labRequestIdDisplay.setForeground(ColorPalette.POWDER_SKY);

        labRequestListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        selectedLabRequestInfoPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        approvedLabRequestDetail.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        testTypeInfoPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        reasonDisplay.setEditable(false);
        testTypeDescriptionDisplay.setEditable(false);
        testTypeDescriptionScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20");
        reasonScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20");

        unassignLabRequestBtn.setBackground(ColorPalette.BLOOD);

        configureFontStyle();
        configureLabRequestListTable();

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.updateNavSection();
                navigationSectionComponent.addNavSection("Lab Request Room Approval", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.LAB_REQUEST_APPROVAL_VIEW);
                    return true;
                });
                updateLabRequestListTable(null);
                loadOnGoingLabRequestInfo();
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                resetField();
            }
        });

        labRequestSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateLabRequestListTable(labRequestSearchField.getText());
            }
        });

        labRequestListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() == 1) {
                    int selectedRow = labRequestListTable.getSelectedRow();

                    if (selectedRow == -1) return;

                    loadSelectedLabRequestInfo((String) labRequestListTable.getValueAt(selectedRow, 0));
                }

                if (e.getClickCount() == 2) {
                    int selectedRow = labRequestListTable.getSelectedRow();

                    if (selectedRow == -1) return;

                    String selectedLabRequestId = (String) labRequestListTable.getValueAt(selectedRow, 0);
                    LabRequest selectedLabRequest = AppContext.getContext().getLabRequestPersistenceHandler().getById(selectedLabRequestId);

                    if (selectedLabRequest == null) return;

                    int confirmation = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to approve this lab request to the room?", "Approve Lab Request", JOptionPane.YES_NO_OPTION);

                    if (confirmation != JOptionPane.YES_OPTION) return;

                    Room selectedRoom = roomDetailView.getRoomManagementView().getSelectedRoom();

                    if (selectedRoom == null) return;

                    selectedLabRequest.setRoomId(selectedRoom.getRoomId());
                    selectedLabRequest.setRequestStatus(LabRequestStatus.APPROVED.toString());

                    LabRequestResult.UpdateLabRequestResult result = AppContext.getContext().getLabRequestPersistenceHandler().updateLabRequest(selectedLabRequest);

                    switch (result) {
                        case LabRequestResult.UpdateLabRequestResult.Success(LabRequest labRequest) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request approved successfully.", "Approve Lab Request", JOptionPane.INFORMATION_MESSAGE);

                            roomDetailView.setOngoingLabRequest(labRequest);

                            loadOnGoingLabRequestInfo();
                            updateLabRequestListTable(null);
                        }

                        case LabRequestResult.UpdateLabRequestResult.LabRequestNotFound(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request not found.", "Approve Lab Request", JOptionPane.ERROR_MESSAGE);
                        }

                        case LabRequestResult.UpdateLabRequestResult.Error(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Error occurred while approving lab request", "Approve Lab Request", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
            }
        });

        markCompletedBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {},
                () -> {},
                () -> {
                    LabRequest ongoingLabRequest = roomDetailView.getOngoingLabRequest();

                    if (ongoingLabRequest == null) return;

                    int confirmation = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to mark this lab request as completed?", "Mark Lab Request as Completed", JOptionPane.YES_NO_OPTION);

                    if (confirmation != JOptionPane.YES_OPTION) return;

                    ongoingLabRequest.setRoomId(null);
                    ongoingLabRequest.setRequestStatus(LabRequestStatus.COMPLETED.toString());

                    LabRequestResult.UpdateLabRequestResult result = AppContext.getContext().getLabRequestPersistenceHandler().updateLabRequest(ongoingLabRequest);

                    switch (result) {
                        case LabRequestResult.UpdateLabRequestResult.Success(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request marked as completed successfully.", "Mark Lab Request as Completed", JOptionPane.INFORMATION_MESSAGE);

                            roomDetailView.setOngoingLabRequest(null);

                            resetField();
                            updateLabRequestListTable(null);
                            loadOnGoingLabRequestInfo();
                        }

                        case LabRequestResult.UpdateLabRequestResult.LabRequestNotFound(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request not found.", "Mark Lab Request as Completed", JOptionPane.ERROR_MESSAGE);
                        }

                        case LabRequestResult.UpdateLabRequestResult.Error(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Error occurred while marking lab request as completed", "Mark Lab Request as Completed", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
        );

        unassignLabRequestBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {},
                () -> {},
                () -> {
                    LabRequest ongoingLabRequest = roomDetailView.getOngoingLabRequest();

                    if (ongoingLabRequest == null) return;

                    int confirmation = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to unassign this lab request as rejected?", "Unassign Lab Request as Rejected", JOptionPane.YES_NO_OPTION);

                    if (confirmation != JOptionPane.YES_OPTION) return;

                    ongoingLabRequest.setRoomId(null);
                    ongoingLabRequest.setRequestStatus(LabRequestStatus.REJECTED.toString());

                    LabRequestResult.UpdateLabRequestResult result = AppContext.getContext().getLabRequestPersistenceHandler().updateLabRequest(ongoingLabRequest);

                    switch (result) {
                        case LabRequestResult.UpdateLabRequestResult.Success(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request unassigned as rejected successfully.", "Unassign Lab Request as Rejected", JOptionPane.INFORMATION_MESSAGE);

                            roomDetailView.setOngoingLabRequest(null);

                            resetField();
                            updateLabRequestListTable(null);
                            loadOnGoingLabRequestInfo();
                        }

                        case LabRequestResult.UpdateLabRequestResult.LabRequestNotFound(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Lab request not found.", "Unassign Lab Request as Rejected", JOptionPane.ERROR_MESSAGE);
                        }

                        case LabRequestResult.UpdateLabRequestResult.Error(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Error occurred while unassigning lab request as rejected", "Unassign Lab Request as Rejected", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
        );
    }

    private void loadOnGoingLabRequestInfo() {
        LabRequest ongoingLabRequest = roomDetailView.getOngoingLabRequest();

        if (ongoingLabRequest == null) {
            labRequestListTable.setEnabled(true);
            markCompletedBtn.setEnabled(false);
            unassignLabRequestBtn.setEnabled(false);
            return;
        }

        loadLabRequestInfo(ongoingLabRequest, true);
        labRequestListTable.setEnabled(false);
        markCompletedBtn.setEnabled(true);
        unassignLabRequestBtn.setEnabled(true);
    }

    private void configureFontStyle() {
        labRequestSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        labRequestSearchField.setForeground(ColorPalette.POWDER_SKY);

        labRequestRoomApprovalTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        labRequestRoomApprovalTabHeading.setForeground(ColorPalette.POWDER_SKY);

        labRequestRoomApprovalTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        labRequestRoomApprovalTabDesc.setForeground(ColorPalette.POWDER_SKY);

        approvedLabRequestLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        approvedLabRequestLabel.setForeground(ColorPalette.POWDER_SKY);

        selectedLabRequestLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        selectedLabRequestLabel.setForeground(ColorPalette.POWDER_SKY);

        doctorLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        doctorLabel.setForeground(ColorPalette.POWDER_SKY);

        patientLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        patientLabel.setForeground(ColorPalette.POWDER_SKY);

        requestDateLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        requestDateLabel.setForeground(ColorPalette.POWDER_SKY);

        requestStatusLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        requestStatusLabel.setForeground(ColorPalette.POWDER_SKY);

        requestDateDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        requestDateDisplay.setForeground(ColorPalette.POWDER_SKY);

        patientDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        patientDisplay.setForeground(ColorPalette.POWDER_SKY);

        doctorDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        doctorDisplay.setForeground(ColorPalette.POWDER_SKY);

        requestSatusDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        requestSatusDisplay.setForeground(ColorPalette.POWDER_SKY);

        reasonLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        reasonLabel.setForeground(ColorPalette.POWDER_SKY);

        reasonDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        reasonDisplay.setForeground(ColorPalette.POWDER_SKY);

        priorityLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        priorityLabel.setForeground(ColorPalette.POWDER_SKY);

        priorityDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        priorityDisplay.setForeground(ColorPalette.POWDER_SKY);

        testTypeTitleLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        testTypeTitleLabel.setForeground(ColorPalette.POWDER_SKY);

        testTypeNameLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeNameLabel.setForeground(ColorPalette.POWDER_SKY);
        testTypeNameDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeNameDisplay.setForeground(ColorPalette.POWDER_SKY);

        testTypeCategoryLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeCategoryLabel.setForeground(ColorPalette.POWDER_SKY);
        testTypeCategoryDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeCategoryDisplay.setForeground(ColorPalette.POWDER_SKY);

        testTypeDurationLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeDurationLabel.setForeground(ColorPalette.POWDER_SKY);
        testTypeDurationDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeDurationDisplay.setForeground(ColorPalette.POWDER_SKY);

        testTypeDescriptionLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeDescriptionLabel.setForeground(ColorPalette.POWDER_SKY);
        testTypeDescriptionDisplay.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        testTypeDescriptionDisplay.setForeground(ColorPalette.POWDER_SKY);
    }

    private void loadSelectedLabRequestInfo(String selectedLabRequestId) {
        LabRequest labRequest = AppContext.getContext().getLabRequestPersistenceHandler().getById(selectedLabRequestId);
        loadLabRequestInfo(labRequest, false);
    }

    private void loadLabRequestInfo(LabRequest labRequest, boolean isOngoingLabRequest) {
        if (labRequest != null) {
            selectedLabRequestLabel.setText(labRequest.getRequestId());
            priorityDisplay.setText(LabRequestPriority.fromString(labRequest.getPriority()).toString());
            requestDateDisplay.setText(labRequest.getRequestDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

            Patient patient = AppContext.getContext().getPatientPersistenceHandler().getById(labRequest.getPatientId());
            Doctor doctor = AppContext.getContext().getDoctorPersistenceHandler().getById(labRequest.getDoctorId());
            TestType testType = AppContext.getContext().getTestTypePersistenceHandler().getById(labRequest.getTestTypeId());

            patientDisplay.setText(patient.getFullName() == null ? "N/A" : patient.getFullName());
            doctorDisplay.setText(doctor.getFullName() == null ? "N/A" : doctor.getFullName());
            requestSatusDisplay.setText(LabRequestStatus.fromString(labRequest.getRequestStatus()).toString());
            reasonDisplay.setText(labRequest.getReason());

            testTypeNameDisplay.setText(testType.getName() == null ? "N/A" : testType.getName());
            testTypeCategoryDisplay.setText(testType.getCategory() == null ? "N/A" : testType.getCategory());
            testTypeDurationDisplay.setText(testType.getDurationMinutes() + " minutes");
            testTypeDescriptionDisplay.setText(testType.getDescription() == null ? "N/A" : testType.getDescription());

            if (!isOngoingLabRequest) return;

            labRequestIdDisplay.setText(labRequest.getRequestId());
        }
    }

    private void resetField() {
        selectedLabRequestLabel.setText("N/A");
        labRequestIdDisplay.setText("N/A");
        requestDateDisplay.setText("N/A");
        patientDisplay.setText("N/A");
        doctorDisplay.setText("N/A");
        requestSatusDisplay.setText("N/A");
        reasonDisplay.setText("");
        priorityDisplay.setText("N/A");

        testTypeNameDisplay.setText("N/A");
        testTypeCategoryDisplay.setText("N/A");
        testTypeDurationDisplay.setText("N/A");
        testTypeDescriptionDisplay.setText("");
    }

    private void updateLabRequestListTable(String searchCriteria) {
        if (labRequestListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<TestType> allTestTypes = AppContext.getContext().getTestTypePersistenceHandler().getAll();

            List<LabRequest> allLabRequests = AppContext.getContext().getLabRequestPersistenceHandler().getAll().stream()
                    .filter(labRequest -> (labRequest.getRequestStatus().equalsIgnoreCase(LabRequestStatus.PENDING.toString()) ||
                            labRequest.getRequestStatus().equalsIgnoreCase(LabRequestStatus.REJECTED.toString())) && labRequest.getRoomId() == null
                    )
                    .filter(labRequest -> {
                        Optional<TestType> testType = allTestTypes.stream()
                                .filter(t -> t.getTestTypeId().equals(labRequest.getTestTypeId()))
                                .findFirst();

                        return testType.isPresent() && roomDetailView.getRoomManagementView().getSelectedRoom().getRoomType().equalsIgnoreCase(testType.get().getCategory());
                    })
                    .toList();

            if (searchCriteria != null && !searchCriteria.isBlank()) {
                allLabRequests = allLabRequests.stream()
                        .filter(labRequest -> labRequest.getRequestId().toLowerCase().contains(searchCriteria.toLowerCase()) ||
                                (labRequest.getRequestDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")).contains(searchCriteria.toLowerCase())) ||
                                (LabRequestPriority.fromString(labRequest.getPriority()).toString().toLowerCase().contains(searchCriteria.toLowerCase())) ||
                                (LabRequestStatus.fromString(labRequest.getRequestStatus()).toString().toLowerCase().contains(searchCriteria.toLowerCase())))
                        .toList();
            }

            Vector<?>[] rows = allLabRequests.stream()
                    .map(labRequest -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(labRequest.getRequestId());
                        vector.add(labRequest.getRequestDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                        vector.add(LabRequestPriority.fromString(labRequest.getPriority()).toString());
                        vector.add(LabRequestStatus.fromString(labRequest.getRequestStatus()).toString());

                        return vector;
                    }).toList().toArray(new Vector[0]);

            for (Vector<?> row : rows) {
                defaultTableModel.addRow(row);
            }
        }
    }

    private void configureLabRequestListTable() {
        Dimension tableHeaderPrefSize = labRequestListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        labRequestListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        labRequestListTable.setForeground(ColorPalette.POWDER_SKY);
        labRequestListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        labRequestListTable.setRowHeight(20);
        labRequestListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(14f));
        labRequestListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        labRequestListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        labRequestListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        labRequestListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        labRequestRoomApprovalTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        labRequestRoomApprovalTabHeading = new javax.swing.JLabel();
        labRequestRoomApprovalTabDesc = new javax.swing.JLabel();
        labRequestInfoPanelContainer = new javax.swing.JPanel();
        labRequestListContentPanel = new javax.swing.JPanel();
        labRequesPanel = new javax.swing.JPanel();
        labRequestSearchField = new javax.swing.JTextField();
        labRequestListScrollPane = new javax.swing.JScrollPane();
        labRequestListTable = new javax.swing.JTable();
        selectedLabRequestInfoPanel = new javax.swing.JPanel();
        selectedLabRequestLabel = new javax.swing.JLabel();
        doctorLabel = new javax.swing.JLabel();
        patientLabel = new javax.swing.JLabel();
        requestDateLabel = new javax.swing.JLabel();
        requestStatusLabel = new javax.swing.JLabel();
        requestDateDisplay = new javax.swing.JLabel();
        patientDisplay = new javax.swing.JLabel();
        doctorDisplay = new javax.swing.JLabel();
        requestSatusDisplay = new javax.swing.JLabel();
        reasonLabel = new javax.swing.JLabel();
        priorityDisplay = new javax.swing.JLabel();
        reasonScrollPane = new javax.swing.JScrollPane();
        reasonDisplay = new javax.swing.JTextArea();
        priorityLabel = new javax.swing.JLabel();
        testTypeInfoPanel = new javax.swing.JPanel();
        testTypeTitleLabel = new javax.swing.JLabel();
        testTypeDescriptionLabel = new javax.swing.JLabel();
        testTypeCategoryLabel = new javax.swing.JLabel();
        testTypeNameLabel = new javax.swing.JLabel();
        testTypeDurationLabel = new javax.swing.JLabel();
        testTypeNameDisplay = new javax.swing.JLabel();
        testTypeCategoryDisplay = new javax.swing.JLabel();
        testTypeDurationDisplay = new javax.swing.JLabel();
        testTypeDescriptionScrollPane = new javax.swing.JScrollPane();
        testTypeDescriptionDisplay = new javax.swing.JTextArea();
        approvedLabRequestDetail = new javax.swing.JPanel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 20), new java.awt.Dimension(0, 20), new java.awt.Dimension(32767, 20));
        approvedLabRequestLabel = new javax.swing.JLabel();
        filler2 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        labRequestIdDisplay = new javax.swing.JLabel();
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 15), new java.awt.Dimension(32767, 15));
        markCompletedBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.MARK_LAB_REQUEST_AS_COMPLETED);
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 10), new java.awt.Dimension(0, 10), new java.awt.Dimension(32767, 10));
        unassignLabRequestBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UNASSIGN_LAB_REQUEST);
        filler5 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 20), new java.awt.Dimension(0, 20), new java.awt.Dimension(32767, 20));

        labRequestRoomApprovalTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        labRequestRoomApprovalTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        labRequestRoomApprovalTabHeading.setText("Lab Request Room Approval");

        labRequestRoomApprovalTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        labRequestRoomApprovalTabDesc.setText("Manage and approve lab request to the room ");

        javax.swing.GroupLayout labRequestRoomApprovalTabTitlePanelLayout = new javax.swing.GroupLayout(labRequestRoomApprovalTabTitlePanel);
        labRequestRoomApprovalTabTitlePanel.setLayout(labRequestRoomApprovalTabTitlePanelLayout);
        labRequestRoomApprovalTabTitlePanelLayout.setHorizontalGroup(
            labRequestRoomApprovalTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestRoomApprovalTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(labRequestRoomApprovalTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(labRequestRoomApprovalTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labRequestRoomApprovalTabHeading)
                    .addComponent(labRequestRoomApprovalTabDesc))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        labRequestRoomApprovalTabTitlePanelLayout.setVerticalGroup(
            labRequestRoomApprovalTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestRoomApprovalTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labRequestRoomApprovalTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labRequestRoomApprovalTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        labRequestInfoPanelContainer.setOpaque(false);

        labRequesPanel.setOpaque(false);

        labRequestSearchField.setToolTipText("Search");

        javax.swing.GroupLayout labRequesPanelLayout = new javax.swing.GroupLayout(labRequesPanel);
        labRequesPanel.setLayout(labRequesPanelLayout);
        labRequesPanelLayout.setHorizontalGroup(
            labRequesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequesPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(labRequestSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        labRequesPanelLayout.setVerticalGroup(
            labRequesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequesPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labRequestSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        labRequestListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Request Date", "Priority", "Request Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        labRequestListTable.setRowHeight(50);
        labRequestListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        labRequestListTable.getTableHeader().setReorderingAllowed(false);
        labRequestListScrollPane.setViewportView(labRequestListTable);
        if (labRequestListTable.getColumnModel().getColumnCount() > 0) {
            labRequestListTable.getColumnModel().getColumn(2).setPreferredWidth(15);
        }

        javax.swing.GroupLayout labRequestListContentPanelLayout = new javax.swing.GroupLayout(labRequestListContentPanel);
        labRequestListContentPanel.setLayout(labRequestListContentPanelLayout);
        labRequestListContentPanelLayout.setHorizontalGroup(
            labRequestListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labRequesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(labRequestListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(labRequestListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );
        labRequestListContentPanelLayout.setVerticalGroup(
            labRequestListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labRequesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labRequestListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(22, Short.MAX_VALUE))
        );

        selectedLabRequestLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        selectedLabRequestLabel.setText("N/A");
        selectedLabRequestLabel.setToolTipText("");
        selectedLabRequestLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        selectedLabRequestLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        selectedLabRequestLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        doctorLabel.setText("Doctor:");
        doctorLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        doctorLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        doctorLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        patientLabel.setText("Patient:");
        patientLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        patientLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        patientLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        requestDateLabel.setText("Request Date:");
        requestDateLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        requestDateLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        requestDateLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        requestStatusLabel.setText("Request Status");
        requestStatusLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        requestStatusLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        requestStatusLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        requestDateDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        requestDateDisplay.setText("N/A");
        requestDateDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        requestDateDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        requestDateDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        patientDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        patientDisplay.setText("N/A");
        patientDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        patientDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        patientDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        doctorDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        doctorDisplay.setText("N/A");
        doctorDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        doctorDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        doctorDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        requestSatusDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        requestSatusDisplay.setText("N/A");
        requestSatusDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        requestSatusDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        requestSatusDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        reasonLabel.setText("Reason:");
        reasonLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        reasonLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        reasonLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        priorityDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        priorityDisplay.setText("N/A");
        priorityDisplay.setToolTipText("");
        priorityDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        priorityDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        priorityDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        reasonDisplay.setColumns(20);
        reasonDisplay.setRows(5);
        reasonScrollPane.setViewportView(reasonDisplay);

        priorityLabel.setText("Priority:");
        priorityLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        priorityLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        priorityLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        javax.swing.GroupLayout selectedLabRequestInfoPanelLayout = new javax.swing.GroupLayout(selectedLabRequestInfoPanel);
        selectedLabRequestInfoPanel.setLayout(selectedLabRequestInfoPanelLayout);
        selectedLabRequestInfoPanelLayout.setHorizontalGroup(
            selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(selectedLabRequestInfoPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(doctorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(patientLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(requestDateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(requestStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(59, 59, 59)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(patientDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(requestSatusDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(doctorDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(requestDateDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(66, 66, 66)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(selectedLabRequestInfoPanelLayout.createSequentialGroup()
                        .addComponent(priorityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(priorityDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(82, 82, 82))
                    .addGroup(selectedLabRequestInfoPanelLayout.createSequentialGroup()
                        .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(reasonLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(reasonScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, selectedLabRequestInfoPanelLayout.createSequentialGroup()
                .addGap(324, 324, 324)
                .addComponent(selectedLabRequestLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addGap(322, 322, 322))
        );
        selectedLabRequestInfoPanelLayout.setVerticalGroup(
            selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(selectedLabRequestInfoPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(selectedLabRequestLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(requestDateLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(requestDateDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(priorityDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(priorityLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(patientLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(patientDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(reasonLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(selectedLabRequestInfoPanelLayout.createSequentialGroup()
                        .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(doctorLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(doctorDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(selectedLabRequestInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(requestStatusLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(requestSatusDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(reasonScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(22, Short.MAX_VALUE))
        );

        testTypeTitleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        testTypeTitleLabel.setText("Test Type");
        testTypeTitleLabel.setToolTipText("");
        testTypeTitleLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeTitleLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeTitleLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeDescriptionLabel.setText("Description:");
        testTypeDescriptionLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeDescriptionLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeDescriptionLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeCategoryLabel.setText("Category:");
        testTypeCategoryLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeCategoryLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeCategoryLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeNameLabel.setText("Name");
        testTypeNameLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeNameLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeNameLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeDurationLabel.setText("Duration:");
        testTypeDurationLabel.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeDurationLabel.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeDurationLabel.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeNameDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        testTypeNameDisplay.setText("N/A");
        testTypeNameDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeNameDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeNameDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeCategoryDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        testTypeCategoryDisplay.setText("N/A");
        testTypeCategoryDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeCategoryDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeCategoryDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeDurationDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        testTypeDurationDisplay.setText("N/A");
        testTypeDurationDisplay.setMaximumSize(new java.awt.Dimension(37, 40));
        testTypeDurationDisplay.setMinimumSize(new java.awt.Dimension(37, 40));
        testTypeDurationDisplay.setPreferredSize(new java.awt.Dimension(37, 40));

        testTypeDescriptionDisplay.setColumns(20);
        testTypeDescriptionDisplay.setRows(5);
        testTypeDescriptionScrollPane.setViewportView(testTypeDescriptionDisplay);

        javax.swing.GroupLayout testTypeInfoPanelLayout = new javax.swing.GroupLayout(testTypeInfoPanel);
        testTypeInfoPanel.setLayout(testTypeInfoPanelLayout);
        testTypeInfoPanelLayout.setHorizontalGroup(
            testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(testTypeInfoPanelLayout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(testTypeCategoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(testTypeNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(testTypeDurationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(60, 60, 60)
                .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(testTypeNameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(testTypeDurationDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(testTypeCategoryDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(testTypeDescriptionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(testTypeDescriptionScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 309, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, testTypeInfoPanelLayout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addComponent(testTypeTitleLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(132, 132, 132))
        );
        testTypeInfoPanelLayout.setVerticalGroup(
            testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(testTypeInfoPanelLayout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(testTypeTitleLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(testTypeNameLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(testTypeNameDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(testTypeDescriptionLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(testTypeInfoPanelLayout.createSequentialGroup()
                        .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(testTypeCategoryLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(testTypeCategoryDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(testTypeInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(testTypeDurationLabel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(testTypeDurationDisplay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(testTypeDescriptionScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        approvedLabRequestDetail.setLayout(new javax.swing.BoxLayout(approvedLabRequestDetail, javax.swing.BoxLayout.PAGE_AXIS));
        approvedLabRequestDetail.add(filler1);

        approvedLabRequestLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        approvedLabRequestLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        approvedLabRequestLabel.setText("Approved Lab Request");
        approvedLabRequestLabel.setAlignmentX(0.5F);
        approvedLabRequestDetail.add(approvedLabRequestLabel);
        approvedLabRequestDetail.add(filler2);

        labRequestIdDisplay.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        labRequestIdDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labRequestIdDisplay.setText("N/A");
        labRequestIdDisplay.setAlignmentX(0.5F);
        approvedLabRequestDetail.add(labRequestIdDisplay);
        approvedLabRequestDetail.add(filler3);

        markCompletedBtn.setText("Mark as Completed");
        markCompletedBtn.setAlignmentX(0.5F);
        approvedLabRequestDetail.add(markCompletedBtn);
        approvedLabRequestDetail.add(filler4);

        unassignLabRequestBtn.setText("Unassign");
        unassignLabRequestBtn.setAlignmentX(0.5F);
        approvedLabRequestDetail.add(unassignLabRequestBtn);
        approvedLabRequestDetail.add(filler5);

        javax.swing.GroupLayout labRequestInfoPanelContainerLayout = new javax.swing.GroupLayout(labRequestInfoPanelContainer);
        labRequestInfoPanelContainer.setLayout(labRequestInfoPanelContainerLayout);
        labRequestInfoPanelContainerLayout.setHorizontalGroup(
            labRequestInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestInfoPanelContainerLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(labRequestInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(labRequestListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(approvedLabRequestDetail, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(labRequestInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(testTypeInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(selectedLabRequestInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(189, Short.MAX_VALUE))
        );
        labRequestInfoPanelContainerLayout.setVerticalGroup(
            labRequestInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(labRequestInfoPanelContainerLayout.createSequentialGroup()
                .addGroup(labRequestInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(labRequestInfoPanelContainerLayout.createSequentialGroup()
                        .addComponent(selectedLabRequestInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(testTypeInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(labRequestInfoPanelContainerLayout.createSequentialGroup()
                        .addComponent(labRequestListContentPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(approvedLabRequestDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(154, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(labRequestRoomApprovalTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labRequestInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(labRequestRoomApprovalTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labRequestInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel approvedLabRequestDetail;
    private javax.swing.JLabel approvedLabRequestLabel;
    private javax.swing.JLabel doctorDisplay;
    private javax.swing.JLabel doctorLabel;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler2;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private javax.swing.Box.Filler filler5;
    private javax.swing.JPanel labRequesPanel;
    private javax.swing.JLabel labRequestIdDisplay;
    private javax.swing.JPanel labRequestInfoPanelContainer;
    private javax.swing.JPanel labRequestListContentPanel;
    private javax.swing.JScrollPane labRequestListScrollPane;
    private javax.swing.JTable labRequestListTable;
    private javax.swing.JLabel labRequestRoomApprovalTabDesc;
    private javax.swing.JLabel labRequestRoomApprovalTabHeading;
    private javax.swing.JPanel labRequestRoomApprovalTabTitlePanel;
    private javax.swing.JTextField labRequestSearchField;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton markCompletedBtn;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JLabel patientDisplay;
    private javax.swing.JLabel patientLabel;
    private javax.swing.JLabel priorityDisplay;
    private javax.swing.JLabel priorityLabel;
    private javax.swing.JTextArea reasonDisplay;
    private javax.swing.JLabel reasonLabel;
    private javax.swing.JScrollPane reasonScrollPane;
    private javax.swing.JLabel requestDateDisplay;
    private javax.swing.JLabel requestDateLabel;
    private javax.swing.JLabel requestSatusDisplay;
    private javax.swing.JLabel requestStatusLabel;
    private javax.swing.JPanel selectedLabRequestInfoPanel;
    private javax.swing.JLabel selectedLabRequestLabel;
    private javax.swing.JLabel testTypeCategoryDisplay;
    private javax.swing.JLabel testTypeCategoryLabel;
    private javax.swing.JTextArea testTypeDescriptionDisplay;
    private javax.swing.JLabel testTypeDescriptionLabel;
    private javax.swing.JScrollPane testTypeDescriptionScrollPane;
    private javax.swing.JLabel testTypeDurationDisplay;
    private javax.swing.JLabel testTypeDurationLabel;
    private javax.swing.JPanel testTypeInfoPanel;
    private javax.swing.JLabel testTypeNameDisplay;
    private javax.swing.JLabel testTypeNameLabel;
    private javax.swing.JLabel testTypeTitleLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton unassignLabRequestBtn;
    // End of variables declaration//GEN-END:variables
}
