package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.utils.DataUtil;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.regex.Pattern;

public class InsuranceCompanyNameFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JTextField insuranceCompanyNameField;

    public InsuranceCompanyNameFieldComponent() {
        this(280, 40);
    }

    public InsuranceCompanyNameFieldComponent(int width, int height) {
        this.insuranceCompanyNameField = createTextField("Insurance Company Name", width, height);

        insuranceCompanyNameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateNotEmpty();
            }
        });
        insuranceCompanyNameField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        insuranceCompanyNameField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validateNotEmpty();
                validateInvalidCharacter();
                validateMinLength();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validateNotEmpty();
                validateInvalidCharacter();
                validateMinLength();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
    }

    private void validateNotEmpty() {
        if (getFieldValue().isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Insurance company name is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    private void validateInvalidCharacter() {
        String insuranceCompanyName = getFieldValue();
        Pattern dataDelimiterPattern = Pattern.compile(DataUtil.DATA_DELIMITER + "+");

        if (!insuranceCompanyName.isBlank() && dataDelimiterPattern.matcher(insuranceCompanyName).find()) {
            addHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER, "Should not contains invalid character");
        } else {
            removeHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER);
        }
    }

    private void validateMinLength() {
        String fullName = insuranceCompanyNameField.getText();

        if (!fullName.isBlank() && fullName.length() < 3) {
            addHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH, "Should be minimum of 3 characters");
        } else {
            removeHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH);
        }
    }

    @Override
    public String getFieldValue() {
        return insuranceCompanyNameField.getText().trim();
    }

    @Override
    public void setFieldValue(String value) {
        insuranceCompanyNameField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        insuranceCompanyNameField.setText(null);
        removeAllHint();
    }
}
