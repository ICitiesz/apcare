package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ComponentProperty;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.function.Consumer;

public class NavigationDrawerButton extends JButton implements PropertyChangeListener {
    private final JLabel navTitleLabel;

    public NavigationDrawerButton(String navTitle, String iconResourcePath) {
        FlatSVGIcon icon = new FlatSVGIcon(iconResourcePath, 20, 20);
        JLabel iconLabel = new JLabel(icon);
        navTitleLabel = new JLabel(navTitle);
        Dimension maxDimension = new Dimension(Short.MAX_VALUE, 50);

        setMinimumSize(maxDimension);
        setMaximumSize(maxDimension);
        setLayout(new BorderLayout());

        Insets currentMargin = getMargin();
        setMargin(new Insets(currentMargin.top, 10, currentMargin.bottom, currentMargin.right));

        iconLabel.setHorizontalTextPosition(SwingConstants.LEFT);
        navTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 15, 0, 0));

        add(iconLabel, BorderLayout.LINE_START);
        setHorizontalAlignment(SwingConstants.LEADING);
    }

    public NavigationDrawerButton onNavContentButtonPressed(String action, Consumer<NavigationDrawerButton> buttonPressedConsumer) {
        setActionCommand(action);
        addActionListener(e -> {
            if (!e.getSource().equals(this)) return;

            if (!e.getActionCommand().equals(action)) return;

            buttonPressedConsumer.accept(this);
        });

        return this;
    }

    @Override
    public void propertyChange(PropertyChangeEvent e) {
        if (!e.getPropertyName().equals(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS)) return;

        if (e.getNewValue() instanceof Boolean boolValue) {
            if (boolValue) {
                add(navTitleLabel, BorderLayout.CENTER);
            } else {
                remove(navTitleLabel);
            }
        }
    }
}
