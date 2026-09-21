package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.ComponentProperty;
import com.islandstudio.apcare.constant.view.FontManager;

import javax.swing.*;
import java.awt.*;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.util.function.Consumer;

public class NavigationDrawerButton extends JButton implements PropertyChangeListener {
    private final JLabel navTitleLabel;

    public NavigationDrawerButton(String navTitle, String iconResourcePath) {
        FlatSVGIcon icon = new FlatSVGIcon(iconResourcePath, 22, 22);
        JLabel iconLabel = new JLabel(icon);
        Dimension maxDimension = new Dimension(NavigationDrawerComponent.EXPANDED_WIDTH, 50);
        Insets currentMargin = getMargin();

        navTitleLabel = new JLabel(navTitle);
        navTitleLabel.setFont(FontManager.getGoogleSansSemiBold().deriveFont(20f));
        navTitleLabel.setForeground(ColorPalette.PASTEL_VIOLET);
        navTitleLabel.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        iconLabel.setHorizontalTextPosition(SwingConstants.LEFT);
        iconLabel.setForeground(ColorPalette.PASTEL_VIOLET);

        setBackground(ColorPalette.LIGHT_COSMIC_NAVY);
        setMinimumSize(maxDimension);
        setMaximumSize(maxDimension);
        setLayout(new BorderLayout());

        setMargin(new Insets(currentMargin.top, 10, currentMargin.bottom, currentMargin.right));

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
