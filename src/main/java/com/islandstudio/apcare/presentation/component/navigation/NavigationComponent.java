package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.Action;
import com.islandstudio.apcare.constant.view.ColorPalette;
import com.islandstudio.apcare.constant.view.ComponentProperty;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainFrame;
import com.islandstudio.apcare.presentation.MainPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class NavigationComponent {
    public static final int COLLAPSED_WIDTH = 45;
    public static final int EXPANDED_WIDTH = 300;

    private boolean isNavDrawerToggle = false;

    private final MainPanel mainPanelView;
    private final NavigationDrawerToggleButton navDrawerToggleBtn;
    private final NavigationDrawerButton[] navDrawerButtons;

    private final JPanel navDrawerPanel;
    private final JPanel navContentPanel;
    private final JPanel navShadedPanel;

    public NavigationComponent(MainPanel mainPanel, Role role) {
        this.mainPanelView = mainPanel;
        this.navDrawerToggleBtn = new NavigationDrawerToggleButton();
        this.navDrawerButtons = getNavigationByRole(role);

        this.navDrawerPanel = mainPanel.getNavDrawerPanel();
        this.navContentPanel = mainPanel.getNavContentPanel();
        this.navShadedPanel = mainPanel.getNavShadePanel();

        /* Navigation content button registration */
        for (NavigationDrawerButton contentButton : navDrawerButtons) {
            this.navContentPanel.add(contentButton);
            this.navDrawerToggleBtn.attachPropertyChangeListener(contentButton);
        }

        /*
         * Navigation drawer
         * Collapsed max width: 45 (Preferred size)
         * Expanded max width: 300 (Preferred size)
         *  */
        this.navDrawerToggleBtn.onToggle(this::toggleNavDrawerPanel);
        this.mainPanelView.getNavMenuOptionBar().setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        this.mainPanelView.getNavMenuOptionBar().add(navDrawerToggleBtn);

        /* Configure nav content panel properties */
        this.navContentPanel.setBackground(ColorPalette.LIGHT_NAVY_BLUE);
        this.navContentPanel.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Color.BLACK));

        /* Configure nav shade properties */
        this.navShadedPanel.setBackground(new Color(0, 0, 0, 128));
        this.navShadedPanel.setVisible(false);
        this.navShadedPanel.setPreferredSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.navShadedPanel.setMinimumSize(new Dimension(Short.MAX_VALUE, Short.MAX_VALUE));
        this.navShadedPanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleNavDrawerPanel();
            }
        });
    }

    /**
     * Toggle the navigation drawer panel
     *
     */
    private void toggleNavDrawerPanel() {
        int mainLayeredPaneWidth =  mainPanelView.getMainLayeredPane().getWidth();
        int mainLayeredPaneHeight = mainPanelView.getMainLayeredPane().getHeight();

        if (isNavDrawerToggle) {
            isNavDrawerToggle = false;
            navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, true, false);

            navDrawerPanel.setBounds(0, 0, COLLAPSED_WIDTH,  mainLayeredPaneHeight);
            navContentPanel.setBounds(0, 0, COLLAPSED_WIDTH, mainLayeredPaneHeight);
            navShadedPanel.setVisible(false);
        } else {
            //navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, !isNavDrawerToggle, isNavDrawerToggle);
            isNavDrawerToggle = true;
            navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, false, true);

            navDrawerPanel.setBounds(0, 0, mainLayeredPaneWidth, mainLayeredPaneHeight);
            navContentPanel.setBounds(0, 0, EXPANDED_WIDTH, mainLayeredPaneHeight);
            navShadedPanel.setVisible(true);
        }

        navDrawerPanel.revalidate();
        navDrawerPanel.repaint();
    }

    private NavigationDrawerButton[] getNavigationByRole(Role role) {
        ArrayList<NavigationDrawerButton> navDrawerButtons = new ArrayList<>();

        switch (role) {
            case ADMIN -> {

                navDrawerButtons.add(new NavigationDrawerButton("User & Account Management", "resources/icons/users3-outline.svg")
                        .onNavContentButtonPressed(Action.RENDER_USER_MANAGEMENT_VIEW, (_) -> {
                            mainPanelView.getContentDisplayComponent().switchContentView(PanelView.USER_ACCOUNT_MANAGEMENT_VIEW);
                        })
                );

                break;
            }
        }

        return navDrawerButtons.toArray(new NavigationDrawerButton[0]);
    }

    public void toggleNavMenuOptionBar(MainFrame mainFrame) {
        mainFrame.setJMenuBar(mainPanelView.getNavMenuOptionBar());

        UIManager.put("TitlePane.noIconLeftGap", 0);
        UIManager.put("TitlePane.menuBarTitleGap", 10);

        FlatMacDarkLaf.updateUI();

        mainFrame.revalidate();
        mainFrame.repaint();
    }

    public NavigationDrawerToggleButton getNavDrawerToggleBtn() {
        return navDrawerToggleBtn;
    }

    public boolean isNavDrawerToggle() {
        return isNavDrawerToggle;
    }
}
