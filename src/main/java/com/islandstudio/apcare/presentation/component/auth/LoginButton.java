package com.islandstudio.apcare.presentation.component.auth;

import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.constant.AuthIdentifier;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.result.AuthenticationResult;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class LoginButton extends JButton {
    private static final String PATIENT_LOGIN_TEXT = "Login";
    private static final String STAFF_LOGIN_TEXT = "Login as Staff";

    private final MainFrame mainFrame;
    private final AuthenticationComponent authenticationComponent;

    public LoginButton() {
        this.mainFrame = null;
        this.authenticationComponent = null;
    }

    public LoginButton(MainFrame mainFrame, AuthenticationComponent authenticationComponent) {
        this.mainFrame = mainFrame;
        this.authenticationComponent = authenticationComponent;

        setText(PATIENT_LOGIN_TEXT);
        setBackground(ColorPalette.DARKER_VIVID_AZURE);
        setForeground(ColorPalette.POWDER_SKY);
        setActionCommand(ActionCommand.LOGIN_AS_PATIENT); // Default
        addActionListener(this::executeLogin);
        setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
    }

    public void updateAction() {
        if (ActionCommand.validateAction(getActionCommand(), ActionCommand.LOGIN_AS_STAFF)) {
            setActionCommand(ActionCommand.LOGIN_AS_PATIENT);
            setText(PATIENT_LOGIN_TEXT);
            return;
        }

        if (ActionCommand.validateAction(getActionCommand(), ActionCommand.LOGIN_AS_PATIENT)) {
            setActionCommand(ActionCommand.LOGIN_AS_STAFF);
            setText(STAFF_LOGIN_TEXT);
            return;
        }
    }

    private void executeLogin(ActionEvent e) {
        String authKey = authenticationComponent.getAuthKey();
        String password = authenticationComponent.getPassword();

        if (authKey.isBlank() || password.isBlank()) {
            JOptionPane.showMessageDialog(mainFrame, "Please enter your credentials.","Authentication Failed", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (ActionCommand.validateAction(e.getActionCommand(), ActionCommand.LOGIN_AS_STAFF)) {
            switch (AppContext.getContext().getAuthenticationHandler().authenticate(AuthIdentifier.STAFF, authKey, password)) {
                case AuthenticationResult.Success result -> {
                    if (!result.isActive()) {
                        JOptionPane.showMessageDialog(mainFrame, "Your account is inactive. Please contact administrator for assistance.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (result.isDeleted()) {
                        JOptionPane.showMessageDialog(mainFrame, "Your account has been deleted. Please contact administrator for assistance.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    List<Component> components = Arrays.stream(mainFrame.getContentPane().getComponents()).toList();

                    Optional<MainPanel> mainPanel = components.stream()
                            .filter(x -> x.getName() != null && x.getName().equals(PanelView.MAIN_PANEL))
                            .map(x -> (MainPanel) x)
                            .findAny();

                    mainPanel.ifPresent(panel -> {
                        panel.getContentDisplayComponent().registerContentView(result.role());
                        mainFrame.switchView(PanelView.MAIN_PANEL);
                        mainFrame.toggleNavMenuOptionBar(true, panel);
                    });
                }
                case AuthenticationResult.InvalidCredentials _ -> JOptionPane.showMessageDialog(mainFrame, "Invalid credentials!", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                case AuthenticationResult.Error _ -> JOptionPane.showMessageDialog(mainFrame, "There was an error while trying to authenticate, please try again later.", "Error", JOptionPane.ERROR_MESSAGE);
            }

            return;
        }


        if (ActionCommand.validateAction(e.getActionCommand(), ActionCommand.LOGIN_AS_PATIENT)) {
            switch (AppContext.getContext().getAuthenticationHandler().authenticate(AuthIdentifier.PATIENT, authKey, password)) {
                case AuthenticationResult.Success result -> {
                    if (!result.isActive()) {
                        JOptionPane.showMessageDialog(mainFrame, "Your account is inactive. Please contact administrator for assistance.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    if (result.isDeleted()) {
                        JOptionPane.showMessageDialog(mainFrame, "Your account has been deleted. Please contact administrator for assistance.", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    List<Component> components = Arrays.stream(mainFrame.getContentPane().getComponents()).toList();

                    Optional<MainPanel> mainPanel = components.stream()
                            .filter(x -> x.getName() != null && x.getName().equals(PanelView.MAIN_PANEL))
                            .map(x -> (MainPanel) x)
                            .findAny();

                    mainPanel.ifPresent(panel -> {
                        panel.getContentDisplayComponent().registerContentView(result.role());
                        mainFrame.switchView(PanelView.MAIN_PANEL);
                        mainFrame.toggleNavMenuOptionBar(true, panel);
                    });
                }
                case AuthenticationResult.InvalidCredentials _ -> JOptionPane.showMessageDialog(mainFrame, "Invalid credentials!", "Authentication Failed", JOptionPane.ERROR_MESSAGE);
                case AuthenticationResult.Error _ -> JOptionPane.showMessageDialog(mainFrame, "There was an error while trying to authenticate, please try again later.", "Error", JOptionPane.ERROR_MESSAGE);
            }
            return;
        }
    }
}
