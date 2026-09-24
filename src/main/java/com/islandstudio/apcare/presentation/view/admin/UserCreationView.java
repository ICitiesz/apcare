/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.Doctor;
import com.islandstudio.apcare.entity.domain.MedicalManager;
import com.islandstudio.apcare.entity.domain.Patient;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.navigation.NavigationSectionComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.UserResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

/**
 *
 * @author Aaron
 */
public class UserCreationView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserCreationView
     */
    public UserCreationView() {
        this.mainPanel = null;
        this.navSectionComponentHandler = null;

        initComponents();
    }

    public UserCreationView(MainPanel mainPanel, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        confirmPasswordFieldComponent.setPasswordFieldComponent(passwordFieldComponent);
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);
        emailFieldComponent.setRoleComboBoxFieldComponent(roleComboBoxFieldComponent);

        userCreationTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        userCreationTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        userCreationTabHeading.setForeground(ColorPalette.POWDER_SKY);
        userCreationTabDesc.setForeground(ColorPalette.POWDER_SKY);

        userInformationPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        userInformationPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentHidden(ComponentEvent e) {
                fullNameFieldComponent.resetComponent();
                nationalIdFieldComponent.resetComponent();
                passwordFieldComponent.resetComponent();
                confirmPasswordFieldComponent.resetComponent();
                genderComboBoxFieldComponent.resetComponent();
                contactNumberFieldComponent.resetComponent();
                emailFieldComponent.resetComponent();
                roleComboBoxFieldComponent.resetComponent();
                isActiveCheckbox.setSelected(false);
            }
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("Add User", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                    return true;
                });
            }
        });

        addUserButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {
                fullNameFieldComponent,
                nationalIdFieldComponent,
                passwordFieldComponent,
                confirmPasswordFieldComponent,
                genderComboBoxFieldComponent,
                contactNumberFieldComponent,
                emailFieldComponent,
                roleComboBoxFieldComponent
        }, () -> JOptionPane.showMessageDialog(mainPanel, "Please review the user information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
        , () -> {
            String fullName = fullNameFieldComponent.getFieldValue();
            String nationalId = nationalIdFieldComponent.getFieldValue();
            String password = passwordFieldComponent.getFieldValue();
            String gender = genderComboBoxFieldComponent.getFieldValue();
            String contactNumber = contactNumberFieldComponent.getFieldValue();
            String email = emailFieldComponent.getFieldValue();
            String role = roleComboBoxFieldComponent.getFieldValue();
            boolean isActive = isActiveCheckbox.isSelected();

            UserResult.CreateUserResult result = AppContext.getContext().getUserPersistenceHandler().createUser(
                    fullName,
                    nationalId,
                    Gender.valueOf(gender.replace(' ', '_').toUpperCase()),
                    contactNumber,
                    email,
                    password,
                    Role.valueOf(role.replace(' ', '_').toUpperCase()),
                    isActive
            );

            switch (result) {
                case UserResult.CreateUserResult.Success(User user) -> {
                    switch (user.getRole()) {
                        case ADMIN -> {
                            JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Admin created successfully!", "User Creation Success", JOptionPane.INFORMATION_MESSAGE);
                            mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                        }

                        case MEDICAL_MANAGER -> {
                            MedicalManager medicalManager = AppContext.getContext().getMedicalManagerPersistenceHandler().createMedicalManager(user.getUserId());

                            if (medicalManager != null) {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Medical Manager created successfully!", "User Creation Success", JOptionPane.INFORMATION_MESSAGE);
                                mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                            } else {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Error while creating Medical Manager!", "User Creation Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        case DOCTOR -> {
                            Doctor doctor = AppContext.getContext().getDoctorPersistenceHandler().createDoctor(
                                    user.getUserId(),
                                    null,
                                    0.0,
                                    null
                            );

                            if (doctor != null) {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Doctor created successfully!", "User Creation Success", JOptionPane.INFORMATION_MESSAGE);
                                mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                            } else {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Error while creating Doctor!", "User Creation Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }

                        case PATIENT -> {
                            Patient patient = AppContext.getContext().getPatientPersistenceHandler().createPatient(user.getUserId(), null);

                            if (patient != null) {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Patient created successfully!", "User Creation Success", JOptionPane.INFORMATION_MESSAGE);
                                mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                            } else {
                                JOptionPane.showMessageDialog(mainPanel.getMainFrame(), "Error while creating Patient!", "User Creation Error", JOptionPane.ERROR_MESSAGE);
                            }
                        }
                    }
                }

                case UserResult.CreateUserResult.UserAlreadyExistByEmail(String message) -> JOptionPane.showMessageDialog(mainPanel.getMainFrame(), message, "User Already Exists", JOptionPane.ERROR_MESSAGE);

                case UserResult.CreateUserResult.UserAlreadyExistByNationalId(String message) -> JOptionPane.showMessageDialog(mainPanel.getMainFrame(), message, "User Already Exists", JOptionPane.ERROR_MESSAGE);

                case UserResult.CreateUserResult.Error(String errorMessage) -> JOptionPane.showMessageDialog(mainPanel.getMainFrame(), errorMessage, "Error while creating user", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        userCreationTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        userCreationTabHeading = new javax.swing.JLabel();
        userCreationTabDesc = new javax.swing.JLabel();
        userInformationPanelContainer = new javax.swing.JPanel();
        userInformationPanel = new javax.swing.JPanel();
        fullNameFieldComponent = new com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent(400, 40);
        nationalIdFieldComponent = new com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent(400, 40);
        genderComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent(400, 40);
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent(400, 40);
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent(400, 40);
        contactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent(400, 40, true);
        emailFieldComponent = new com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent(400, 40);
        roleComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.RoleComboBoxFieldComponent(400, 40);
        jPanel1 = new javax.swing.JPanel();
        isActiveCheckbox = new javax.swing.JCheckBox();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 15), new java.awt.Dimension(0, 15), new java.awt.Dimension(32767, 15));
        addUserButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.ADD_USER);

        userCreationTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userCreationTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userCreationTabHeading.setText("Add User");

        userCreationTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userCreationTabDesc.setText("Add new user to the system");

        javax.swing.GroupLayout userCreationTabTitlePanelLayout = new javax.swing.GroupLayout(userCreationTabTitlePanel);
        userCreationTabTitlePanel.setLayout(userCreationTabTitlePanelLayout);
        userCreationTabTitlePanelLayout.setHorizontalGroup(
            userCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userCreationTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(userCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userCreationTabDesc)
                    .addComponent(userCreationTabHeading))
                .addContainerGap(742, Short.MAX_VALUE))
            .addGroup(userCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        userCreationTabTitlePanelLayout.setVerticalGroup(
            userCreationTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userCreationTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userCreationTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userCreationTabDesc)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        userInformationPanelContainer.setOpaque(false);

        fullNameFieldComponent.setMaximumSize(new java.awt.Dimension(300, 40));
        fullNameFieldComponent.setMinimumSize(new java.awt.Dimension(300, 40));
        fullNameFieldComponent.setPreferredSize(new java.awt.Dimension(300, 42));

        passwordFieldComponent.setMaximumSize(new java.awt.Dimension(300, 40));
        passwordFieldComponent.setMinimumSize(new java.awt.Dimension(300, 40));
        passwordFieldComponent.setPreferredSize(new java.awt.Dimension(300, 42));

        jPanel1.setOpaque(false);
        jPanel1.setLayout(new javax.swing.BoxLayout(jPanel1, javax.swing.BoxLayout.PAGE_AXIS));

        isActiveCheckbox.setText("Activate Account");
        isActiveCheckbox.setAlignmentX(0.5F);
        jPanel1.add(isActiveCheckbox);
        jPanel1.add(filler1);

        addUserButton.setText("Add User");
        addUserButton.setAlignmentX(0.5F);
        addUserButton.setMaximumSize(new java.awt.Dimension(150, 50));
        addUserButton.setMinimumSize(new java.awt.Dimension(150, 50));
        addUserButton.setPreferredSize(new java.awt.Dimension(150, 50));
        jPanel1.add(addUserButton);

        javax.swing.GroupLayout userInformationPanelLayout = new javax.swing.GroupLayout(userInformationPanel);
        userInformationPanel.setLayout(userInformationPanelLayout);
        userInformationPanelLayout.setHorizontalGroup(
            userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userInformationPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(userInformationPanelLayout.createSequentialGroup()
                        .addGroup(userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(113, 113, 113)
                        .addGroup(userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(roleComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(25, 25, 25))
        );
        userInformationPanelLayout.setVerticalGroup(
            userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userInformationPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(userInformationPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(userInformationPanelLayout.createSequentialGroup()
                        .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(userInformationPanelLayout.createSequentialGroup()
                        .addComponent(roleComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(25, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout userInformationPanelContainerLayout = new javax.swing.GroupLayout(userInformationPanelContainer);
        userInformationPanelContainer.setLayout(userInformationPanelContainerLayout);
        userInformationPanelContainerLayout.setHorizontalGroup(
            userInformationPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userInformationPanelContainerLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(userInformationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        userInformationPanelContainerLayout.setVerticalGroup(
            userInformationPanelContainerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userInformationPanelContainerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(userInformationPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(155, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(userCreationTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(userInformationPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(userCreationTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(userInformationPanelContainer, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton addUserButton;
    private com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent confirmPasswordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent contactNumberFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent emailFieldComponent;
    private javax.swing.Box.Filler filler1;
    private com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent fullNameFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent genderComboBoxFieldComponent;
    private javax.swing.JCheckBox isActiveCheckbox;
    private javax.swing.JPanel jPanel1;
    private com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent nationalIdFieldComponent;
    private javax.swing.JPanel navSectionDisplayPanel;
    private com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent passwordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.RoleComboBoxFieldComponent roleComboBoxFieldComponent;
    private javax.swing.JLabel userCreationTabDesc;
    private javax.swing.JLabel userCreationTabHeading;
    private javax.swing.JPanel userCreationTabTitlePanel;
    private javax.swing.JPanel userInformationPanel;
    private javax.swing.JPanel userInformationPanelContainer;
    // End of variables declaration//GEN-END:variables
}
