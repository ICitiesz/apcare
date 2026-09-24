package com.islandstudio.apcare.presentation.component.navigation;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class NavigationSectionComponent extends JPanel {
    public static class Handler {
        protected final LinkedHashMap<String, Supplier<Boolean>> sectionNames = new LinkedHashMap<>();

        public Handler(String parentSectionName, Supplier<Boolean> parentOnClick) {
            addSection(parentSectionName, parentOnClick);
        }

        public NavigationSectionComponent createNavSectionComponent() {
            return new NavigationSectionComponent(this);
        }

        protected void addSection(String sectionName, Supplier<Boolean> onClick) {
            if (sectionNames.containsKey(sectionName)) return;

            sectionNames.put(sectionName, onClick);
        }

        protected void removeSection(String sectionName) {
            sectionNames.remove(sectionName);
        }
    }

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

    private final LinkedHashMap<String, NavigationSection> navSections = new LinkedHashMap<>();
    private final Handler navSectionComponentHandler;

    private NavigationSectionComponent(Handler handler) {
        this.navSectionComponentHandler = handler;

        setOpaque(false);
        setPreferredSize(new Dimension(0, PANEL_HEIGHT));
        setLayout(new BoxLayout(this, BoxLayout.LINE_AXIS));
        setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 5));

        for (Map.Entry<String, Supplier<Boolean>> sectionName : navSectionComponentHandler.sectionNames.sequencedEntrySet()) {
            addNavSection(sectionName.getKey(), sectionName.getValue());
        }
    }

    public void updateNavSection() {
        for (Map.Entry<String, Supplier<Boolean>> sectionName : navSectionComponentHandler.sectionNames.sequencedEntrySet()) {
            addNavSection(sectionName.getKey(), sectionName.getValue());
        }
    }

    public void addNavSection(String sectionName, Supplier<Boolean> onClick) {
        navSectionComponentHandler.addSection(sectionName, onClick);

        if (navSections.containsKey(sectionName)) return;

        if (!navSections.isEmpty()) {
            navSections.lastEntry().getValue().toggleArrow();
        }

        NavigationSection navigationSection = new NavigationSection(sectionName);

        navigationSection.onMouseEvent((section, mouseEvent) -> {
            switch (mouseEvent.getID()) {
                case MouseEvent.MOUSE_CLICKED -> {
                    section.toggleSectionHighlight(false);

                    if (onClick != null) {
                        if (!onClick.get()) return;
                    }

                    removeNavSection(sectionName);
                }

                case MouseEvent.MOUSE_ENTERED -> section.toggleSectionHighlight(true);

                case MouseEvent.MOUSE_EXITED -> section.toggleSectionHighlight(false);
            }
        });

        navSections.put(sectionName, navigationSection);
        add(navigationSection);

        revalidate();
        repaint();
    }

    private void removeNavSection(String referenceSectionName) {
        List<String> sectionNameList = navSections.keySet().stream().toList();
        List<String> removalSectionNameList = sectionNameList.subList(sectionNameList.indexOf(referenceSectionName) + 1, sectionNameList.size());

        navSections.sequencedEntrySet().removeIf(x -> {
            boolean isSectionExist = removalSectionNameList.contains(x.getKey());

            if (isSectionExist) {
                navSectionComponentHandler.removeSection(x.getKey());
                remove(x.getValue());
            }

            return isSectionExist;
        });

        navSections.lastEntry().getValue().toggleArrow();

        revalidate();
        repaint();
    }
}
