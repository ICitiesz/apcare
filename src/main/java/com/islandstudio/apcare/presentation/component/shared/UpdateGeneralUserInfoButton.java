package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.MainPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class UpdateGeneralUserInfoButton extends JButton {
    private static final String UPDATE_GENERAL_INFO_TEXT = "Update General Info";

    private final MainPanel mainPanel;

    public UpdateGeneralUserInfoButton() {
        this.mainPanel = null;
    }

    public UpdateGeneralUserInfoButton(MainPanel mainPanel) {
        this.mainPanel = mainPanel;

        setText(UPDATE_GENERAL_INFO_TEXT);
        setActionCommand(ActionCommand.UPDATE_GENERAL_USER_INFO);

        Dimension buttonSize = new Dimension(200, 50);

        setMaximumSize(buttonSize);
        setMinimumSize(buttonSize);
        setPreferredSize(buttonSize);

        setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        setForeground(ColorPalette.PASTEL_VIOLET);
    }

    public void onUpdateGeneralUserInfo(ValidatableFieldComponent<?>[] validatableFieldComponents, Runnable updateAction) {
        addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), ActionCommand.UPDATE_GENERAL_USER_INFO)) return;

            boolean isAllFieldValid = Arrays.stream(validatableFieldComponents).allMatch(ValidatableFieldComponent::isFieldValid);

            if (!isAllFieldValid) {
                JOptionPane.showMessageDialog(mainPanel, "Please review the information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE);
                return;
            }

            updateAction.run();
        });
    }
}
