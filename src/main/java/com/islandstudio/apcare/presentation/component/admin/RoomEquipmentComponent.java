/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.utils.DataUtil;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/**
 *
 * @author Aaron
 */
public class RoomEquipmentComponent extends javax.swing.JPanel implements ComponentConfiguration, ResettableComponent {
    private final MainPanel mainPanel;

    /**
     * Creates new form DoctorQualificationComponent
     */
    public RoomEquipmentComponent() {
        this.mainPanel = null;
        initComponents();
    }

    public RoomEquipmentComponent(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        equipmentitleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(15f));
        equipmentitleLabel.setForeground(ColorPalette.POWDER_SKY);

        addEquipmentBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        addEquipmentBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        addEquipmentBtn.setForeground(ColorPalette.POWDER_SKY);

        removeEquipmentBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        removeEquipmentBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        removeEquipmentBtn.setForeground(ColorPalette.POWDER_SKY);
        removeEquipmentBtn.setBackground(ColorPalette.BLOOD);

        equipmentField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Equipment");
        equipmentField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        equipmentField.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        equipmentField.setForeground(ColorPalette.POWDER_SKY);
        equipmentListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        equipmentList.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        equipmentList.setForeground(ColorPalette.POWDER_SKY);

        equipmentList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selectedValue = equipmentList.getSelectedValue();
                removeEquipmentBtn.setEnabled(selectedValue != null);
            }
        });

        equipmentList.setModel(new DefaultListModel<>());

        addEquipmentBtn.addActionListener(_ -> {
            String equipment = equipmentField.getText().trim();

            if (equipment.isEmpty())  return;

            Pattern dataDelimiterPattern = Pattern.compile(DataUtil.DATA_DELIMITER + "+");

            if (dataDelimiterPattern.matcher(equipment).find()) {
                JOptionPane.showMessageDialog(mainPanel, "Equipment name contains invalid character(s)", "Invalid Equipment Name", JOptionPane.ERROR_MESSAGE);
                return;
            }

            DefaultListModel<String> equipmentListModel = (DefaultListModel<String>) equipmentList.getModel();

            if (!equipmentListModel.contains(equipment)) {
                equipmentListModel.addElement(equipment);
                equipmentField.setText("");
            }
        });

        removeEquipmentBtn.addActionListener(e -> {
            String selectedValue = equipmentList.getSelectedValue();

            if (selectedValue == null) {
                return;
            }

            DefaultListModel<String> listModel = (DefaultListModel<String>) equipmentList.getModel();

            listModel.removeElement(selectedValue);
            removeEquipmentBtn.setEnabled(false);
        });
    }

    public void updateEquipmentList(List<String> equipments) {
        DefaultListModel<String> equipmentListModel = new DefaultListModel<>();
        equipmentListModel.addAll(equipments);

        equipmentList.setModel(equipmentListModel);
    }

    public List<String> getEquipmentList() {
        DefaultListModel<String> equipmentListModel = (DefaultListModel<String>) equipmentList.getModel();
        List<String> equipmentList = new ArrayList<>();

        for (int i = 0; i < equipmentListModel.size(); i++) {
            equipmentList.add(equipmentListModel.get(i));
        }

        return equipmentList;
    }

    @Override
    public void resetComponent() {
        equipmentField.setText("");
        DefaultListModel<String> equipmentListModel = (DefaultListModel<String>) equipmentList.getModel();
        equipmentListModel.clear();
        removeEquipmentBtn.setEnabled(false);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        equipmentListScrollPane = new javax.swing.JScrollPane();
        equipmentList = new javax.swing.JList<>();
        equipmentField = new javax.swing.JTextField();
        addEquipmentBtn = new javax.swing.JButton();
        removeEquipmentBtn = new javax.swing.JButton();
        equipmentitleLabel = new javax.swing.JLabel();

        equipmentList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        equipmentListScrollPane.setViewportView(equipmentList);

        equipmentField.setToolTipText("Search");

        addEquipmentBtn.setText("Add");

        removeEquipmentBtn.setText("Remove");
        removeEquipmentBtn.setEnabled(false);

        equipmentitleLabel.setText("Equipment");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(equipmentField, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE)
                            .addComponent(equipmentListScrollPane))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(addEquipmentBtn)
                            .addComponent(removeEquipmentBtn)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(174, 174, 174)
                        .addComponent(equipmentitleLabel)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(equipmentitleLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(equipmentField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addEquipmentBtn))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(removeEquipmentBtn)
                    .addComponent(equipmentListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addEquipmentBtn;
    private javax.swing.JTextField equipmentField;
    private javax.swing.JList<String> equipmentList;
    private javax.swing.JScrollPane equipmentListScrollPane;
    private javax.swing.JLabel equipmentitleLabel;
    private javax.swing.JButton removeEquipmentBtn;
    // End of variables declaration//GEN-END:variables
}
