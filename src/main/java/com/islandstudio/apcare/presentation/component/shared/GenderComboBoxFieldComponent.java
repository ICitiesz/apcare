package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.view.ValidationHintType;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.Objects;

public class GenderComboBoxFieldComponent extends ValidatableFieldComponent<String> {
    private final JComboBox<String> genderComboBoxField;

    public GenderComboBoxFieldComponent() {
        this.genderComboBoxField = createComboBoxField(180, 40);

        genderComboBoxField.setModel(new DefaultComboBoxModel<>(new String[]{"Select Gender", Gender.MALE.toString(), Gender.FEMALE.toString()}));
        genderComboBoxField.addItemListener(_ -> validateGenderSelected());
        genderComboBoxField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateGenderSelected();
            }
        });
    }

    private void validateGenderSelected() {
        if (genderComboBoxField.getSelectedIndex() == 0 && Objects.equals(genderComboBoxField.getSelectedItem(), "Select Gender")) {
            addHint(ValidationHintType.EMPTY_VALUE, "Gender is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(genderComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }
}
