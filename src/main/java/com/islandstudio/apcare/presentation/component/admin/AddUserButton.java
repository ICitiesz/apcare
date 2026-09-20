package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.FontManager;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class AddUserButton extends JButton {
    private static final String ADD_USER_TEXT = "Add User";

    private final MainFrame mainFrame;

    public AddUserButton() {
        this.mainFrame = null;
    }

    public AddUserButton(MainFrame mainFrame) {
        this.mainFrame = mainFrame;

        setText(ADD_USER_TEXT);
        setActionCommand(ActionCommand.ADD_USER);

        setMaximumSize(new Dimension(150, 80));
        setMinimumSize(new Dimension(150, 80));
        setPreferredSize(new Dimension(150, 80));

        setFont(FontManager.getGoogleSansMedium().deriveFont(15f));
    }

    public void onAddUser(ValidatableFieldComponent<?>[] validatableFieldComponents, Runnable addUserAction) {
        addActionListener(e -> {
            if (!ActionCommand.validateAction(e.getActionCommand(), ActionCommand.ADD_USER)) return;

            boolean isAllFieldValid = Arrays.stream(validatableFieldComponents).allMatch(ValidatableFieldComponent::isFieldValid);

            if (!isAllFieldValid) {
                JOptionPane.showMessageDialog(mainFrame, "Please review the user information again!", "Incomplete Information", JOptionPane.ERROR_MESSAGE);
                return;
            }

            addUserAction.run();
        });
    }
}
