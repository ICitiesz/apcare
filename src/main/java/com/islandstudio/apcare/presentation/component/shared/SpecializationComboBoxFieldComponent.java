package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class SpecializationComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> specializationComboBoxField;

    public SpecializationComboBoxFieldComponent() {
        this(180, 40);
    }

    public SpecializationComboBoxFieldComponent(int width, int height) {
        this.specializationComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Specialization"));

        selectionValue.add("None");

        specializationComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(specializationComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        specializationComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        specializationComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
