package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class BloodTypeComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> bloodTypeComboBoxField;

    public BloodTypeComboBoxFieldComponent() {
        this(180, 40);
    }

    public BloodTypeComboBoxFieldComponent(int width, int height) {
        this.bloodTypeComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Blood Type"));

        selectionValue.add("None");

        bloodTypeComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(bloodTypeComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        bloodTypeComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        bloodTypeComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
