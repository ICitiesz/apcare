package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.Gender;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;

public class GenderComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> genderComboBoxField;

    public GenderComboBoxFieldComponent() {
        this(180, 40);
    }

    public GenderComboBoxFieldComponent(int width, int height) {
        this.genderComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Gender"));

        selectionValue.addAll(Arrays.stream(Gender.values()).map(Gender::toString).toList());

        genderComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));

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
    public void setFieldValue(String value) {
        genderComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        genderComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
