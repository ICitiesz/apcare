package com.islandstudio.apcare.presentation.component.navigation;

import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.view.admin.UserManagementView;

import javax.swing.*;
import java.awt.*;

public class ContentDisplayComponent {
    private final MainPanel mainPanelView;

    private final JPanel mainContentPanel;
    private final JLayeredPane mainLayeredPane;
    private final JPanel navDrawerPanel;
    private final JPanel navContentPanel;

    public ContentDisplayComponent(MainPanel mainPanel) {
        this.mainPanelView = mainPanel;
        this.mainContentPanel = mainPanel.getMainContentPanel();
        this.mainLayeredPane = mainPanel.getMainLayeredPane();
        this.navDrawerPanel = mainPanel.getNavDrawerPanel();
        this.navContentPanel = mainPanel.getNavContentPanel();
    }

    public void switchContentView(String contentViewName) {
        if (!(mainContentPanel.getLayout() instanceof CardLayout cardLayout)) return;

        cardLayout.show(mainContentPanel, contentViewName);
    }

    /**
     * Update all the involves panel boundary
     *
     */
    public void updateBoundary() {
        int mainLayeredPaneWidth =  mainPanelView.getMainLayeredPane().getWidth();
        int mainLayeredPaneHeight = mainPanelView.getMainLayeredPane().getHeight();

        mainContentPanel.setBounds(NavigationComponent.COLLAPSED_WIDTH, 0, mainLayeredPaneWidth - NavigationComponent.COLLAPSED_WIDTH, mainLayeredPaneHeight);
        navDrawerPanel.setBounds(0,0, mainLayeredPaneWidth, mainLayeredPaneHeight);
        navContentPanel.setBounds(0, 0, mainPanelView.getNavigationComponent().isNavDrawerToggle() ? NavigationComponent.EXPANDED_WIDTH : NavigationComponent.COLLAPSED_WIDTH, mainLayeredPaneHeight);

        mainLayeredPane.revalidate();
        mainLayeredPane.repaint();
    }

    public void registerContentView(Role role) {
        switch (role) {
            case ADMIN -> {
                mainContentPanel.add(new UserManagementView(), PanelView.USER_ACCOUNT_MANAGEMENT_VIEW);

                break;
            }
        }
    }
}
