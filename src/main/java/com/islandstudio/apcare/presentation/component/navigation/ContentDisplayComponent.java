package com.islandstudio.apcare.presentation.component.navigation;

import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.PanelView;
import com.islandstudio.apcare.presentation.MainPanel;
import com.islandstudio.apcare.presentation.view.admin.*;
import com.islandstudio.apcare.presentation.view.doctor.DigitalPrescription;
import com.islandstudio.apcare.presentation.view.doctor.LabRequest;
import com.islandstudio.apcare.presentation.view.doctor.LogVitalSigns;
import com.islandstudio.apcare.presentation.view.doctor.PatientMedicalRecord;
import com.islandstudio.apcare.presentation.view.medicalmanager.DepartmentView;
import com.islandstudio.apcare.presentation.view.medicalmanager.SatisticsView;
import com.islandstudio.apcare.presentation.view.medicalmanager.ShiftRosterView;
import com.islandstudio.apcare.presentation.view.patient.PatientAppointment;
import com.islandstudio.apcare.presentation.view.patient.PatientFeedback;
import com.islandstudio.apcare.presentation.view.patient.PatientHome;
import com.islandstudio.apcare.presentation.view.patient.PatientPayment;
import com.islandstudio.apcare.presentation.view.shared.UserProfileView;

import javax.swing.*;
import java.awt.*;

public class ContentDisplayComponent {
    private final MainPanel mainPanel;

    private final JPanel mainContentPanel;
    private final JLayeredPane mainLayeredPane;
    private final NavigationDrawerComponent navigationDrawerComponent;

    public ContentDisplayComponent(MainPanel mainPanel) {
        this.mainPanel = mainPanel;
        this.mainContentPanel = mainPanel.getMainContentPanel();
        this.mainLayeredPane = mainPanel.getMainLayeredPane();
        this.navigationDrawerComponent = mainPanel.getNavigationDrawerComponent();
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
        int mainLayeredPaneWidth =  mainPanel.getMainLayeredPane().getWidth();
        int mainLayeredPaneHeight = mainPanel.getMainLayeredPane().getHeight();

        mainContentPanel.setBounds(NavigationDrawerComponent.COLLAPSED_WIDTH, 0, mainLayeredPaneWidth - NavigationDrawerComponent.COLLAPSED_WIDTH, mainLayeredPaneHeight);
        navigationDrawerComponent.setBounds(0,0, mainLayeredPaneWidth, mainLayeredPaneHeight);

        mainLayeredPane.revalidate();
        mainLayeredPane.repaint();
    }

    public void registerContentView(Role role) {
        switch (role) {
            case ADMIN -> {
                mainContentPanel.add(new AdminHomeView(), PanelView.ADMIN_HOME_VIEW);
                mainContentPanel.add(new UserManagementView(mainPanel), PanelView.USER_MANAGEMENT_VIEW);
                mainContentPanel.add(new MedicalManagerManagementView(mainPanel), PanelView.MEDICAL_MANAGER_MANAGEMENT_VIEW);
                mainContentPanel.add(new DoctorManagementView(mainPanel), PanelView.DOCTOR_MANAGEMENT_VIEW);
                mainContentPanel.add(new PatientManagementView(mainPanel), PanelView.PATIENT_MANAGEMENT_VIEW);
                mainContentPanel.add(new InsuranceCompanyManagementView(mainPanel), PanelView.INSURANCE_COMPANY_MANAGEMENT_VIEW);
                mainContentPanel.add(new RoomManagementView(mainPanel), PanelView.ROOM_MANAGEMENT_VIEW);
                mainContentPanel.add(new UserProfileView(mainPanel), PanelView.USER_PROFILE_VIEW);

                switchContentView(PanelView.ADMIN_HOME_VIEW); // Switch to your default view
            }

            case DOCTOR -> {
                mainContentPanel.add(new DigitalPrescription(), PanelView.DIGITAL_PRESCRIPTION_VIEW);
                mainContentPanel.add(new LabRequest(), PanelView.LAB_REQUEST_VIEW);
                mainContentPanel.add(new LogVitalSigns(), PanelView.LOG_VITAL_SIGNS_VIEW);
                mainContentPanel.add(new PatientMedicalRecord(), PanelView.PATIENT_MEDICAL_RECORD_VIEW);
                mainContentPanel.add(new UserProfileView(mainPanel), PanelView.USER_PROFILE_VIEW);

                switchContentView(PanelView.DIGITAL_PRESCRIPTION_VIEW); // Switch to your default view
            }

            case PATIENT -> {
                mainContentPanel.add(new PatientAppointment(), PanelView.PATIENT_APPOINTMENT_VIEW);
                mainContentPanel.add(new PatientFeedback(), PanelView.PATIENT_FEEDBACK_VIEW);
                mainContentPanel.add(new PatientPayment(), PanelView.PATIENT_PAYMENT_VIEW);
                mainContentPanel.add(new PatientHome(), PanelView.PATIENT_HOME_VIEW);

                mainContentPanel.add(new UserProfileView(mainPanel), PanelView.USER_PROFILE_VIEW);

                switchContentView(PanelView.PATIENT_HOME_VIEW); // Switch to your default view
            }

            case MEDICAL_MANAGER -> {
                mainContentPanel.add(new SatisticsView(), PanelView.STATISTICS_VIEW);
                mainContentPanel.add(new DepartmentView(), PanelView.MEDICAL_MANAGER_DEPARTMENT_VIEW);
                mainContentPanel.add(new ShiftRosterView(), PanelView.SHIFT_ROSTER_VIEW);
                mainContentPanel.add(new UserProfileView(mainPanel), PanelView.USER_PROFILE_VIEW);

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
