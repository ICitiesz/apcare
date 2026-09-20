package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ActionCommand;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.ComponentProperty;

import javax.swing.*;
import java.awt.*;

public class NavigationDrawerToggleButton extends JButton {
    public NavigationDrawerToggleButton() {
        super(null, new FlatSVGIcon("resources/icons/menu-outline.svg", 20, 20));

        Dimension maxSize = new Dimension(55, 45);

        setActionCommand(ActionCommand.TOGGLE_NAV_DRAWER);
        setMargin(new Insets(0, 0, 0, 0));
        setBorderPainted(false);
        setFocusPainted(false);
        setPreferredSize(maxSize);
        setMaximumSize(maxSize);
        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        setForeground(ColorPalette.PASTEL_VIOLET);
    }

    public void onToggle(Runnable executionFuc) {
        addActionListener((e) -> {
            if (!e.getSource().equals(this)) return;

            if (!ActionCommand.validateAction(getActionCommand(), ActionCommand.TOGGLE_NAV_DRAWER)) return;

            executionFuc.run();
        });
    }

    public void attachPropertyChangeListener(NavigationDrawerButton navDrawerButton) {
        addPropertyChangeListener(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, navDrawerButton);
    }
}
