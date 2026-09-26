package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.constant.Role;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

public class RoleComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> roleComboBoxField;

    public RoleComboBoxFieldComponent() {
        this(180, 40);
    }

    public RoleComboBoxFieldComponent(int width, int height) {
        this.roleComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Role"));

        selectionValue.addAll(Arrays.stream(Role.values()).map(Role::toString).toList());

        roleComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));

        roleComboBoxField.addItemListener(_ -> validateGenderSelected());
        roleComboBoxField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateGenderSelected();
            }
        });
    }

    private void validateGenderSelected() {
        if (roleComboBoxField.getSelectedIndex() == 0 && Objects.equals(roleComboBoxField.getSelectedItem(), "Select Role")) {
            addHint(ValidationHintType.EMPTY_VALUE, "Role is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    public boolean isEmailRequired() {
        boolean isNonSelected = roleComboBoxField.getSelectedIndex() == 0 && Objects.equals(roleComboBoxField.getSelectedItem(), "Select Role");
        boolean isPatientSelected = Objects.equals(roleComboBoxField.getSelectedItem(), Role.PATIENT.toString());

        return !isNonSelected && !isPatientSelected;
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(roleComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        roleComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        roleComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
