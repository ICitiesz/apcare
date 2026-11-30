/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.regex.Pattern;

/**
 *
 * @author Aaron
 */
public class DoctorQualificationComponent extends javax.swing.JPanel implements ComponentConfiguration {
    private final DoctorInformationComponent doctorInformationComponent;

    /**
     * Creates new form DoctorQualificationComponent
     */
    public DoctorQualificationComponent() {
        this.doctorInformationComponent = null;
        initComponents();
    }

    public DoctorQualificationComponent(DoctorInformationComponent doctorInformationComponent) {
        this.doctorInformationComponent = doctorInformationComponent;
        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        qualificationTitleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(15f));
        qualificationTitleLabel.setForeground(ColorPalette.POWDER_SKY);

        addQualificationBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        addQualificationBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        addQualificationBtn.setForeground(ColorPalette.POWDER_SKY);

        removeQualificationBtn.setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        removeQualificationBtn.setBackground(ColorPalette.DARKER_VIVID_AZURE);
        removeQualificationBtn.setForeground(ColorPalette.POWDER_SKY);

        qualificationField.putClientProperty(FlatClientProperties.PLACEHOLDER_TEXT, "Qualification");
        qualificationField.putClientProperty(FlatClientProperties.STYLE, "arc: 15;");
        qualificationField.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        qualificationField.setForeground(ColorPalette.POWDER_SKY);
        qualificationListScrollPane.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        qualificationList.setFont(FontManager.getGoogleSansRegular().deriveFont(14f).deriveFont(Font.BOLD));
        qualificationList.setForeground(ColorPalette.POWDER_SKY);
        removeQualificationBtn.setBackground(ColorPalette.BLOOD);

        qualificationList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                String selectedValue = qualificationList.getSelectedValue();
                removeQualificationBtn.setEnabled(selectedValue != null);
            }
        });

        qualificationList.setModel(new DefaultListModel<>());

        addQualificationBtn.addActionListener(e -> {
            String qualification = qualificationField.getText().trim();

            if (qualification.isEmpty()) {
                return;
            }

            Pattern dataDelimiterPattern = Pattern.compile(DataUtil.DATA_DELIMITER + "+");

            if (dataDelimiterPattern.matcher(qualification).find()) {
                JOptionPane.showMessageDialog(doctorInformationComponent, "Qualification contains invalid character(s)", "Invalid Qualification", JOptionPane.ERROR_MESSAGE);
                return;
            }

            DefaultListModel<String> qualificationListModel = (DefaultListModel<String>) qualificationList.getModel();

            if (!qualificationListModel.contains(qualification)) {
                qualificationListModel.addElement(qualification);
                qualificationField.setText("");
            }
        });

        removeQualificationBtn.addActionListener(e -> {
            String selectedValue = qualificationList.getSelectedValue();

            if (selectedValue == null) {
                return;
            }

            DefaultListModel<String> listModel = (DefaultListModel<String>) qualificationList.getModel();

            listModel.removeElement(selectedValue);
            removeQualificationBtn.setEnabled(false);
        });
    }

    public void updateQualificationList(String[] qualifications) {
        DefaultListModel<String> qualificationListModel = new DefaultListModel<>();
        qualificationListModel.addAll(Arrays.stream(qualifications).toList());

        qualificationList.setModel(qualificationListModel);
    }

    public String getQualificationInString() {
        DefaultListModel<String> qualificationListModel = (DefaultListModel<String>) qualificationList.getModel();
        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i < qualificationListModel.size(); i++) {
            stringBuilder.append(qualificationListModel.get(i));

            if (i < qualificationListModel.size() - 1) {
                stringBuilder.append("/");
            }
        }

        return stringBuilder.toString();
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        qualificationListScrollPane = new javax.swing.JScrollPane();
        qualificationList = new javax.swing.JList<>();
        qualificationField = new javax.swing.JTextField();
        addQualificationBtn = new javax.swing.JButton();
        removeQualificationBtn = new javax.swing.JButton();
        qualificationTitleLabel = new javax.swing.JLabel();

        qualificationList.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        qualificationListScrollPane.setViewportView(qualificationList);

        qualificationField.setToolTipText("Search");

        addQualificationBtn.setText("Add");

        removeQualificationBtn.setText("Remove");
        removeQualificationBtn.setEnabled(false);

        qualificationTitleLabel.setText("Qualification");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(qualificationField, javax.swing.GroupLayout.DEFAULT_SIZE, 277, Short.MAX_VALUE)
                            .addComponent(qualificationListScrollPane))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(addQualificationBtn)
                            .addComponent(removeQualificationBtn)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(174, 174, 174)
                        .addComponent(qualificationTitleLabel)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(qualificationTitleLabel)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(qualificationField, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(addQualificationBtn))
                .addGap(19, 19, 19)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(removeQualificationBtn)
                    .addComponent(qualificationListScrollPane, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton addQualificationBtn;
    private javax.swing.JTextField qualificationField;
    private javax.swing.JList<String> qualificationList;
    private javax.swing.JScrollPane qualificationListScrollPane;
    private javax.swing.JLabel qualificationTitleLabel;
    private javax.swing.JButton removeQualificationBtn;
    // End of variables declaration//GEN-END:variables
}
