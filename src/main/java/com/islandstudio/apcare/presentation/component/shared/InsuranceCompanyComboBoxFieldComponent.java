package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

public class InsuranceCompanyComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> insuranceCompanyComboBoxField;

    public InsuranceCompanyComboBoxFieldComponent() {
        this(180, 40);
    }

    public InsuranceCompanyComboBoxFieldComponent(int width, int height) {
        this.insuranceCompanyComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Insurance Company"));

        selectionValue.add("None");

        insuranceCompanyComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(insuranceCompanyComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        insuranceCompanyComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        insuranceCompanyComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
