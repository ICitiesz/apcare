package com.islandstudio.apcare.presentation.component.navigation;

import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.view.admin.AdminHomeView;
import com.islandstudio.apcare.presentation.view.admin.DoctorManagementView;
import com.islandstudio.apcare.presentation.view.admin.PatientManagementView;
import com.islandstudio.apcare.presentation.view.admin.UserManagementView;
import com.islandstudio.apcare.presentation.view.medicalmanager.DepartmentView;
import com.islandstudio.apcare.presentation.view.medicalmanager.SatisticsView;
import com.islandstudio.apcare.presentation.view.medicalmanager.ShiftRosterView;
import com.islandstudio.apcare.presentation.view.shared.UserProfileView;

import javax.swing.*;
import java.awt.*;

public class ContentDisplayComponent {
    private final MainPanel mainPanelView;

    private final JPanel mainContentPanel;
    private final JLayeredPane mainLayeredPane;
    private final NavigationDrawerComponent navigationDrawerComponent;

    public ContentDisplayComponent(MainPanel mainPanel) {
        this.mainPanelView = mainPanel;
        this.mainContentPanel = mainPanel.getMainContentPanel();
        this.mainLayeredPane = mainPanel.getMainLayeredPane();
        this.navigationDrawerComponent = mainPanel.getNavigationDrawerNewComponent();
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

        mainContentPanel.setBounds(NavigationDrawerComponent.COLLAPSED_WIDTH, 0, mainLayeredPaneWidth - NavigationDrawerComponent.COLLAPSED_WIDTH, mainLayeredPaneHeight);
        navigationDrawerComponent.setBounds(0,0, mainLayeredPaneWidth, mainLayeredPaneHeight);

        mainLayeredPane.revalidate();
        mainLayeredPane.repaint();
    }

    public void registerContentView(Role role) {
        switch (role) {
            case ADMIN -> {
                mainContentPanel.add(new AdminHomeView(), PanelView.ADMIN_HOME_VIEW);
                mainContentPanel.add(new UserManagementView(mainPanelView), PanelView.USER_MANAGEMENT_VIEW);
                mainContentPanel.add(new DoctorManagementView(mainPanelView), PanelView.DOCTOR_MANAGEMENT_VIEW);
                mainContentPanel.add(new PatientManagementView(mainPanelView), PanelView.PATIENT_MANAGEMENT_VIEW);
                mainContentPanel.add(new UserProfileView(mainPanelView), PanelView.USER_PROFILE_VIEW);

                switchContentView(PanelView.ADMIN_HOME_VIEW); // Switch to your default view
            }

            case DOCTOR -> {
                mainContentPanel.add(new UserProfileView(mainPanelView), PanelView.USER_PROFILE_VIEW);
                // TODO: Define your panel here
            }

            case PATIENT -> {
                mainContentPanel.add(new UserProfileView(mainPanelView), PanelView.USER_PROFILE_VIEW);
                // TODO: Define your panel here
            }

            case MEDICAL_MANAGER -> {
                mainContentPanel.add(new SatisticsView(), PanelView.STATISTICS_VIEW);
                mainContentPanel.add(new DepartmentView(), PanelView.MEDICAL_MANAGER_DEPARTMENT_VIEW);
                mainContentPanel.add(new ShiftRosterView(), PanelView.SHIFT_ROSTER_VIEW);
                mainContentPanel.add(new UserProfileView(mainPanelView), PanelView.USER_PROFILE_VIEW);

                switchContentView(PanelView.STATISTICS_VIEW); // Switch to your default view
            }
        }

        navigationDrawerComponent.registerNavigation(role);
        navigationDrawerComponent.updateProfileSectionDetail();
    }

    public <T extends JPanel> void registerNestedContentView(T view, String panelView) {
        mainContentPanel.add(view, panelView);
    }
}
