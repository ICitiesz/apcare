package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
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

public class PasswordFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    public static final int MIN_CHAR_SIZE = 8;
    public static final int MAX_CHAR_SIZE = 64;

    private final JPasswordField passwordField;

    public PasswordFieldComponent() {
        this(280, 40);
    }

    public PasswordFieldComponent(int width, int height) {
        this.passwordField = createPasswordField("Password", width, height);

        passwordField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        AbstractDocument abstractDocument = (AbstractDocument) passwordField.getDocument();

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

        passwordField.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true");

        passwordField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validatePasswordLength();
                validatePasswordChar();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validatePasswordLength();
                validatePasswordChar();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        passwordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateNotBlank();
            }
        });
    }

    private void validatePasswordLength() {
        int passwordLength = getFieldValue().length();

        if (passwordLength > 0 && passwordLength < MIN_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH, "Should be minimum 8 characters");
        } else {
            removeHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH);
        }

        if (passwordLength > MAX_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH, "Maximum password length reached!");
        } else {
            removeHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH);
        }
    }

    private void validateNotBlank() {
        String password = getFieldValue();

        if (password.isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Password is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    private void validatePasswordChar() {
        String password = getFieldValue();

        Pattern specialCharacterPattern = Pattern.compile("^[a-zA-Z0-9 ]+$");
        Pattern digitPattern = Pattern.compile("[0-9]+");
        Pattern alphabeticalPattern = Pattern.compile("(?=.*[a-z])(?=.*[A-Z])");
        Pattern dataDelimiterPattern = Pattern.compile(DataUtil.DATA_DELIMITER + "+");

        if (!password.isBlank() && specialCharacterPattern.matcher(password).find()) {
            addHint(ValidationHintType.PASSWORD_MISSING_SPECIAL_CHARACTER, "Should contains 1 special character");
        } else {
            removeHint(ValidationHintType.PASSWORD_MISSING_SPECIAL_CHARACTER);
        }

        if (!password.isBlank() &&!digitPattern.matcher(password).find()) {
            addHint(ValidationHintType.PASSWORD_MISSING_DIGIT, "Should contains 1 digit");
        } else {
            removeHint(ValidationHintType.PASSWORD_MISSING_DIGIT);
        }

        if (!password.isBlank() && !alphabeticalPattern.matcher(password).find()) {
            addHint(ValidationHintType.PASSWORD_MISSING_UPPERCASE_LOWERCASE_CHARACTER, "Should contains 1 uppercase & lowercase character");
        } else {
            removeHint(ValidationHintType.PASSWORD_MISSING_UPPERCASE_LOWERCASE_CHARACTER);
        }

        if (!password.isBlank() && dataDelimiterPattern.matcher(password).find()) {
            addHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER, "Should not contains invalid character");
        } else {
            removeHint(ValidationHintType.INVALID_USAGE_OF_DATA_DELIMITER);
        }
    }

    @Override
    public String getFieldValue() {
        return new String(passwordField.getPassword());
    }

    @Override
    public void setFieldValue(String value) {
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        passwordField.setText(null);
        removeAllHint();
    }
}
