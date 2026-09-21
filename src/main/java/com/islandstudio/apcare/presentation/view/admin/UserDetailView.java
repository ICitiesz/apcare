/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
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
public class UserDetailView extends javax.swing.JPanel implements ComponentConfiguration {
    private final MainPanel mainPanel;
    private final UserManagementView userManagementView;
    private final NavigationSectionComponent.Handler navSectionComponentHandler;

    private NavigationSectionComponent navigationSectionComponent;

    /**
     * Creates new form UserDetailView
     */
    public UserDetailView() {
        this.mainPanel = null;
        this.userManagementView = null;
        this.navSectionComponentHandler = null;

        initComponents();
    }

    public UserDetailView(MainPanel mainPanel, UserManagementView userManagementView, NavigationSectionComponent.Handler navSectionComponentHandler) {
        this.mainPanel = mainPanel;
        this.userManagementView = userManagementView;
        this.navSectionComponentHandler = navSectionComponentHandler;

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        userIdentifyPanel.setBackground(Color.RED);

        fullNameLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(20f));
        roleLabel.setFont(FontManager.getGoogleSansRegular().deriveFont(18f));
        generalInfoLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        newPasswordLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        profileIconLabel.setIcon(new FlatSVGIcon("resources/icons/user-square3-outline.svg", 90, 90));

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("User Details", () -> mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW));

                configureUserDetailDisplay();
            }

            @Override
            public void componentHidden(ComponentEvent e) {
                fullNameFieldComponent.resetComponent();
                genderComboBoxFieldComponent.resetComponent();
                contactNumberFieldComponent.resetComponent();
                nationalIdFieldComponent.resetComponent();
                emailFieldComponent.resetComponent();
                passwordFieldComponent.resetComponent();
                confirmPasswordFieldComponent.resetComponent();
                isActiveCheckbox.setSelected(false);
            }
        });

        confirmPasswordFieldComponent.setPasswordFieldComponent(passwordFieldComponent);

        updateGeneralInfoButton.onUpdateGeneralUserInfo(new ValidatableFieldComponent[] {
            fullNameFieldComponent,
            genderComboBoxFieldComponent,
            contactNumberFieldComponent,
            nationalIdFieldComponent,
            emailFieldComponent
        }, () -> {
            User selectedUser = userManagementView.getSelectedUser();

            if (selectedUser == null) return;

            selectedUser.setFullName(fullNameFieldComponent.getFieldValue());
            selectedUser.setGender(Gender.fromString(genderComboBoxFieldComponent.getFieldValue()));
            selectedUser.setContactNum(contactNumberFieldComponent.getFieldValue());
            selectedUser.setNationalId(nationalIdFieldComponent.getFieldValue());
            selectedUser.setEmail(emailFieldComponent.getFieldValue());
            selectedUser.setActive(isActiveCheckbox.isSelected());

            UserResult.UpdateUserResult result = AppContext.getContext().getUserPersistenceHandler().updateUser(selectedUser);

            switch (result) {
                case UserResult.UpdateUserResult.Success(User user) -> {
                    JOptionPane.showMessageDialog(mainPanel, "User information updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);

                    configureUserDetailDisplay();

                    User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                    if (!currentActiveUser.getUserId().equals(user.getUserId())) return;

                    currentActiveUser.setFullName(user.getFullName());
                    currentActiveUser.setGender(user.getGender());
                    currentActiveUser.setContactNum(user.getContactNum());
                    currentActiveUser.setNationalId(user.getNationalId());
                    currentActiveUser.setEmail(user.getEmail());
                    currentActiveUser.setActive(user.isActive());

                    mainPanel.getNavigationDrawerComponent().updateProfileSectionDetail();
                }

                case UserResult.UpdateUserResult.UserNotFound(String message) -> JOptionPane.showMessageDialog(mainPanel, message, "User Not Found", JOptionPane.ERROR_MESSAGE);

                case UserResult.UpdateUserResult.Error(String errorMessage) -> JOptionPane.showMessageDialog(mainPanel, errorMessage, "Failed to Update General Info", JOptionPane.ERROR_MESSAGE);
            }
        });

        updatePasswordButton.onUpdatePassword(new ValidatableFieldComponent[] {
            passwordFieldComponent,
            confirmPasswordFieldComponent
        }, () -> {
            User selectedUser = userManagementView.getSelectedUser();

            if (selectedUser == null) return;

            selectedUser.setPassword(passwordFieldComponent.getFieldValue());

            UserResult.UpdateUserResult result = AppContext.getContext().getUserPersistenceHandler().updateUser(selectedUser);

            switch (result) {
                case UserResult.UpdateUserResult.Success(User user) -> {
                    JOptionPane.showMessageDialog(mainPanel, "User password updated successfully!", "Success Update Password", JOptionPane.INFORMATION_MESSAGE);

                    User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                    if (!currentActiveUser.getUserId().equals(user.getUserId())) return;

                    currentActiveUser.setPassword(user.getPassword());

                    mainPanel.getNavigationDrawerComponent().updateProfileSectionDetail();
                }

                case UserResult.UpdateUserResult.UserNotFound(String message) -> JOptionPane.showMessageDialog(mainPanel, message, "User Not Found", JOptionPane.ERROR_MESSAGE);

                case UserResult.UpdateUserResult.Error(String errorMessage) -> JOptionPane.showMessageDialog(mainPanel, errorMessage, "Failed to Update User Password", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void configureUserDetailDisplay() {
        User selectedUser = userManagementView.getSelectedUser();

        if (selectedUser == null) return;

        fullNameLabel.setText(selectedUser.getFullName());
        roleLabel.setText(selectedUser.getRole().toString());

        fullNameFieldComponent.setFieldValue(selectedUser.getFullName());
        genderComboBoxFieldComponent.setFieldValue(selectedUser.getGender().toString());
        contactNumberFieldComponent.setFieldValue(selectedUser.getContactNum());
        nationalIdFieldComponent.setFieldValue(selectedUser.getNationalId());
        emailFieldComponent.setFieldValue(selectedUser.getEmail());
        isActiveCheckbox.setSelected(selectedUser.isActive());
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        userDetailTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        userTabHeading = new javax.swing.JLabel();
        userDetailTabDesc = new javax.swing.JLabel();
        userDetailContainerPanel = new javax.swing.JPanel();
        userIdentifyPanel = new javax.swing.JPanel();
        profileIconLabel = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(25, 0), new java.awt.Dimension(25, 0), new java.awt.Dimension(25, 32767));
        userIdentitySubPanel = new javax.swing.JPanel();
        fullNameLabel = new javax.swing.JLabel();
        roleLabel = new javax.swing.JLabel();
        userDetailPanel = new javax.swing.JPanel();
        fullNameFieldComponent = new com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent(400, 40);
        genderComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent(400, 40);
        contactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent(400, 40, true);
        nationalIdFieldComponent = new com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent(400, 40);
        emailFieldComponent = new com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent(400, 40);
        generalInfoLabel = new javax.swing.JLabel();
        isActiveCheckbox = new javax.swing.JCheckBox();
        updateGeneralInfoButton = new com.islandstudio.apcare.presentation.component.shared.UpdateGeneralUserInfoButton(mainPanel);
        newPasswordPanel = new javax.swing.JPanel();
        newPasswordLabel = new javax.swing.JLabel();
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent(400, 40);
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent(400, 40);
        updatePasswordButton = new com.islandstudio.apcare.presentation.component.shared.UpdatePasswordButton(mainPanel);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userTabHeading.setText("User Detail");

        userDetailTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userDetailTabDesc.setText("Manage user details");

        javax.swing.GroupLayout userDetailTabTitlePanelLayout = new javax.swing.GroupLayout(userDetailTabTitlePanel);
        userDetailTabTitlePanel.setLayout(userDetailTabTitlePanelLayout);
        userDetailTabTitlePanelLayout.setHorizontalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userDetailTabDesc)
                    .addComponent(userTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userDetailTabTitlePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        userDetailTabTitlePanelLayout.setVerticalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(userTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userDetailTabDesc)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        userIdentifyPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        userIdentifyPanel.setLayout(new javax.swing.BoxLayout(userIdentifyPanel, javax.swing.BoxLayout.LINE_AXIS));
        userIdentifyPanel.add(profileIconLabel);
        userIdentifyPanel.add(filler1);

        userIdentitySubPanel.setOpaque(false);
        userIdentitySubPanel.setLayout(new javax.swing.BoxLayout(userIdentitySubPanel, javax.swing.BoxLayout.PAGE_AXIS));

        fullNameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        fullNameLabel.setText("John Doe");
        fullNameLabel.setAlignmentX(0.5F);
        fullNameLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        userIdentitySubPanel.add(fullNameLabel);

        roleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        roleLabel.setText("Admin");
        roleLabel.setAlignmentX(0.5F);
        roleLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        userIdentitySubPanel.add(roleLabel);

        userIdentifyPanel.add(userIdentitySubPanel);

        generalInfoLabel.setText("General Information");

        isActiveCheckbox.setText("Activate Account");
        isActiveCheckbox.setAlignmentX(0.5F);

        updateGeneralInfoButton.setText("Update General Info");
        updateGeneralInfoButton.setToolTipText("");

        javax.swing.GroupLayout userDetailPanelLayout = new javax.swing.GroupLayout(userDetailPanel);
        userDetailPanel.setLayout(userDetailPanelLayout);
        userDetailPanelLayout.setHorizontalGroup(
            userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailPanelLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, userDetailPanelLayout.createSequentialGroup()
                            .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(100, 100, 100)
                            .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(userDetailPanelLayout.createSequentialGroup()
                            .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(userDetailPanelLayout.createSequentialGroup()
                                    .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userDetailPanelLayout.createSequentialGroup()
                                    .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(100, 100, 100)))
                            .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(userDetailPanelLayout.createSequentialGroup()
                                    .addComponent(isActiveCheckbox)
                                    .addGap(21, 21, 21))
                                .addGroup(userDetailPanelLayout.createSequentialGroup()
                                    .addComponent(updateGeneralInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGap(9, 9, 9)))))
                    .addComponent(generalInfoLabel))
                .addContainerGap(81, Short.MAX_VALUE))
        );
        userDetailPanelLayout.setVerticalGroup(
            userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userDetailPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(generalInfoLabel)
                .addGap(18, 18, 18)
                .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(userDetailPanelLayout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(isActiveCheckbox)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(updateGeneralInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(67, Short.MAX_VALUE))
        );

        newPasswordLabel.setText("New Password");

        updatePasswordButton.setText("Update Password");

        javax.swing.GroupLayout newPasswordPanelLayout = new javax.swing.GroupLayout(newPasswordPanel);
        newPasswordPanel.setLayout(newPasswordPanelLayout);
        newPasswordPanelLayout.setHorizontalGroup(
            newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(newPasswordPanelLayout.createSequentialGroup()
                        .addComponent(newPasswordLabel)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(newPasswordPanelLayout.createSequentialGroup()
                        .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(updatePasswordButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                                .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(93, 93, 93)
                                .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(86, Short.MAX_VALUE))))
        );
        newPasswordPanelLayout.setVerticalGroup(
            newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(newPasswordLabel)
                .addGap(20, 20, 20)
                .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(updatePasswordButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout userDetailContainerPanelLayout = new javax.swing.GroupLayout(userDetailContainerPanel);
        userDetailContainerPanel.setLayout(userDetailContainerPanelLayout);
        userDetailContainerPanelLayout.setHorizontalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addGroup(userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(newPasswordPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(userDetailPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        userDetailContainerPanelLayout.setVerticalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29)
                .addComponent(newPasswordPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userDetailContainerPanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(userDetailTabTitlePanel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(userDetailTabTitlePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(userDetailContainerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent confirmPasswordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent contactNumberFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent emailFieldComponent;
    private javax.swing.Box.Filler filler1;
    private com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent fullNameFieldComponent;
    private javax.swing.JLabel fullNameLabel;
    private com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent genderComboBoxFieldComponent;
    private javax.swing.JLabel generalInfoLabel;
    private javax.swing.JCheckBox isActiveCheckbox;
    private com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent nationalIdFieldComponent;
    private javax.swing.JPanel navSectionDisplayPanel;
    private javax.swing.JLabel newPasswordLabel;
    private javax.swing.JPanel newPasswordPanel;
    private com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent passwordFieldComponent;
    private javax.swing.JLabel profileIconLabel;
    private javax.swing.JLabel roleLabel;
    private com.islandstudio.apcare.presentation.component.shared.UpdateGeneralUserInfoButton updateGeneralInfoButton;
    private com.islandstudio.apcare.presentation.component.shared.UpdatePasswordButton updatePasswordButton;
    private javax.swing.JPanel userDetailContainerPanel;
    private javax.swing.JPanel userDetailPanel;
    private javax.swing.JLabel userDetailTabDesc;
    private javax.swing.JPanel userDetailTabTitlePanel;
    private javax.swing.JPanel userIdentifyPanel;
    private javax.swing.JPanel userIdentitySubPanel;
    private javax.swing.JLabel userTabHeading;
    // End of variables declaration//GEN-END:variables
}
