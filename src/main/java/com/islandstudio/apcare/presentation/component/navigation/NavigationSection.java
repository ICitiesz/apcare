package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.FlatClientProperties;
import com.formdev.flatlaf.extras.FlatSVGIcon;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.FontManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;

public class NavigationSection extends JPanel {
    private final JLabel arrowIconLabel;
    private final JLabel sectionLabel;

    private boolean isArrowToggle = false;

    public NavigationSection(String sectionName) {
        FlatSVGIcon arrowIcon = new FlatSVGIcon("resources/icons/arrow-right2-outline.svg", NavigationSectionComponent.FONT_SIZE, NavigationSectionComponent.FONT_SIZE);

        this.arrowIconLabel = new JLabel(arrowIcon);
        this.sectionLabel = new JLabel(sectionName);

        sectionLabel.setFont(FontManager.getGoogleSansMedium().deriveFont(Integer.valueOf(NavigationSectionComponent.FONT_SIZE).floatValue()));
        sectionLabel.setForeground(ColorPalette.POWDER_SKY);
        sectionLabel.setOpaque(false);
        sectionLabel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        arrowIconLabel.setBorder(BorderFactory.createEmptyBorder(2, 2, 2, 2));
        arrowIconLabel.setForeground(ColorPalette.POWDER_SKY);

        BoxLayout boxLayout = new BoxLayout(this, BoxLayout.LINE_AXIS);
        setLayout(boxLayout);
        setOpaque(false);

        add(sectionLabel);
    }

    public void toggleArrow() {
        if (isArrowToggle) {
            isArrowToggle = false;

            remove(arrowIconLabel);
        } else {
            isArrowToggle = true;
            add(arrowIconLabel);
        }
    }

    public void onMouseEvent(BiConsumer<NavigationSection, MouseEvent> mouseEventBiConsumer) {
        sectionLabel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (!isArrowToggle) return;

                mouseEventBiConsumer.accept(NavigationSection.this, e);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                if (!isArrowToggle) return;

                mouseEventBiConsumer.accept(NavigationSection.this, e);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                if (!isArrowToggle) return;

                mouseEventBiConsumer.accept(NavigationSection.this, e);
            }
        });
    }

    public void toggleSectionHighlight(boolean toggle) {
        if (!isArrowToggle) return;

        Map<String, Object> sectionLabelStyleMap = new HashMap<>(Map.ofEntries(
                Map.entry("background", new Color(134, 147, 255, 100)),
                Map.entry("arc", 15)
        ));

        if (!toggle) {
            sectionLabelStyleMap.remove("background");
            sectionLabelStyleMap.put("background", ColorPalette.DARK_NAVY_PURPLE_BLUE);
        }

        sectionLabel.putClientProperty(FlatClientProperties.STYLE, sectionLabelStyleMap);

        sectionLabel.revalidate();
        sectionLabel.repaint();
    }
}
