package com.islandstudio.apcare.presentation.component.auth;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.core.UserContext;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.presentation.MainFrame;

import javax.swing.*;
import java.awt.*;

public class LogoutButton extends JButton {
    private final MainFrame mainFrame;

    public LogoutButton() {
        this.mainFrame = null;
    }

    public LogoutButton(MainFrame mainFrame) {
        super(null, new FlatSVGIcon("resources/icons/logout3-outline.svg", 20, 20));

        this.mainFrame = mainFrame;

        Dimension maxSize = new Dimension(50, 50);

        setBackground(ColorPalette.COSMIC_NAVY);
        setActionCommand(ActionCommand.LOGOUT);
        setMargin(new Insets(0, 0, 0, 0));
        setPreferredSize(maxSize);
        setMaximumSize(maxSize);
        addActionListener(_ -> executeLogout());
    }

    private void executeLogout() {
        int logoutConfirm = JOptionPane.showConfirmDialog(mainFrame, "Are you sure want to log out?", "Log out", JOptionPane.YES_NO_OPTION);

        if (logoutConfirm != JOptionPane.YES_OPTION) return;

        UserContext.getInstance().discardContext();
        mainFrame.resetUISession();
    }
}
