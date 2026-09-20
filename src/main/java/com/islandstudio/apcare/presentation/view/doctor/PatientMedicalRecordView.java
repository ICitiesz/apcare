package com.islandstudio.apcare.presentation.view.doctor;

public class PatientMedicalRecordView extends javax.swing.JPanel
{
    public PatientMedicalRecordView()
    {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents()
    {
        titleLabel = new javax.swing.JLabel(); descriptionLabel = new javax.swing.JLabel(); formBodyPanel = new javax.swing.JPanel(); dashboardButton = new javax.swing.JButton(); searchButton = new javax.swing.JButton();
        titleLabel.setFont(new java.awt.Font("Segoe UI", 1, 28)); titleLabel.setText("Check Patient Medical Records");
        descriptionLabel.setText("Search and review the medical records for your patients.");
        formBodyPanel.setBorder(javax.swing.BorderFactory.createTitledBorder("Search Criteria")); dashboardButton.setVisible(false); searchButton.setText("Search Records");
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this); setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addGap(40).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(titleLabel).addComponent(descriptionLabel).addComponent(formBodyPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 600, Short.MAX_VALUE).addGroup(layout.createSequentialGroup().addComponent(dashboardButton).addGap(18).addComponent(searchButton))).addContainerGap(100, Short.MAX_VALUE)));
        layout.setVerticalGroup(layout.createSequentialGroup().addGap(35).addComponent(titleLabel).addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED).addComponent(descriptionLabel).addGap(25).addComponent(formBodyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(20).addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE).addComponent(dashboardButton).addComponent(searchButton)).addContainerGap(180, Short.MAX_VALUE));
    }// </editor-fold>//GEN-END:initComponents
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton dashboardButton; private javax.swing.JLabel descriptionLabel; private javax.swing.JPanel formBodyPanel; private javax.swing.JButton searchButton; private javax.swing.JLabel titleLabel;
    // End of variables declaration//GEN-END:variables
    private void dashboardButtonActionPerformed(java.awt.event.ActionEvent evt)
    {
    }
}
