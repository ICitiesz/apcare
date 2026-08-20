package com.islandstudio.apcare.presentation.component.navigation;

import com.formdev.flatlaf.extras.FlatSVGIcon;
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

public class NavigationDrawerComponent {
    public static final int COLLAPSED_WIDTH = 50;
    public static final int EXPANDED_WIDTH = 300;

    private boolean isNavDrawerToggle = false;

    private final MainPanel mainPanelView;
    private final NavigationDrawerToggleButton navDrawerToggleBtn;
    private final NavigationDrawerButton[] navDrawerButtons;

    private final JPanel navDrawerPanel;
    private final JPanel navContentPanel;
    private final JPanel navShadedPanel;

    public NavigationDrawerComponent(MainPanel mainPanel, Role role) {
        this.mainPanelView = mainPanel;
        this.navDrawerToggleBtn = new NavigationDrawerToggleButton();
        this.navDrawerButtons = getNavigationByRole(role);

        this.navDrawerPanel = mainPanel.getNavDrawerPanel();
        this.navContentPanel = mainPanel.getNavContentPanel();
        this.navShadedPanel = mainPanel.getNavShadePanel();

        /* TEST BLOCK START */
        FlatSVGIcon brandIcon = new FlatSVGIcon("resources/icons/hospital.svg", 38, 38);
        JPanel brandPanel = new JPanel();
        JLabel brandLabel = new JLabel("APCare", brandIcon, SwingConstants.LEFT);

        brandLabel.setIconTextGap(20);

        String currentFontName = brandLabel.getFont().getFontName();

        brandLabel.setBorder(BorderFactory.createEmptyBorder(20, 5, 0, 30));

        brandLabel.setFont(new Font(currentFontName, Font.BOLD, 30));
        brandPanel.add(brandLabel);

        this.navContentPanel.add(brandLabel);
        this.navContentPanel.add(Box.createVerticalStrut(15));
        this.navContentPanel.add(new JSeparator());
        this.navContentPanel.add(Box.createVerticalStrut(15));


        /* TEST BLOCK END */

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
        this.navContentPanel.setBackground(ColorPalette.FOREST_GRAPHITE);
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
            navContentPanel.setPreferredSize(new Dimension(COLLAPSED_WIDTH, mainLayeredPaneHeight));
            navShadedPanel.setVisible(false);
        } else {
            isNavDrawerToggle = true;
            navDrawerToggleBtn.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, false, true);

            navDrawerPanel.setBounds(0, 0, mainLayeredPaneWidth, mainLayeredPaneHeight);
            navContentPanel.setPreferredSize(new Dimension(EXPANDED_WIDTH, mainLayeredPaneHeight));
            navShadedPanel.setVisible(true);
        }

        navDrawerPanel.revalidate();
        navDrawerPanel.repaint();
    }

    private NavigationDrawerButton[] getNavigationByRole(Role role) {
        ArrayList<NavigationDrawerButton> navDrawerButtons = new ArrayList<>();

        switch (role) {
            case ADMIN -> {
                navDrawerButtons.add(new NavigationDrawerButton("Home", "resources/icons/home6-outline.svg")
                        .onNavContentButtonPressed(Action.RENDER_ADMIN_HOME_VIEW, (_)
                                -> mainPanelView.getContentDisplayComponent().switchContentView(PanelView.ADMIN_HOME_VIEW))
                );

                navDrawerButtons.add(new NavigationDrawerButton("Users", "resources/icons/users3-outline.svg")
                        .onNavContentButtonPressed(Action.RENDER_USER_MANAGEMENT_VIEW, (_)
                                -> mainPanelView.getContentDisplayComponent().switchContentView(PanelView.USER_MANAGEMENT_VIEW))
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
