package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.AbstractDocument;
import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

import static com.islandstudio.apcare.presentation.component.shared.PasswordFieldComponent.MAX_CHAR_SIZE;

public class ConfirmPasswordFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private PasswordFieldComponent passwordFieldComponent = null;
    private final JPasswordField confirmPasswordField;

    public ConfirmPasswordFieldComponent() {
        this(280, 40);
    }

    public ConfirmPasswordFieldComponent(int width, int height) {
        this.confirmPasswordField = createPasswordField("Confirm Password", width, height);

        confirmPasswordField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        AbstractDocument abstractDocument = (AbstractDocument) confirmPasswordField.getDocument();

        abstractDocument.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String incomingString, AttributeSet attr) throws BadLocationException {
                if (incomingString.isBlank()) return;

                int currentStringLength = fb.getDocument().getLength();

                if ((currentStringLength + incomingString.length()) <= MAX_CHAR_SIZE) {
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

                if (totalCalculatedLength <= MAX_CHAR_SIZE) {
                    super.replace(fb, offset, length, incomingString, attrs);
                }
            }
        });

        confirmPasswordField.putClientProperty(FlatClientProperties.STYLE, "showRevealButton: true");

        confirmPasswordField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validateNotBlank();
                validateSamePassword();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validateNotBlank();
                validateSamePassword();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        confirmPasswordField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateNotBlank();
            }
        });
    }

    public void setPasswordFieldComponent(PasswordFieldComponent passwordFieldComponent) {
        this.passwordFieldComponent = passwordFieldComponent;
    }

    private void validateSamePassword() {
        if (passwordFieldComponent == null) {
            throw new NullPointerException("The parent password field component is null!");
        }

        String password = passwordFieldComponent.getFieldValue();

        if (password.isBlank() || getFieldValue().isBlank()) return;

        if (!getFieldValue().equals(password)) {
            addHint(ValidationHintType.CONFIRM_PASSWORD_NOT_EQUAL, "Confirm password is not same");
        } else {
            removeHint(ValidationHintType.CONFIRM_PASSWORD_NOT_EQUAL);
        }
    }

    private void validateNotBlank() {
        String password = getFieldValue();

        if (password.isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Confirm password is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    @Override
    public String getFieldValue() {
        return new String(confirmPasswordField.getPassword());
    }

    @Override
    public void setFieldValue(String value) {
        confirmPasswordField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        confirmPasswordField.setText(null);
        removeAllHint();
    }
}
