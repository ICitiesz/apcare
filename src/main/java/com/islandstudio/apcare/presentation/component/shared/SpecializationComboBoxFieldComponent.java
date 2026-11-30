package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.Specialization;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

public class SpecializationComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> specializationComboBoxField;

    public SpecializationComboBoxFieldComponent() {
        this(180, 40);
    }

    public SpecializationComboBoxFieldComponent(int width, int height) {
        this.specializationComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Unassigned"));

        selectionValue.addAll(Arrays.stream(Specialization.values()).map(Specialization::toString).toList());

        specializationComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    @Override
    public String getFieldValue() {
        if (specializationComboBoxField.getSelectedIndex() == 0 && Objects.equals(specializationComboBoxField.getSelectedItem(), "Unassigned")) {
            return null;
        }

        return Objects.requireNonNull(specializationComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        if (value == null) {
            specializationComboBoxField.setSelectedItem("Unassigned");
            return;
        }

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
