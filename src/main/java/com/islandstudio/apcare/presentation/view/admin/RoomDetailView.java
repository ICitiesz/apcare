/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.LabRequestStatus;
import com.islandstudio.apcare.constant.RoomStatus;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.LabRequest;
import com.islandstudio.apcare.entity.domain.Room;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.RoomResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 *
 * @author Aaron
 */
public class RoomDetailView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private final RoomManagementView roomManagementView;

    private NavigationSectionComponent navigationSectionComponent;
    private LabRequest ongoingLabRequest;

    /**
     * Creates new form UserCreationView
     */
    public RoomDetailView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;
        this.roomManagementView = null;

        initComponents();
    }

    public RoomDetailView(MainPanel mainPanel, RoomManagementView roomManagementView, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = navSectionComponentHandler;
        this.roomManagementView = roomManagementView;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        roomInfoPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        onGoingLabRequestPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        roomInfoPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        onGoingLabRequestPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        roomDetailTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        roomDetailTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        roomDetailTabHeading.setForeground(ColorPalette.POWDER_SKY);
        roomDetailTabDesc.setForeground(ColorPalette.POWDER_SKY);

        roomTypeLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        roomTypeLabel.setForeground(ColorPalette.POWDER_SKY);
        roomTypeDisplay.setFont(FontManager.getGoogleSansMedium().deriveFont(20f));
        roomTypeDisplay.setForeground(ColorPalette.POWDER_SKY);

        onGoingLabRequestLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f).deriveFont(Font.BOLD));
        onGoingLabRequestLabel.setForeground(ColorPalette.POWDER_SKY);
        labRequestIdDisplay.setFont(FontManager.getGoogleSansMedium().deriveFont(20f));
        labRequestIdDisplay.setForeground(ColorPalette.POWDER_SKY);

        manageLabRequestBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        manageLabRequestBtn.setForeground(ColorPalette.POWDER_SKY);
        manageLabRequestBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        manageLabRequestBtn.setActionCommand(ActionCommand.RENDER_LAB_REQUEST_APPROVAL_VIEW);
        manageLabRequestBtn.addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), ActionCommand.RENDER_LAB_REQUEST_APPROVAL_VIEW)) return;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.LAB_REQUEST_APPROVAL_VIEW);
        });

        mainPanel.getContentDisplayComponent().registerNestedContentView(new LabRequestRoomApprovalView(mainPanel, this, navSectionComponentHandler), PanelView.LAB_REQUEST_APPROVAL_VIEW);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("Room Detail", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_DETAIL_VIEW);
                    return true;
                });

                loadRoomDetail();
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                roomEquipmentComponent.resetComponent();
            }
        });

        updateRoomBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                        roomStatusComboBoxFieldComponent
                },
                () -> JOptionPane.showMessageDialog(mainPanel, "Please review the room information.", "Incomplete Room Information", JOptionPane.ERROR_MESSAGE),
                () -> {
                    Room selectedRoom = roomManagementView.getSelectedRoom();

                    selectedRoom.setRoomStatus(RoomStatus.fromString(roomStatusComboBoxFieldComponent.getFieldValue()));

                    RoomResult.UpdateRoomResult result = AppContext.getContext().getRoomPersistenceHandler().updateRoom(selectedRoom);

                    switch (result) {
                        case RoomResult.UpdateRoomResult.Success(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Room detail updated successfully.", "Update Room Detail", JOptionPane.INFORMATION_MESSAGE);
                            mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_MANAGEMENT_VIEW);
                        }

                        case RoomResult.UpdateRoomResult.RoomNotFound(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Room not found. Please try again.", "Update Room Detail", JOptionPane.ERROR_MESSAGE);
                        }

                        case RoomResult.UpdateRoomResult.Error(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Failed to update room detail.", "Update Room Detail", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
        );
    }

    public RoomManagementView getRoomManagementView() {
        return roomManagementView;
    }

    public LabRequest getOngoingLabRequest() {
        return ongoingLabRequest;
    }

    public void setOngoingLabRequest(LabRequest ongoingLabRequest) {
        this.ongoingLabRequest = ongoingLabRequest;
    }

    private void loadRoomDetail() {
        Room selectedRoom = roomManagementView.getSelectedRoom();

        roomTypeDisplay.setText(selectedRoom.getRoomType());
        roomStatusComboBoxFieldComponent.setFieldValue(selectedRoom.getRoomStatus().toString());
        roomEquipmentComponent.updateEquipmentList(selectedRoom.getEquipments());

        LabRequest ongoingLabRequest = AppContext.getContext().getLabRequestPersistenceHandler()
                .getByRoomIdAndStatus(selectedRoom.getRoomId(), LabRequestStatus.APPROVED.toString());

        setOngoingLabRequest(ongoingLabRequest);

        if (ongoingLabRequest == null) {
            setOngoingLabRequest(null);
            labRequestIdDisplay.setText("N/A");
            return;
        }

        labRequestIdDisplay.setText(ongoingLabRequest.getRequestId());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roomDetailTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        roomDetailTabHeading = new javax.swing.JLabel();
        roomDetailTabDesc = new javax.swing.JLabel();
        roomInfoPanelContainer = new javax.swing.JPanel();
        roomEquipmentComponent = new com.islandstudio.apcare.presentation.component.admin.RoomEquipmentComponent(mainPanel);
        roomInfoPanel = new javax.swing.JPanel();
        roomTypeLabel = new javax.swing.JLabel();
        roomStatusComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.admin.RoomStatusComboBoxFieldComponent();
        updateRoomBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_ROOM);
        roomTypeDisplay = new javax.swing.JLabel();
        onGoingLabRequestPanel = new javax.swing.JPanel();
        onGoingLabRequestLabel = new javax.swing.JLabel();
        manageLabRequestBtn = new javax.swing.JButton();
        labRequestIdDisplay = new javax.swing.JLabel();

        roomDetailTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        roomDetailTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        roomDetailTabHeading.setText("Room Detail");

        roomDetailTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        roomDetailTabDesc.setText("Manage room status and equipments");

        javax.swing.GroupLayout roomDetailTabTitlePanelLayout = new javax.swing.GroupLayout(roomDetailTabTitlePanel);
        roomDetailTabTitlePanel.setLayout(roomDetailTabTitlePanelLayout);
        roomDetailTabTitlePanelLayout.setHorizontalGroup(
            roomDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomDetailTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roomDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roomDetailTabDesc)
                    .addComponent(roomDetailTabHeading))
                .addContainerGap(593, Short.MAX_VALUE))
            .addGroup(roomDetailTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        roomDetailTabTitlePanelLayout.setVerticalGroup(
            roomDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomDetailTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomDetailTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomDetailTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        roomInfoPanelContainer.setOpaque(false);

        roomTypeLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        roomTypeLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        roomTypeLabel.setText("Room Type");
        roomTypeLabel.setAlignmentX(0.5F);

        updateRoomBtn.setText("Update Room");
        updateRoomBtn.setAlignmentX(0.5F);

        roomTypeDisplay.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        roomTypeDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        roomTypeDisplay.setText("N/A");
        roomTypeDisplay.setAlignmentX(0.5F);

        javax.swing.GroupLayout roomInfoPanelLayout = new javax.swing.GroupLayout(roomInfoPanel);
        roomInfoPanel.setLayout(roomInfoPanelLayout);
        roomInfoPanelLayout.setHorizontalGroup(
            roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelLayout.createSequentialGroup()
                .addGap(116, 116, 116)
                .addGroup(roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(roomTypeLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(updateRoomBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roomStatusComboBoxFieldComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roomTypeDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(104, 104, 104))
        );
        roomInfoPanelLayout.setVerticalGroup(
            roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(roomTypeLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roomTypeDisplay)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roomStatusComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(updateRoomBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        onGoingLabRequestLabel.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        onGoingLabRequestLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        onGoingLabRequestLabel.setText("On-going Lab Request");
        onGoingLabRequestLabel.setAlignmentX(0.5F);

        manageLabRequestBtn.setText("Manage Lab Request");
        manageLabRequestBtn.setToolTipText("");
        manageLabRequestBtn.setMaximumSize(new java.awt.Dimension(200, 50));
        manageLabRequestBtn.setMinimumSize(new java.awt.Dimension(200, 50));
        manageLabRequestBtn.setPreferredSize(new java.awt.Dimension(200, 50));

        labRequestIdDisplay.setFont(new java.awt.Font("Segoe UI", 0, 20)); // NOI18N
        labRequestIdDisplay.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labRequestIdDisplay.setText("N/A");
        labRequestIdDisplay.setAlignmentX(0.5F);

        javax.swing.GroupLayout onGoingLabRequestPanelLayout = new javax.swing.GroupLayout(onGoingLabRequestPanel);
        onGoingLabRequestPanel.setLayout(onGoingLabRequestPanelLayout);
        onGoingLabRequestPanelLayout.setHorizontalGroup(
            onGoingLabRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(onGoingLabRequestPanelLayout.createSequentialGroup()
                .addGap(74, 74, 74)
                .addGroup(onGoingLabRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, onGoingLabRequestPanelLayout.createSequentialGroup()
                        .addGroup(onGoingLabRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(onGoingLabRequestLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labRequestIdDisplay, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(63, 63, 63))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, onGoingLabRequestPanelLayout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addComponent(manageLabRequestBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(94, 94, 94))))
        );
        onGoingLabRequestPanelLayout.setVerticalGroup(
            onGoingLabRequestPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(onGoingLabRequestPanelLayout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(onGoingLabRequestLabel)
                .addGap(18, 18, 18)
                .addComponent(labRequestIdDisplay)
                .addGap(18, 18, 18)
                .addComponent(manageLabRequestBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(23, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout roomInfoPanelContainerLayout = new javax.swing.GroupLayout(roomInfoPanelContainer);
        roomInfoPanelContainer.setLayout(roomInfoPanelContainerLayout);
        roomInfoPanelContainerLayout.setHorizontalGroup(
            roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelContainerLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(onGoingLabRequestPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roomInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(40, 40, 40)
                .addComponent(roomEquipmentComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(46, Short.MAX_VALUE))
        );
        roomInfoPanelContainerLayout.setVerticalGroup(
            roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelContainerLayout.createSequentialGroup()
                .addGroup(roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(roomInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roomEquipmentComponent, javax.swing.GroupLayout.DEFAULT_SIZE, 225, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(onGoingLabRequestPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roomDetailTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(roomInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(roomDetailTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roomInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel labRequestIdDisplay;
    private javax.swing.JButton manageLabRequestBtn;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JLabel onGoingLabRequestLabel;
    private javax.swing.JPanel onGoingLabRequestPanel;
    private javax.swing.JLabel roomDetailTabDesc;
    private javax.swing.JLabel roomDetailTabHeading;
    private javax.swing.JPanel roomDetailTabTitlePanel;
    private com.islandstudio.apcare.presentation.component.admin.RoomEquipmentComponent roomEquipmentComponent;
    private javax.swing.JPanel roomInfoPanel;
    private javax.swing.JPanel roomInfoPanelContainer;
    private com.islandstudio.apcare.presentation.component.admin.RoomStatusComboBoxFieldComponent roomStatusComboBoxFieldComponent;
    private javax.swing.JLabel roomTypeDisplay;
    private javax.swing.JLabel roomTypeLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updateRoomBtn;
    // End of variables declaration//GEN-END:variables
}
