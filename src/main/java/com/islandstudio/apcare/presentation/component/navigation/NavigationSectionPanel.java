package com.islandstudio.apcare.presentation.component.navigation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.*;
import java.util.List;

public class NavigationSectionPanel extends JPanel {
    /* **NOTE**
    * This section panel SHOULD instantiate at PARENT view, then pass it to child view if
    * your child view is call from parent
    *
    * For each apply, it SHOULD create a panel name 'navSectionDisplayPanel' to wrap this
    * NavigationSectionPanel
    *
    *  */
    public static final int PANEL_HEIGHT = 40;
    public static final int FONT_SIZE = 15;

    private final LinkedHashMap<String, NavigationSection> sections = new LinkedHashMap<>();

    public NavigationSectionPanel(String parentSectionName) {
        setOpaque(false);
        setPreferredSize(new Dimension(0, PANEL_HEIGHT));

        BoxLayout boxLayout = new BoxLayout(this, BoxLayout.LINE_AXIS);

        setLayout(boxLayout);
        addSection(parentSectionName);
        setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 5));
    }

    public void addSection(String sectionName) {
        if (sections.containsKey(sectionName)) return;

        if (!sections.isEmpty()) {
            sections.lastEntry().getValue().toggleArrow();
        }

        NavigationSection navigationSection = new NavigationSection(sectionName);

        navigationSection.onMouseEvent((section, mouseEvent) -> {
            switch (mouseEvent.getID()) {
                case MouseEvent.MOUSE_CLICKED -> {
                    section.toggleSectionHighlight(false);
                    removeSection(sectionName);
                }

                case MouseEvent.MOUSE_ENTERED -> section.toggleSectionHighlight(true);

                case MouseEvent.MOUSE_EXITED -> section.toggleSectionHighlight(false);
            }
        });

        sections.put(sectionName, navigationSection);

        add(navigationSection);

        revalidate();
        repaint();
    }

    private void removeSection(String referenceSectionName) {
        List<String> sectionNameList = sections.keySet().stream().toList();
        List<String> removalSectionNameList = sectionNameList.subList(sectionNameList.indexOf(referenceSectionName) + 1, sectionNameList.size());

        sections.sequencedEntrySet().removeIf(x -> {
            boolean isSectionExist = removalSectionNameList.contains(x.getKey());

            if (isSectionExist) {
                remove(x.getValue());
            }

            return isSectionExist;
        });

        sections.lastEntry().getValue().toggleArrow();

        revalidate();
        repaint();
    }
}
