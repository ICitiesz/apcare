package com.islandstudio.apcare.presentation.component.auth;

import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.MainFrame;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;
import java.util.function.Function;

public class RegisterButton extends JButton {
    private static final String REGISTER_TEXT = "Register";

    private final MainFrame mainFrame;

    public RegisterButton() {
        this.mainFrame = null;
    }

    public RegisterButton(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setText(REGISTER_TEXT);
        setActionCommand(ActionCommand.REGISTER_AS_PATIENT);
        setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        setForeground(ColorPalette.PASTEL_VIOLET);
    }

    public void onRegister(Function<RegisterButton, Boolean[]> fieldValidationStatus) {
        addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), ActionCommand.REGISTER_AS_PATIENT)) return;

            boolean isAllFieldValid = Arrays.stream(fieldValidationStatus.apply(this)).allMatch(Boolean::booleanValue);

            if (!isAllFieldValid) {
                JOptionPane.showMessageDialog(mainFrame, "Please review your information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE);
                return;
            }

            JOptionPane.showMessageDialog(mainFrame, "Registration success!", "Success", JOptionPane.INFORMATION_MESSAGE);
        });
    }
}
