package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.MainPanel;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class InsertUpdateInfoButton extends JButton {
    private final MainPanel mainPanel;
    private final String actionCommand;

    public InsertUpdateInfoButton() {
        this.mainPanel = null;
        this.actionCommand = null;
    }

    public InsertUpdateInfoButton(MainPanel mainPanel, String actionCommand) {
        this(mainPanel, actionCommand, 200, 50);
    }

    public InsertUpdateInfoButton(MainPanel mainPanel, String actionCommand, int width, int height) {
        this.mainPanel = mainPanel;
        this.actionCommand = actionCommand;

        setActionCommand(actionCommand);

        Dimension buttonSize = new Dimension(width, height);

        setMaximumSize(buttonSize);
        setMinimumSize(buttonSize);
        setPreferredSize(buttonSize);

        setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
        setBackground(ColorPalette.DARKER_VIVID_AZURE);
        setForeground(ColorPalette.POWDER_SKY);
    }

    public void onInsertUpdateInformation(ValidatableFieldComponent<?>[] validatableFieldComponents, Runnable jOptionPaneAction, Runnable insertUpdateAction) {
        addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), actionCommand)) return;

            boolean isAllFieldValid = validatableFieldComponents.length == 0 || Arrays.stream(validatableFieldComponents).allMatch(ValidatableFieldComponent::isFieldValid);

            if (!isAllFieldValid) {
                jOptionPaneAction.run();
                return;
            }

            insertUpdateAction.run();
        });
    }
}
