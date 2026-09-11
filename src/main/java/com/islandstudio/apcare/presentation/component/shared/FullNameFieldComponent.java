package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class FullNameFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JTextField fullNameField;

    public FullNameFieldComponent() {
        this(280, 40);
    }

    public FullNameFieldComponent(int width, int height) {
        this.fullNameField = createTextField("Full Name as per IC", width, height);

        fullNameField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validationFullNameNotEmpty();
            }
        });

        fullNameField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validationFullNameNotEmpty();
                validateFullNameMinLength();
                validateAlphabetical();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validationFullNameNotEmpty();
                validateFullNameMinLength();
                validateAlphabetical();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
    }

    private void validationFullNameNotEmpty() {
        if (fullNameField.getText().isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Full name required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    private void validateFullNameMinLength() {
        String fullName = fullNameField.getText();

        if (!fullName.isBlank() && fullName.length() < 3) {
            addHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH, "Should be minimum of 3 characters");
        } else {
            removeHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH);
        }
    }

    private void validateAlphabetical() {
        String alphabeticRegexMatch = "[a-zA-Z ]+";
        String fullName = fullNameField.getText();

        if (!fullName.isBlank() && !fullName.matches(alphabeticRegexMatch)) {
            addHint(ValidationHintType.INVALID_VALUE_TYPE, "Should be in alphabetical");
        } else {
            removeHint(ValidationHintType.INVALID_VALUE_TYPE);
        }
    }

    @Override
    public String getFieldValue() {
        return fullNameField.getText().trim();
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        fullNameField.setText(null);
        removeAllHint();
    }
}
