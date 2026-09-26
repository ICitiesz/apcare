package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.InsuranceCompany;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class InsuranceCompanyComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> insuranceCompanyComboBoxField;

    public InsuranceCompanyComboBoxFieldComponent() {
        this(180, 40);
    }

    public InsuranceCompanyComboBoxFieldComponent(int width, int height) {
        this.insuranceCompanyComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Unassigned"));

        insuranceCompanyComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    public void loadInsuranceCompanyOption() {
        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Unassigned"));
        List<String> allInsuranceCompanies = AppContext.getContext().getInsuranceCompanyPersistenceHandler().getAll()
                .stream()
                .map(InsuranceCompany::getName)
                .toList();

        selectionValue.addAll(allInsuranceCompanies);
        insuranceCompanyComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));
    }

    @Override
    public String getFieldValue() {
        if (insuranceCompanyComboBoxField.getSelectedIndex() == 0 && Objects.equals(insuranceCompanyComboBoxField.getSelectedItem(), "Unassigned")) {
            return null;
        }

        return Objects.requireNonNull(insuranceCompanyComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        if (value == null) {
            insuranceCompanyComboBoxField.setSelectedItem("Unassigned");
            return;
        }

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
