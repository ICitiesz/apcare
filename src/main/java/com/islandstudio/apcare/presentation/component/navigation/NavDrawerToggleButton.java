package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.Action;
import com.islandstudio.apcare.constant.view.ComponentProperty;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class NavDrawerToggleButton extends JButton {
    public NavDrawerToggleButton() {
        super(null, new FlatSVGIcon("resources/icons/menu-outline.svg", 20, 20));

        Dimension maxSize = new Dimension(45, 45);

        setActionCommand(Action.TOGGLE_NAV_DRAWER);
        setMargin(new Insets(0, 0, 0, 0));
        setBorderPainted(false);
        setFocusPainted(false);
        setPreferredSize(maxSize);
        setMaximumSize(maxSize);
        setBackground(new Color(0x2D2D2D));
    }

    public NavDrawerToggleButton onToggleMenu(Consumer<NavDrawerToggleButton> buttonConsumer) {
        addActionListener((e) -> {
            if (!e.getSource().equals(this)) return;

            if (!Action.validateAction(getActionCommand(), Action.TOGGLE_NAV_DRAWER)) return;

            buttonConsumer.accept(this);
        });

        return this;
    }

    public void attachPropertyChangeListener(NavDrawerButton navDrawerButton) {
        addPropertyChangeListener(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, navDrawerButton);
    }
}
