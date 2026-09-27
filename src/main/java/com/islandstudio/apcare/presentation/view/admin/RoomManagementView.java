/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Room;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.Vector;

/**
 *
 * @author Aaron
 */
public class RoomManagementView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;
    private NavigationSectionComponent navigationSectionComponent;
    private Room selectedRoom;

    /**
     * Creates new form UserAccountManagementView
     */
    public RoomManagementView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
        configureCustomComponent();
    }

    public RoomManagementView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = new NavigationSectionComponent.Handler("Rooms", () -> {
            int value = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to leave this page? Unsaved changes will be lost.", "Back to Room Management", JOptionPane.YES_NO_OPTION);

            if (value != JOptionPane.YES_OPTION) return false;

            mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_MANAGEMENT_VIEW);
            return true;
        });

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                updateRoomListTable(null);

                selectedRoom = null;
                roomSearchField.setText(null);
            }
        });

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();
        navSectionDisplayPanel.add(navigationSectionComponent);

        roomSearchField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Search Room");
        roomSearchField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        roomSearchField.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        roomSearchField.setForeground(ColorPalette.POWDER_SKY);
        roomAddBtn.setForeground(ColorPalette.POWDER_SKY);
        roomAddBtn.setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        roomAddBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        roomTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        roomTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        roomTabHeading.setForeground(ColorPalette.POWDER_SKY);
        roomTabDesc.setForeground(ColorPalette.POWDER_SKY);
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        roomListContentPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        roomListContentPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        configureRoomListTable();

        mainPanel.getContentDisplayComponent().registerNestedContentView(new RoomDetailView(mainPanel, this, navSectionComponentHandler), PanelView.ROOM_DETAIL_VIEW);
        mainPanel.getContentDisplayComponent().registerNestedContentView(new RoomCreationView(mainPanel, navSectionComponentHandler), PanelView.ROOM_CREATION_VIEW);

        roomAddBtn.addActionListener(_ -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_CREATION_VIEW));

        roomListTable.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getButton() != MouseEvent.BUTTON1) return;

                if (e.getClickCount() != 2) return;

                int selectedRow = roomListTable.getSelectedRow();

                if (selectedRow == -1) return;

                String selectedRoomId = (String) roomListTable.getValueAt(selectedRow, 0);

                selectedRoom = AppContext.getContext().getRoomPersistenceHandler().getById(selectedRoomId);

                if (selectedRoom == null) {
                    JOptionPane.showMessageDialog(RoomManagementView.this, "Selected room not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                mainPanel.getContentDisplayComponent().switchContentView(PanelView.ROOM_DETAIL_VIEW);
            }
        });

        roomSearchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                updateRoomListTable(roomSearchField.getText());
            }
        });
    }

    public Room getSelectedRoom() {
        return selectedRoom;
    }

    private void configureRoomListTable() {
        Dimension tableHeaderPrefSize = roomListTable.getTableHeader().getPreferredSize();

        tableHeaderPrefSize.height = 35;

        roomListTable.setFont(FontManager.getGoogleSansMedium().deriveFont(14f));
        roomListTable.setForeground(ColorPalette.POWDER_SKY);
        roomListTable.getTableHeader().setPreferredSize(tableHeaderPrefSize);
        roomListTable.getTableHeader().setFont(FontManager.getGoogleSansSemiBold().deriveFont(16f));
        roomListTable.getTableHeader().setForeground(ColorPalette.POWDER_SKY);
        roomListTable.putClientProperty(FlatClientProperties.STYLE, "selectionArc: 20;");
        roomListTable.putClientProperty(FlatClientProperties.STYLE, "selectionBackground: #1B2565;");
        roomListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
    }

    private void updateRoomListTable(String searchQuery) {
        if (roomListTable.getModel() instanceof DefaultTableModel defaultTableModel) {
            defaultTableModel.setRowCount(0);

            List<Room> allRooms = AppContext.getContext().getRoomPersistenceHandler().getAll();

            if (searchQuery != null && !searchQuery.isBlank()) {
                allRooms = allRooms.stream()
                        .filter(room -> room.getRoomType().toLowerCase().contains(searchQuery.toLowerCase()) ||
                                (room.getRoomStatus().toString().toLowerCase().contains(searchQuery.toLowerCase())) ||
                                room.getEquipments().stream().anyMatch(equipment -> equipment.toLowerCase().contains(searchQuery.toLowerCase()))
                        )
                        .toList();
            }

            Vector<?>[] rows = allRooms.stream()
                    .map(room -> {
                        Vector<Object> vector = new Vector<>();

                        vector.add(room.getRoomId());
                        vector.add(room.getRoomType());
                        vector.add(room.getRoomStatus().toString());
                        vector.add(String.join(", ", room.getEquipments()));

                        return vector;
                    }).toList().toArray(new Vector[0]);

            for (Vector<?> row : rows) {
                defaultTableModel.addRow(row);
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

        roomTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        roomTabHeading = new javax.swing.JLabel();
        roomTabDesc = new javax.swing.JLabel();
        roomListContentPanel = new javax.swing.JPanel();
        searchRoomPanel = new javax.swing.JPanel();
        roomSearchField = new javax.swing.JTextField();
        roomAddBtn = new javax.swing.JButton();
        roomListScrollPane = new javax.swing.JScrollPane();
        roomListTable = new javax.swing.JTable();

        roomTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        roomTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        roomTabHeading.setText("Rooms");

        roomTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        roomTabDesc.setText("Manage rooms");

        javax.swing.GroupLayout roomTabTitlePanelLayout = new javax.swing.GroupLayout(roomTabTitlePanel);
        roomTabTitlePanel.setLayout(roomTabTitlePanelLayout);
        roomTabTitlePanelLayout.setHorizontalGroup(
            roomTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(roomTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(roomTabDesc)
                    .addComponent(roomTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(roomTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        roomTabTitlePanelLayout.setVerticalGroup(
            roomTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        searchRoomPanel.setOpaque(false);

        roomSearchField.setToolTipText("Search");

        roomAddBtn.setText("Add Room");
        roomAddBtn.setIconTextGap(8);
        roomAddBtn.setMaximumSize(new java.awt.Dimension(150, 35));
        roomAddBtn.setMinimumSize(new java.awt.Dimension(150, 35));
        roomAddBtn.setPreferredSize(new java.awt.Dimension(150, 35));

        javax.swing.GroupLayout searchRoomPanelLayout = new javax.swing.GroupLayout(searchRoomPanel);
        searchRoomPanel.setLayout(searchRoomPanelLayout);
        searchRoomPanelLayout.setHorizontalGroup(
            searchRoomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchRoomPanelLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(roomSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 277, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(roomAddBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        searchRoomPanelLayout.setVerticalGroup(
            searchRoomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(searchRoomPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(searchRoomPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(roomSearchField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(roomAddBtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        roomListTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Room Type", "Room Status"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        roomListTable.setRowHeight(50);
        roomListTable.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        roomListScrollPane.setViewportView(roomListTable);
        roomListTable.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout roomListContentPanelLayout = new javax.swing.GroupLayout(roomListContentPanel);
        roomListContentPanel.setLayout(roomListContentPanelLayout);
        roomListContentPanelLayout.setHorizontalGroup(
            roomListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchRoomPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roomListContentPanelLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(roomListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 795, Short.MAX_VALUE)
                .addGap(17, 17, 17))
        );
        roomListContentPanelLayout.setVerticalGroup(
            roomListContentPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roomListContentPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(searchRoomPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(roomListScrollPane, javax.swing.GroupLayout.DEFAULT_SIZE, 520, Short.MAX_VALUE)
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roomTabTitlePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(roomListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(roomTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(roomListContentPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(14, 14, 14))
        );
    }// </editor-fold>//GEN-END:initComponents




    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JButton roomAddBtn;
    private javax.swing.JPanel roomListContentPanel;
    private javax.swing.JScrollPane roomListScrollPane;
    private javax.swing.JTable roomListTable;
    private javax.swing.JTextField roomSearchField;
    private javax.swing.JLabel roomTabDesc;
    private javax.swing.JLabel roomTabHeading;
    private javax.swing.JPanel roomTabTitlePanel;
    private javax.swing.JPanel searchRoomPanel;
    // End of variables declaration//GEN-END:variables
}
