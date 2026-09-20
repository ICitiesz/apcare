package com.islandstudio.apcare.presentation.view.doctor;

import java.awt.BorderLayout;

public class DigitalPrescriptionView extends javax.swing.JPanel
{
    public DigitalPrescriptionView()
    {
        initComponents();
        formBodyPanel.add(createInputRows("Patient ID", "Medical Record ID", "Medicine ID", "Dosage", "Frequency", "Duration"), BorderLayout.CENTER);
    }

    private javax.swing.JPanel createInputRows(String... fieldNames)
    {
        javax.swing.JPanel body = new javax.swing.JPanel(new java.awt.GridBagLayout()); java.awt.GridBagConstraints constraints = new java.awt.GridBagConstraints(); constraints.insets = new java.awt.Insets(8, 0, 8, 16); constraints.anchor = java.awt.GridBagConstraints.WEST;
        for (int index = 0; index < fieldNames.length; index++) { constraints.gridx = 0; constraints.gridy = index; constraints.weightx = 0; constraints.fill = java.awt.GridBagConstraints.NONE; body.add(new javax.swing.JLabel(fieldNames[index]), constraints); constraints.gridx = 1; constraints.weightx = 1; constraints.fill = java.awt.GridBagConstraints.HORIZONTAL; body.add(new javax.swing.JTextField(28), constraints); }
        return body;
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {
        titleLabel = new javax.swing.JLabel(); descriptionLabel = new javax.swing.JLabel(); formBodyPanel = new javax.swing.JPanel(); issueButton = new javax.swing.JButton(); dashboardButton = new javax.swing.JButton();
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); titleLabel.setText("Issue Digital Medication");
        descriptionLabel.setText("Prepare a digital prescription linked to a patient medical record.");
        formBodyPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Prescription Details")); formBodyPanel.setLayout(new BorderLayout());
        issueButton.setText("Issue Prescription");
        dashboardButton.setVisible(false);
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this); setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(40, 40, 40).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(titleLabel).addComponent(descriptionLabel).addComponent(formBodyPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addComponent(dashboardButton).addGap(18, 18, 18).addComponent(issueButton))).addContainerGap(100, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(35, 35, 35).addComponent(titleLabel).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(descriptionLabel).addGap(25, 25, 25).addComponent(formBodyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(20, 20, 20).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(dashboardButton).addComponent(issueButton)).addContainerGap(60, Short.MAX_VALUE)));
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboardButton; private javax.swing.JLabel descriptionLabel; private javax.swing.JPanel formBodyPanel; private javax.swing.JButton issueButton; private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
    private void dashboardButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
        // This subpanel does not control main-panel navigation.
    }
}
