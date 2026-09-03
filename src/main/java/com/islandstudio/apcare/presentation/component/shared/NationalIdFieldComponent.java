package com.islandstudio.apcare.presentation.component.shared;

import javax.swing.*;

public class NationalIdFieldComponent extends ValidatableFieldComponent<String> {
    private final JTextField nationalIdField;

    public NationalIdFieldComponent() {
        this.nationalIdField = createTextField("National ID (IC)",280, 40);
    }

    @Override
    public String getFieldValue() {
        return "";
    }

    @Override
    public boolean isFieldValid() {
        return true;
    }
}
