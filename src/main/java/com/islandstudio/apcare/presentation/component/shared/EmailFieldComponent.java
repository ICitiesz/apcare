package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.admin.RoleComboBoxFieldComponent;
import com.islandstudio.apcare.utils.DataUtil;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.regex.Pattern;

public class EmailFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    public static final int MAX_CHAR_SIZE = 254;

    private final JTextField emailField;
    private RoleComboBoxFieldComponent roleComboBoxFieldComponent;
    private boolean isEmailRequired;

    public EmailFieldComponent() {
        this(280, 40);
    }

    public EmailFieldComponent(int width, int height) {
        this.emailField = createTextField("Email", width, height);

        AbstractDocument abstractDocument = (AbstractDocument) emailField.getDocument();

        abstractDocument.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String incomingString, AttributeSet attr) throws BadLocationException {
                if (incomingString.isBlank()) return;

                int currentStringLength = fb.getDocument().getLength();

                /* Allow exceed 1 char to trigger the validation error */
                if ((currentStringLength + incomingString.length()) <= MAX_CHAR_SIZE + 1) {
                    super.insertString(fb, offset, incomingString, attr);
                }
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String incomingString, AttributeSet attrs) throws BadLocationException {
                if (incomingString == null) {
                    super.replace(fb, offset, length, null, attrs);
                    return;
                }

                if (incomingString.isBlank()) return;

                int currentStringLength = fb.getDocument().getLength();
                int totalCalculatedLength = currentStringLength - length + incomingString.length();

                /* Allow exceed 1 char to trigger the validation error */
                if (totalCalculatedLength <= MAX_CHAR_SIZE + 1) {
                    super.replace(fb, offset, length, incomingString, attrs);
                }
            }
        });

        emailField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validationNotEmpty();
                validateFormat();
            }
        });

        emailField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validationNotEmpty();
                validateFormat();
                validateMaxLength();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validationNotEmpty();
                validateFormat();
                validateMaxLength();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });
    }

    public void setEmailRequired(boolean isEmailRequired) {
        this.isEmailRequired = isEmailRequired;
    }

    public void setRoleComboBoxFieldComponent(RoleComboBoxFieldComponent roleComboBoxFieldComponent) {
        this.roleComboBoxFieldComponent = roleComboBoxFieldComponent;
    }

    private void validationNotEmpty() {
        boolean isRequired = isEmailRequired || (roleComboBoxFieldComponent != null && roleComboBoxFieldComponent.isEmailRequired());

        if (isRequired && getFieldValue().isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Email required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    private void validateMaxLength() {
        if (getFieldValue().length() > MAX_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH, "Maximum email length reached!");
        } else {
            removeHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH);
        }
    }

    private void validateFormat() {
        String email = getFieldValue();

        Pattern emailPattern = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
        Pattern dataDelimiterPattern = Pattern.compile(DataUtil.DATA_DELIMITER + "+");

        if (!email.isBlank() && !emailPattern.matcher(email).matches()) {
            addHint(ValidationHintType.INVALID_VALUE_TYPE, "Invalid email format");
        } else {
            removeHint(ValidationHintType.INVALID_VALUE_TYPE);
        }

        if (!email.isBlank() && dataDelimiterPattern.matcher(email).find()) {
            addHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER, "Should not contains invalid character");
        } else {
            removeHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER);
        }
    }

    @Override
    public String getFieldValue() {
        return emailField.getText().trim();
    }

    @Override
    public void setFieldValue(String value) {
        emailField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        boolean isRequired = isEmailRequired || (roleComboBoxFieldComponent != null && roleComboBoxFieldComponent.isEmailRequired());

        if (isRequired && getFieldValue().isBlank()) {
            return false;
        } else return isHintEmpty();
    }

    @Override
    public void resetComponent() {
        emailField.setText(null);
        removeAllHint();
    }
}
