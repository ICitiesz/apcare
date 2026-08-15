package com.islandstudio.apcare.presentation.controller;

import com.islandstudio.apcare.constant.view.Action;
import com.islandstudio.apcare.constant.view.ComponentProperty;
import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.presentation.component.navigation.MainPanelComponent;
import com.islandstudio.apcare.presentation.component.navigation.NavDrawerButton;
import com.islandstudio.apcare.presentation.component.navigation.NavDrawerToggleButton;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public final class NavigationController {
    private boolean isNavDrawerToggle = false;

    private final MainPanelComponent mainPanelComponent;
    private final NavDrawerToggleButton navDrawerToggleButton;
    private NavDrawerButton[] navDrawerButtons;

    public NavigationController(MainPanelComponent mainPanelComponent) {
        this.mainPanelComponent = mainPanelComponent;
        this.navDrawerToggleButton = new NavDrawerToggleButton().onToggleMenu((_) -> {
            toggleNavDrawer();
        });

        this.mainPanelComponent.getNavShadePanel().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                toggleNavDrawer();
            }
        });
        this.mainPanelComponent.getNavMenuOptionBar().add(navDrawerToggleButton);
    }

    public void initializeNavDrawerButton(Role role) {
        this.navDrawerButtons = getNavigationByRole(role);

        for (NavDrawerButton contentButton : navDrawerButtons) {
            mainPanelComponent.getNavContentPanel().add(contentButton);
            navDrawerToggleButton.attachPropertyChangeListener(contentButton);
        }
    }

    public boolean isNavDrawerToggle() {
        return isNavDrawerToggle;
    }

    private void toggleNavDrawer() {
        if (isNavDrawerToggle) {
            navDrawerToggleButton.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, isNavDrawerToggle, !isNavDrawerToggle);
            isNavDrawerToggle = false;

            mainPanelComponent.toggleNavDrawerPanel(isNavDrawerToggle);
        } else {
            navDrawerToggleButton.firePropertyChange(ComponentProperty.NAV_DRAWER_TOGGLE_STATUS, isNavDrawerToggle, !isNavDrawerToggle);
            isNavDrawerToggle = true;

            mainPanelComponent.toggleNavDrawerPanel(isNavDrawerToggle);
        }
    }

    private NavDrawerButton[] getNavigationByRole(Role role) {
        ArrayList<NavDrawerButton> navDrawerButtons = new ArrayList<>();

        switch (role) {
            case ADMIN -> {

                navDrawerButtons.add(new NavDrawerButton("User & Account Management", "resources/icons/users3-outline.svg")
                        .onNavContentButtonPressed(Action.RENDER_USER_MANAGEMENT_VIEW, (_) -> {
                            System.out.println("Render user management view");
                        })
                );

                break;
            }
        }

        return navDrawerButtons.toArray(new NavDrawerButton[0]);
    }
}
