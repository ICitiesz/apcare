/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.admin;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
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
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);

        navigationSectionComponent = navSectionComponentHandler.createNavSectionComponent();

        navSectionDisplayPanel.add(navigationSectionComponent);

        userIdentifyPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        userIdentifyPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        userDetailTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        userDetailTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        userDetailTabHeading.setForeground(ColorPalette.POWDER_SKY);
        userDetailTabDesc.setForeground(ColorPalette.POWDER_SKY);

        userDetailPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        userDetailPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        newPasswordPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        newPasswordPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);

        fullNameLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(20f));
        fullNameLabel.setForeground(ColorPalette.POWDER_SKY);
        roleLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        roleLabel.setForeground(ColorPalette.POWDER_SKY);
        generalInfoLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        generalInfoLabel.setForeground(ColorPalette.POWDER_SKY);
        newPasswordLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        newPasswordLabel.setForeground(ColorPalette.POWDER_SKY);
        removeUserBtn.setBackground(ColorPalette.BLOOD);
        profileIconLabel.setIcon(new FlatSVGIcon("resources/icons/user-square3-outline.svg", 90, 90));

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                navigationSectionComponent.addNavSection("User Detail", () -> {
                    mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                    return true;
                });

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

        updateGeneralInfoButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {
                fullNameFieldComponent,
                genderComboBoxFieldComponent,
                contactNumberFieldComponent,
                nationalIdFieldComponent,
                emailFieldComponent
        }, () -> JOptionPane.showMessageDialog(mainPanel, "Please review the information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
        , () -> {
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
                    JOptionPane.showMessageDialog(mainPanel, "User information updated successfully!", "User General Info Update Success", JOptionPane.INFORMATION_MESSAGE);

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

                case UserResult.UpdateUserResult.Error(_) -> JOptionPane.showMessageDialog(mainPanel, "An error occurred while updating the user's general information.", "User General Info Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        updatePasswordButton.onInsertUpdateInformation(new ValidatableFieldComponent[] {
                passwordFieldComponent,
                confirmPasswordFieldComponent
        }, () -> JOptionPane.showMessageDialog(mainPanel, "Please review the password again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
        , () -> {
            User selectedUser = userManagementView.getSelectedUser();

            if (selectedUser == null) return;

            selectedUser.setPassword(passwordFieldComponent.getFieldValue());

            UserResult.UpdateUserResult result = AppContext.getContext().getUserPersistenceHandler().updateUser(selectedUser);

            switch (result) {
                case UserResult.UpdateUserResult.Success(User user) -> {
                    JOptionPane.showMessageDialog(mainPanel, "User password updated successfully!", "Password Update Success", JOptionPane.INFORMATION_MESSAGE);

                    User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                    if (!currentActiveUser.getUserId().equals(user.getUserId())) return;

                    currentActiveUser.setPassword(user.getPassword());

                    mainPanel.getNavigationDrawerComponent().updateProfileSectionDetail();
                }

                case UserResult.UpdateUserResult.UserNotFound(String message) -> JOptionPane.showMessageDialog(mainPanel, message, "User Not Found", JOptionPane.ERROR_MESSAGE);

                case UserResult.UpdateUserResult.Error(_) -> JOptionPane.showMessageDialog(mainPanel, "An error occurred while updating the user's password.", "Password Update Failed", JOptionPane.ERROR_MESSAGE);
            }
        });

        removeUserBtn.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {},
                () -> {},
                () -> {
                    int confirmation = JOptionPane.showConfirmDialog(mainPanel, "Are you sure you want to remove this user?", "User Removal", JOptionPane.YES_NO_OPTION);

                    if (confirmation != JOptionPane.YES_OPTION) return;

                    User selectedUser = userManagementView.getSelectedUser();

                    if (selectedUser == null) return;

                    if (selectedUser.getUserId().equals(UserContext.getInstance().getCurrentActiveUser().getUserId())) {
                        JOptionPane.showMessageDialog(mainPanel, "You cannot remove your own account.", "User Removal Failed", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    UserResult.DeleteUserResult result = AppContext.getContext().getUserPersistenceHandler().deleteUser(selectedUser.getUserId());

                    switch (result) {
                        case UserResult.DeleteUserResult.Success success -> {
                            switch (success.role()) {
                                case ADMIN -> {}
                                case MEDICAL_MANAGER -> AppContext.getContext().getMedicalManagerPersistenceHandler().deleteMedicalManagerByUserId(success.userId());
                                case DOCTOR -> AppContext.getContext().getDoctorPersistenceHandler().deleteDoctorByUserId(success.userId());
                                case PATIENT -> AppContext.getContext().getPatientPersistenceHandler().deletePatientByUserId(success.userId());
                            }

                            JOptionPane.showMessageDialog(mainPanel, "User removed successfully!", "User Removal Success", JOptionPane.INFORMATION_MESSAGE);

                            mainPanel.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW);
                        }

                        case UserResult.DeleteUserResult.UserNotFound(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "User not found. It may have already been removed.", "User Not Found", JOptionPane.ERROR_MESSAGE);
                        }

                        case UserResult.DeleteUserResult.Error(_) -> {
                            JOptionPane.showMessageDialog(mainPanel, "An error occurred while removing the user.", "User Removal Failed", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
        );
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
        java.awt.GridBagConstraints gridBagConstraints;

        userDetailTabTitlePanel = new javax.swing.JPanel();
        navSectionDisplayPanel = new javax.swing.JPanel();
        userDetailTabHeading = new javax.swing.JLabel();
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
        updateGeneralInfoButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_GENERAL_USER_INFO);
        removeUserBtn = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.REMOVE_USER);
        newPasswordPanel = new javax.swing.JPanel();
        newPasswordLabel = new javax.swing.JLabel();
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent(400, 40);
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent(400, 40);
        updatePasswordButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_PASSWORD);

        userDetailTabTitlePanel.setOpaque(false);

        navSectionDisplayPanel.setOpaque(false);
        navSectionDisplayPanel.setPreferredSize(new java.awt.Dimension(0, 40));
        navSectionDisplayPanel.setLayout(new java.awt.BorderLayout());

        userDetailTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userDetailTabHeading.setText("User Detail");

        userDetailTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userDetailTabDesc.setText("Manage user detail");

        javax.swing.GroupLayout userDetailTabTitlePanelLayout = new javax.swing.GroupLayout(userDetailTabTitlePanel);
        userDetailTabTitlePanel.setLayout(userDetailTabTitlePanelLayout);
        userDetailTabTitlePanelLayout.setHorizontalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userDetailTabDesc)
                    .addComponent(userDetailTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        userDetailTabTitlePanelLayout.setVerticalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addComponent(navSectionDisplayPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userDetailTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userDetailTabDesc)
                .addContainerGap(14, Short.MAX_VALUE))
        );

        userDetailContainerPanel.setOpaque(false);

        userIdentifyPanel.setBorder(javax.swing.BorderFactory.createEmptyBorder(20, 20, 20, 20));
        userIdentifyPanel.setLayout(new javax.swing.BoxLayout(userIdentifyPanel, javax.swing.BoxLayout.LINE_AXIS));
        userIdentifyPanel.add(profileIconLabel);
        userIdentifyPanel.add(filler1);

        userIdentitySubPanel.setOpaque(false);
        userIdentitySubPanel.setLayout(new java.awt.GridBagLayout());

        fullNameLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        fullNameLabel.setText("John Doe");
        fullNameLabel.setAlignmentX(0.5F);
        fullNameLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        userIdentitySubPanel.add(fullNameLabel, gridBagConstraints);

        roleLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        roleLabel.setText("Admin");
        roleLabel.setAlignmentX(0.5F);
        roleLabel.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        userIdentitySubPanel.add(roleLabel, gridBagConstraints);

        userIdentifyPanel.add(userIdentitySubPanel);

        generalInfoLabel.setText("General Information");

        isActiveCheckbox.setText("Activate Account");
        isActiveCheckbox.setAlignmentX(0.5F);

        updateGeneralInfoButton.setText("Update General Info");

        removeUserBtn.setText("Remove");

        javax.swing.GroupLayout userDetailPanelLayout = new javax.swing.GroupLayout(userDetailPanel);
        userDetailPanel.setLayout(userDetailPanelLayout);
        userDetailPanelLayout.setHorizontalGroup(
            userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, userDetailPanelLayout.createSequentialGroup()
                .addContainerGap(26, Short.MAX_VALUE)
                .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addGroup(userDetailPanelLayout.createSequentialGroup()
                            .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(100, 100, 100)
                            .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(userDetailPanelLayout.createSequentialGroup()
                            .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGroup(userDetailPanelLayout.createSequentialGroup()
                                    .addComponent(isActiveCheckbox)
                                    .addGap(21, 21, 21))
                                .addComponent(updateGeneralInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(removeUserBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(generalInfoLabel))
                .addGap(23, 23, 23))
        );
        userDetailPanelLayout.setVerticalGroup(
            userDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(removeUserBtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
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
                        .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 534, Short.MAX_VALUE)
                                .addComponent(updatePasswordButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, newPasswordPanelLayout.createSequentialGroup()
                                .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(25, 25, 25))
                    .addGroup(newPasswordPanelLayout.createSequentialGroup()
                        .addComponent(newPasswordLabel)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        newPasswordPanelLayout.setVerticalGroup(
            newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(newPasswordLabel)
                .addGap(20, 20, 20)
                .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(updatePasswordButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout userDetailContainerPanelLayout = new javax.swing.GroupLayout(userDetailContainerPanel);
        userDetailContainerPanel.setLayout(userDetailContainerPanelLayout);
        userDetailContainerPanelLayout.setHorizontalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 316, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(52, 52, 52)
                .addGroup(userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(newPasswordPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(userDetailPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        userDetailContainerPanelLayout.setVerticalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(userDetailPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(newPasswordPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(69, Short.MAX_VALUE))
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
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton removeUserBtn;
    private javax.swing.JLabel roleLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updateGeneralInfoButton;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updatePasswordButton;
    private javax.swing.JPanel userDetailContainerPanel;
    private javax.swing.JPanel userDetailPanel;
    private javax.swing.JLabel userDetailTabDesc;
    private javax.swing.JLabel userDetailTabHeading;
    private javax.swing.JPanel userDetailTabTitlePanel;
    private javax.swing.JPanel userIdentifyPanel;
    private javax.swing.JPanel userIdentitySubPanel;
    // End of variables declaration//GEN-END:variables
}
