package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.FontManager;

import javax.swing.*;
import java.awt.*;

public class ValidationHintLabel extends JLabel {

    public ValidationHintLabel(String hintText, int width) {
        this(hintText, new Color(194, 0, 0), width);
    }

    public ValidationHintLabel(String hintText, Color hintTextColor, int width) {
        FlatSVGIcon icon = new FlatSVGIcon("resources/icons/x-circle2-outline.svg", 15, 15);

        setIcon(icon);
        setText(hintText);
        setFont(FontManager.getGoogleSansMedium().deriveFont(12f));
        setForeground(hintTextColor);

        setMaximumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        setAlignmentX(Component.CENTER_ALIGNMENT);

        setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
    }
}
