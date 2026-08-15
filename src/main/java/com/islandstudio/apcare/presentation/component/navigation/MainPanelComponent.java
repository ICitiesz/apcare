package com.islandstudio.apcare.presentation.component.navigation;

import com.islandstudio.apcare.constant.view.ColorPalette;

import javax.swing.*;
import java.awt.*;

public final class MainPanelComponent {
    public static final int COLLAPSED_WIDTH = 45;
    public static final int EXPANDED_WIDTH = 300;

    private final JMenuBar navMenuOptionBar;
    private final JLayeredPane mainLayeredPane;
    private final JPanel navDrawerPanel;
    private final JPanel navContentPanel;
    private final JPanel navShadePanel;
    private final JPanel mainContentPanel;

    public MainPanelComponent(JMenuBar navMenuOptionBar, JLayeredPane mainLayeredPane, JPanel navDrawerPanel, JPanel navContentPanel, JPanel navShadePanel, JPanel mainContentPanel) {
        this.navMenuOptionBar = navMenuOptionBar;
        this.mainLayeredPane = mainLayeredPane;
        this.navDrawerPanel = navDrawerPanel;
        this.navContentPanel = navContentPanel;
        this.navShadePanel = navShadePanel;
        this.mainContentPanel = mainContentPanel;

        this.mainLayeredPane.setBackground(new Color(255, 0, 0));
        this.mainContentPanel.setBackground(new Color(30, 204, 24));

        configureNavDrawerPanel();
    }

    private void configureNavDrawerPanel() {
        /*
         * Navigation drawer
         * Collapsed max width: 45 (Preferred size)
         * Expanded max width: 300 (Preferred size)
         *  */
        navMenuOptionBar.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        /* Configure nav content panel properties */
        navContentPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        navContentPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.BLACK));

        /* Configure nav shade properties */
        navShadePanel.setBackground(new Color(0, 0, 0, 128));
        navShadePanel.setVisible(false);
        navShadePanel.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        navShadePanel.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
    }

    /**
     * Update all the involves panel boundary
     *
     * @param navDrawerToggleStatus Navigation drawer toggle status
     */
    public void updateAllBoundary(boolean navDrawerToggleStatus) {
        int layeredPaneWidth = mainLayeredPane.getWidth();
        int layeredPaneHeight = mainLayeredPane.getHeight();

        mainContentPanel.setBounds(COLLAPSED_WIDTH, 0, layeredPaneWidth - COLLAPSED_WIDTH, layeredPaneHeight);
        navDrawerPanel.setBounds(0,0, layeredPaneWidth, layeredPaneHeight);
        navContentPanel.setBounds(0, 0, navDrawerToggleStatus ? EXPANDED_WIDTH : COLLAPSED_WIDTH, layeredPaneHeight);

        mainLayeredPane.revalidate();
        mainLayeredPane.repaint();
    }

    /**
     * Toggle the navigation drawer panel
     *
     * @param isNavDrawerToggle Navigation drawer toggle status
     */
    public void toggleNavDrawerPanel(boolean isNavDrawerToggle) {
        int mainLayeredPaneWidth = mainLayeredPane.getWidth();
        int mainLayeredPaneHeight = mainLayeredPane.getHeight();

        if (isNavDrawerToggle) {
            navDrawerPanel.setBounds(0, 0, mainLayeredPaneWidth, mainLayeredPaneHeight);
            navContentPanel.setBounds(0, 0, EXPANDED_WIDTH, mainLayeredPaneHeight);
            navShadePanel.setVisible(true);
        } else {
            navDrawerPanel.setBounds(0, 0, COLLAPSED_WIDTH,  mainLayeredPaneHeight);
            navContentPanel.setBounds(0, 0, COLLAPSED_WIDTH, mainLayeredPaneHeight);
            navShadePanel.setVisible(false);
        }

        navDrawerPanel.revalidate();
        navContentPanel.repaint();
    }

    public JLayeredPane getMainLayeredPane() {
        return mainLayeredPane;
    }

    public JPanel getNavDrawerPanel() {
        return navDrawerPanel;
    }

    public JPanel getNavContentPanel() {
        return navContentPanel;
    }

    public JPanel getNavShadePanel() {
        return navShadePanel;
    }

    public JPanel getMainContentPanel() {
        return mainContentPanel;
    }

    public JMenuBar getNavMenuOptionBar() {
        return navMenuOptionBar;
    }
}
