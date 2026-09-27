/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.islandstudio.apcare.presentation.view.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.entity.domain.User;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.component.ComponentConfiguration;
import com.islandstudio.apcare.presentation.component.shared.DoctorInformationComponent;
import com.islandstudio.apcare.presentation.component.shared.PatientInformationComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;
import com.islandstudio.apcare.result.UserResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.Arrays;

/**
 *
 * @author Aaron
 */
public class UserProfileView extends javax.swing.JPanel implements ComponentConfiguration {
    private final PatientInformationComponent patientInformationComponent;
    private final DoctorInformationComponent doctorInformationComponent;
    private final MainPanel mainPanel;

    /**
     * Creates new form UserDetailView
     */
    public UserProfileView() {
        this.mainPanel = null;
        this.patientInformationComponent = null;
        this.doctorInformationComponent = null;

        initComponents();
    }

    public UserProfileView(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.patientInformationComponent = new PatientInformationComponent(mainPanel, null);
        this.doctorInformationComponent = new DoctorInformationComponent(mainPanel, null);

        initComponents();
        configureCustomComponent();
    }

    @Override
    public void configureCustomComponent() {
        setBackground(ColorPalette.DARK_NAVY_PURPLE_BLUE);
        userIdentifyPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        userIdentifyPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        generalDetailPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        generalDetailPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");
        newPasswordPanel.setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        newPasswordPanel.putClientProperty(FlatClientProperties.STYLE, "arc: 20;");

        userDetailScrolPane.getViewport().setOpaque(false);
        userDetailScrolPane.setBorder(BorderFactory.createEmptyBorder());

        userProfileTabHeading.setFont(FontManager.getGoogleSansMedium().deriveFont(28f).deriveFont(Font.BOLD));
        userProfileTabDesc.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        userProfileTabHeading.setForeground(ColorPalette.POWDER_SKY);
        userProfileTabDesc.setForeground(ColorPalette.POWDER_SKY);
        
        fullNameLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(20f));
        roleLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        generalInfoLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        newPasswordLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(18f));
        profileIconLabel.setIcon(new FlatSVGIcon("resources/icons/user-square3-outline.svg", 90, 90));

        userDetailScrolPane.getVerticalScrollBar().setUnitIncrement(16);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentShown(ComponentEvent e) {
                configureUserDetailDisplay();

                if (UserContext.getInstance().getCurrentActiveUser().getRole() == Role.DOCTOR) {
                    doctorInformationComponent.loadDoctorInformation();
                }

                if (UserContext.getInstance().getCurrentActiveUser().getRole() == Role.PATIENT) {
                    patientInformationComponent.getInsuranceCompanyComboBoxFieldComponent().loadInsuranceCompanyOption();
                    patientInformationComponent.loadPatientInformation();
                }
            }
        });

        confirmPasswordFieldComponent.setPasswordFieldComponent(passwordFieldComponent);

        updateGeneralInfoButton.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                    fullNameFieldComponent,
                    genderComboBoxFieldComponent,
                    contactNumberFieldComponent,
                    nationalIdFieldComponent,
                    emailFieldComponent
                }
                , () -> JOptionPane.showMessageDialog(mainPanel, "Please review the information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
                , () -> {
                    User currentActiveUserClone = UserContext.getInstance().getCurrentActiveUser().cloneEntity();

                    if (currentActiveUserClone == null) {
                        JOptionPane.showMessageDialog(mainPanel, "No active user found!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    currentActiveUserClone.setFullName(fullNameFieldComponent.getFieldValue());
                    currentActiveUserClone.setGender(Gender.fromString(genderComboBoxFieldComponent.getFieldValue()));
                    currentActiveUserClone.setContactNum(contactNumberFieldComponent.getFieldValue());
                    currentActiveUserClone.setNationalId(nationalIdFieldComponent.getFieldValue());
                    currentActiveUserClone.setEmail(emailFieldComponent.getFieldValue());

                    UserResult.UpdateUserResult result = AppContext.getContext().getUserPersistenceHandler().updateUser(currentActiveUserClone);

                    switch (result) {
                        case UserResult.UpdateUserResult.Success(User user) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Your general info updated successfully!", "Update General Info Success", JOptionPane.INFORMATION_MESSAGE);

                            User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                            if (!currentActiveUser.getUserId().equals(user.getUserId())) return;

                            currentActiveUser.setFullName(user.getFullName());
                            currentActiveUser.setGender(user.getGender());
                            currentActiveUser.setContactNum(user.getContactNum());
                            currentActiveUser.setNationalId(user.getNationalId());
                            currentActiveUser.setEmail(user.getEmail());
                            currentActiveUser.setActive(user.isActive());

                            configureUserDetailDisplay();
                            mainPanel.getNavigationDrawerComponent().updateProfileSectionDetail();
                        }

                        case UserResult.UpdateUserResult.UserNotFound(String message) -> JOptionPane.showMessageDialog(mainPanel, message, "User Not Found", JOptionPane.ERROR_MESSAGE);

                        case UserResult.UpdateUserResult.Error(_) -> JOptionPane.showMessageDialog(mainPanel, "An error occurred while updating the your general information. Please contact administrator for assistance.", "Update General Info Failed", JOptionPane.ERROR_MESSAGE);
                    }
        });

        updatePassword.onInsertUpdateInformation(
                new ValidatableFieldComponent[] {
                        passwordFieldComponent,
                        confirmPasswordFieldComponent
                }
                , () -> JOptionPane.showMessageDialog(mainPanel, "Please review the password again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE)
                , () -> {
                    User currentActiveUserClone = UserContext.getInstance().getCurrentActiveUser().cloneEntity();

                    if (currentActiveUserClone == null) {
                        JOptionPane.showMessageDialog(mainPanel, "No active user found!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    currentActiveUserClone.setPassword(passwordFieldComponent.getFieldValue());

                    UserResult.UpdateUserResult result = AppContext.getContext().getUserPersistenceHandler().updateUser(currentActiveUserClone);

                    switch (result) {
                        case UserResult.UpdateUserResult.Success(User user) -> {
                            JOptionPane.showMessageDialog(mainPanel, "Your password updated successfully!", "Password Update Success", JOptionPane.INFORMATION_MESSAGE);

                            User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

                            if (!currentActiveUser.getUserId().equals(user.getUserId())) return;

                            currentActiveUser.setPassword(user.getPassword());

                            mainPanel.getNavigationDrawerComponent().updateProfileSectionDetail();
                        }

                        case UserResult.UpdateUserResult.UserNotFound(String message) -> JOptionPane.showMessageDialog(mainPanel, message, "User Not Found", JOptionPane.ERROR_MESSAGE);

                        case UserResult.UpdateUserResult.Error(_) -> JOptionPane.showMessageDialog(mainPanel, "An error occurred while updating the user's password. Please contact administrator for assistance.", "Password Update Failed", JOptionPane.ERROR_MESSAGE);
                    }
        });
    }

    private void configureUserDetailDisplay() {
        User currentActiveUser = UserContext.getInstance().getCurrentActiveUser();

        if (currentActiveUser == null) return;

        fullNameLabel.setText(currentActiveUser.getFullName());
        roleLabel.setText(currentActiveUser.getRole().toString());

        fullNameFieldComponent.setFieldValue(currentActiveUser.getFullName());
        genderComboBoxFieldComponent.setFieldValue(currentActiveUser.getGender().toString());
        contactNumberFieldComponent.setFieldValue(currentActiveUser.getContactNum());
        nationalIdFieldComponent.setFieldValue(currentActiveUser.getNationalId());
        emailFieldComponent.setFieldValue(currentActiveUser.getEmail());

        User user = UserContext.getInstance().getCurrentActiveUser();
        Box.Filler filler = new Box.Filler(new Dimension(0, 20), new Dimension(0, 20), new Dimension(32767, 20));
        userDetailScrolPane.getViewport().setViewPosition(new Point(0, 0));

        switch (user.getRole()) {
            case ADMIN -> {
                if (Arrays.stream(userDetailContentPane.getComponents()).anyMatch(component -> component == doctorInformationComponent)) return;

                userDetailContentPane.add(filler);
            }

            case DOCTOR -> {
                if (Arrays.stream(userDetailContentPane.getComponents()).anyMatch(component -> component == doctorInformationComponent)) return;

                userDetailContentPane.add(doctorInformationComponent);
                userDetailContentPane.add(filler);
            }

            case PATIENT -> {
                if (Arrays.stream(userDetailContentPane.getComponents()).anyMatch(component -> component == patientInformationComponent)) return;

                userDetailContentPane.add(patientInformationComponent);
                userDetailContentPane.add(filler);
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
        java.awt.GridBagConstraints gridBagConstraints;

        userDetailTabTitlePanel = new javax.swing.JPanel();
        userProfileTabHeading = new javax.swing.JLabel();
        userProfileTabDesc = new javax.swing.JLabel();
        userDetailContainerPanel = new javax.swing.JPanel();
        userIdentifyPanel = new javax.swing.JPanel();
        profileIconLabel = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(25, 0), new java.awt.Dimension(25, 0), new java.awt.Dimension(25, 32767));
        userIdentitySubPanel = new javax.swing.JPanel();
        fullNameLabel = new javax.swing.JLabel();
        roleLabel = new javax.swing.JLabel();
        userDetailScrolPane = new javax.swing.JScrollPane();
        userDetailContentPane = new javax.swing.JPanel() {
            @Override
            public Dimension getPreferredSize() {
                return getLayout().preferredLayoutSize(this);
            }
        };
        generalDetailPanel = new javax.swing.JPanel();
        fullNameFieldComponent = new com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent(400, 40);
        genderComboBoxFieldComponent = new com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent(400, 40);
        contactNumberFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent(400, 40, true);
        nationalIdFieldComponent = new com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent(400, 40);
        emailFieldComponent = new com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent(400, 40);
        generalInfoLabel = new javax.swing.JLabel();
        updateGeneralInfoButton = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_GENERAL_USER_INFO);
        filler3 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 20), new java.awt.Dimension(0, 20), new java.awt.Dimension(32767, 20));
        newPasswordPanel = new javax.swing.JPanel();
        newPasswordLabel = new javax.swing.JLabel();
        passwordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent(400, 40);
        confirmPasswordFieldComponent = new com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent(400, 40);
        updatePassword = new com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton(mainPanel, ActionCommand.UPDATE_PASSWORD);
        filler4 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 20), new java.awt.Dimension(0, 20), new java.awt.Dimension(32767, 20));

        userDetailTabTitlePanel.setOpaque(false);

        userProfileTabHeading.setFont(new java.awt.Font("Segoe UI", 0, 28)); // NOI18N
        userProfileTabHeading.setText("Your User Profile");

        userProfileTabDesc.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        userProfileTabDesc.setText("Manage your user profile");

        javax.swing.GroupLayout userDetailTabTitlePanelLayout = new javax.swing.GroupLayout(userDetailTabTitlePanel);
        userDetailTabTitlePanel.setLayout(userDetailTabTitlePanelLayout);
        userDetailTabTitlePanelLayout.setHorizontalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userProfileTabDesc)
                    .addComponent(userProfileTabHeading))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        userDetailTabTitlePanelLayout.setVerticalGroup(
            userDetailTabTitlePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailTabTitlePanelLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(userProfileTabHeading)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userProfileTabDesc)
                .addContainerGap(26, Short.MAX_VALUE))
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

        userDetailScrolPane.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        userDetailScrolPane.setMaximumSize(new java.awt.Dimension(1000, 32767));
        userDetailScrolPane.setPreferredSize(new java.awt.Dimension(1006, 500));
        userDetailScrolPane.setViewportView(userDetailContentPane);

        userDetailContentPane.setMaximumSize(new java.awt.Dimension(1000, 32767));
        userDetailContentPane.setMinimumSize(new java.awt.Dimension(1000, 0));
        userDetailContentPane.setOpaque(false);
        userDetailContentPane.setPreferredSize(new java.awt.Dimension(1000, 486));
        userDetailContentPane.setLayout(new javax.swing.BoxLayout(userDetailContentPane, javax.swing.BoxLayout.PAGE_AXIS));

        generalDetailPanel.setMaximumSize(new java.awt.Dimension(950, 254));

        generalInfoLabel.setText("General Information");

        updateGeneralInfoButton.setText("Update General Info");
        updateGeneralInfoButton.setMaximumSize(new java.awt.Dimension(150, 50));
        updateGeneralInfoButton.setMinimumSize(new java.awt.Dimension(150, 50));
        updateGeneralInfoButton.setPreferredSize(new java.awt.Dimension(150, 50));

        javax.swing.GroupLayout generalDetailPanelLayout = new javax.swing.GroupLayout(generalDetailPanel);
        generalDetailPanel.setLayout(generalDetailPanelLayout);
        generalDetailPanelLayout.setHorizontalGroup(
            generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(generalDetailPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, generalDetailPanelLayout.createSequentialGroup()
                            .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGap(100, 100, 100)
                            .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(generalDetailPanelLayout.createSequentialGroup()
                            .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(emailFieldComponent, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(updateGeneralInfoButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addComponent(generalInfoLabel))
                .addGap(0, 0, 0))
        );
        generalDetailPanelLayout.setVerticalGroup(
            generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, generalDetailPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(generalInfoLabel)
                .addGap(18, 18, 18)
                .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(fullNameFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nationalIdFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(genderComboBoxFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(emailFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(generalDetailPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contactNumberFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(updateGeneralInfoButton, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(25, 25, 25))
        );

        userDetailContentPane.add(generalDetailPanel);
        userDetailContentPane.add(filler3);

        newPasswordPanel.setMaximumSize(new java.awt.Dimension(950, 200));
        newPasswordPanel.setPreferredSize(new java.awt.Dimension(684, 200));

        newPasswordLabel.setText("New Password");

        updatePassword.setText("Update Password");
        updatePassword.setMaximumSize(new java.awt.Dimension(130, 50));
        updatePassword.setMinimumSize(new java.awt.Dimension(130, 50));
        updatePassword.setPreferredSize(new java.awt.Dimension(130, 50));

        javax.swing.GroupLayout newPasswordPanelLayout = new javax.swing.GroupLayout(newPasswordPanel);
        newPasswordPanel.setLayout(newPasswordPanelLayout);
        newPasswordPanelLayout.setHorizontalGroup(
            newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(newPasswordPanelLayout.createSequentialGroup()
                        .addComponent(newPasswordLabel)
                        .addGap(0, 848, Short.MAX_VALUE))
                    .addGroup(newPasswordPanelLayout.createSequentialGroup()
                        .addGroup(newPasswordPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(updatePassword, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(newPasswordPanelLayout.createSequentialGroup()
                                .addComponent(passwordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(93, 93, 93)
                                .addComponent(confirmPasswordFieldComponent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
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
                .addComponent(updatePassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(29, Short.MAX_VALUE))
        );

        userDetailContentPane.add(newPasswordPanel);
        userDetailContentPane.add(filler4);

        userDetailScrolPane.setViewportView(userDetailContentPane);

        javax.swing.GroupLayout userDetailContainerPanelLayout = new javax.swing.GroupLayout(userDetailContainerPanel);
        userDetailContainerPanel.setLayout(userDetailContainerPanelLayout);
        userDetailContainerPanelLayout.setHorizontalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 306, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(userDetailScrolPane, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        userDetailContainerPanelLayout.setVerticalGroup(
            userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(userDetailContainerPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(userDetailContainerPanelLayout.createSequentialGroup()
                        .addComponent(userIdentifyPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 416, Short.MAX_VALUE))
                    .addComponent(userDetailScrolPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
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
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(userDetailContainerPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.islandstudio.apcare.presentation.component.shared.ConfirmPasswordFieldComponent confirmPasswordFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.ContactNumberFieldComponent contactNumberFieldComponent;
    private com.islandstudio.apcare.presentation.component.shared.EmailFieldComponent emailFieldComponent;
    private javax.swing.Box.Filler filler1;
    private javax.swing.Box.Filler filler3;
    private javax.swing.Box.Filler filler4;
    private com.islandstudio.apcare.presentation.component.shared.FullNameFieldComponent fullNameFieldComponent;
    private javax.swing.JLabel fullNameLabel;
    private com.islandstudio.apcare.presentation.component.shared.GenderComboBoxFieldComponent genderComboBoxFieldComponent;
    private javax.swing.JPanel generalDetailPanel;
    private javax.swing.JLabel generalInfoLabel;
    private com.islandstudio.apcare.presentation.component.shared.NationalIdFieldComponent nationalIdFieldComponent;
    private javax.swing.JLabel newPasswordLabel;
    private javax.swing.JPanel newPasswordPanel;
    private com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent passwordFieldComponent;
    private javax.swing.JLabel profileIconLabel;
    private javax.swing.JLabel roleLabel;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updateGeneralInfoButton;
    private com.islandstudio.apcare.presentation.component.shared.InsertUpdateInfoButton updatePassword;
    private javax.swing.JPanel userDetailContainerPanel;
    private javax.swing.JPanel userDetailContentPane;
    private javax.swing.JScrollPane userDetailScrolPane;
    private javax.swing.JPanel userDetailTabTitlePanel;
    private javax.swing.JPanel userIdentifyPanel;
    private javax.swing.JPanel userIdentitySubPanel;
    private javax.swing.JLabel userProfileTabDesc;
    private javax.swing.JLabel userProfileTabHeading;
    // End of variables declaration//GEN-END:variables
}
