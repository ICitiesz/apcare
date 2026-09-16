package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;

public class NationalIdFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JTextField nationalIdField;

    public NationalIdFieldComponent() {
        this(280, 40);
    }

    public NationalIdFieldComponent(int width, int height) {
        this.nationalIdField = createTextField("National ID (IC)",width, height);
    }

    @Override
    public String getFieldValue() {
        return "";
    }

    @Override
    public void setFieldValue(String value) {
        nationalIdField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return true;
    }

    @Override
    public void resetComponent() {
        nationalIdField.setText(null);
        removeAllHint();
    }
}
