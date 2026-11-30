/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.RoomStatus;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.RoomResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.ArrayList;

/**
 *
 * @author Aaron
 */
public class RoomCreationView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserCreationView
     */
    public RoomCreationView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
    }

    public RoomCreationView(MainPanel mainPanel, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        roomCreationTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        roomCreationTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        roomCreationTabHeading.setForeground(ColorPalette.POWDER_SKY);
        roomCreationTabDesc.setForeground(ColorPalette.POWDER_SKY);

        roomInfoPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        roomInfoPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("Add Room", () -> true);
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                roomStatusComboBoxFieldComponent.resetComponent();
                roomTypeComboBoxFieldComponent.resetComponent();
                roomEquipmentComponent.resetComponent();
            }
        });

        addRoomBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                        roomTypeComboBoxFieldComponent,
                        roomStatusComboBoxFieldComponent,
                },
                () -> JOptionPane.showMessageDialog(mainPanel, "Please review the room information.", "Incomplete Room Information", JOptionPane.ERROR_MESSAGE),
                () -> {
                    String roomType = roomTypeComboBoxFieldComponent.getFieldValue();
                    RoomStatus roomStatus = RoomStatus.fromString(roomStatusComboBoxFieldComponent.getFieldValue());
                    ArrayList<String> equipments = new ArrayList<>(roomEquipmentComponent.getEquipmentList());

                    RoomResult.CreateRoomResult result = AppContext.getContext().getRoomPersistenceHandler().createRoom(roomType, roomStatus, equipments);

                    switch (result) {
                        case RoomResult.CreateRoomResult.Success(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Room added successfully.", "Add Room Success", JOptionPane.INFORMATION_MESSAGE);

                            mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_MANAGEMENT_VIEW);
                        }

                        case RoomResult.CreateRoomResult.RoomAlreadyExists() -> {
                            JOptionPane.showMessageDialog(mainPanel, "Room already exists.", "Add Room Failed", JOptionPane.ERROR_MESSAGE);
                        }

                        case RoomResult.CreateRoomResult.Error(String message) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Error occurred while adding room", "Add Room Failed", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
        );
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roomCreationTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        roomCreationTabHeading = new javax.swing.JLabel();
        roomCreationTabDesc = new javax.swing.JLabel();
        roomInfoPanelContainer = new javax.swing.JPanel();
        roomEquipmentComponent = new com.islandstudio.apcare.presentation.component.admin.RoomEquipmentComponent(mainPanel);
        roomInfoPanel = new javax.swing.JPanel();
        addRoomBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.ADD_ROOM);
        roomTypeComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.admin.RoomTypeComboBoxFieldComponent();
        roomStatusComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.admin.RoomStatusComboBoxFieldComponent();

        roomCreationTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        roomCreationTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        roomCreationTabHeading.setText("Add Room");

        roomCreationTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        roomCreationTabDesc.setText("Add room to the hospital");

        javax.swing.GroupLayout roomCreationTabTitlePanelLayout = new javax.swing.GroupLayout(roomCreationTabTitlePanel);
        roomCreationTabTitlePanel.setLayout(roomCreationTabTitlePanelLayout);
        roomCreationTabTitlePanelLayout.setHorizontalGroup(
            roomCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomCreationTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roomCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roomCreationTabDesc)
                    .addComponent(roomCreationTabHeading))
                .addContainerGap(857, Short.MAX_VALUE))
            .addGroup(roomCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        roomCreationTabTitlePanelLayout.setVerticalGroup(
            roomCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomCreationTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomCreationTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        roomInfoPanelContainer.setOpaque(false);

        addRoomBtn.setText("Add Room");

        javax.swing.GroupLayout roomInfoPanelLayout = new javax.swing.GroupLayout(roomInfoPanel);
        roomInfoPanel.setLayout(roomInfoPanelLayout);
        roomInfoPanelLayout.setHorizontalGroup(
            roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roomInfoPanelLayout.createSequentialGroup()
                .addGroup(roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(roomInfoPanelLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(addRoomBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(roomInfoPanelLayout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(roomTypeComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 52, Short.MAX_VALUE)
                        .addComponent(roomStatusComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
        );
        roomInfoPanelLayout.setVerticalGroup(
            roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roomInfoPanelLayout.createSequentialGroup()
                .addGap(38, 38, 38)
                .addGroup(roomInfoPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roomTypeComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roomStatusComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(addRoomBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34))
        );

        javax.swing.GroupLayout roomInfoPanelContainerLayout = new javax.swing.GroupLayout(roomInfoPanelContainer);
        roomInfoPanelContainer.setLayout(roomInfoPanelContainerLayout);
        roomInfoPanelContainerLayout.setHorizontalGroup(
            roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelContainerLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(roomInfoPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(90, 90, 90)
                .addComponent(roomEquipmentComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        roomInfoPanelContainerLayout.setVerticalGroup(
            roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomInfoPanelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(roomInfoPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(roomEquipmentComponent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(roomInfoPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(409, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roomCreationTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(roomInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(roomCreationTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(roomInfoPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton addRoomBtn;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JLabel roomCreationTabDesc;
    private javax.swing.JLabel roomCreationTabHeading;
    private javax.swing.JPanel roomCreationTabTitlePanel;
    private com.islandstudio.apcare.presentation.component.admin.RoomEquipmentComponent roomEquipmentComponent;
    private javax.swing.JPanel roomInfoPanel;
    private javax.swing.JPanel roomInfoPanelContainer;
    private com.islandstudio.apcare.presentation.component.admin.RoomStatusComboBoxFieldComponent roomStatusComboBoxFieldComponent;
    private com.islandstudio.apcare.presentation.component.admin.RoomTypeComboBoxFieldComponent roomTypeComboBoxFieldComponent;
    // End of variables declaration//GEN-END:variables
}
