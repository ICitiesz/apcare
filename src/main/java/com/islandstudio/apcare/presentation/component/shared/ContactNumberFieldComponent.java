package com.islandstudio.apcare.presentation.component.shared;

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
import java.util.regex.Pattern;

public class ContactNumberFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    public static final int MAX_CHAR_SIZE = 10;

    private final JTextField contactNumberField;

    public ContactNumberFieldComponent() {
        this(280, 40, true);
    }

    public ContactNumberFieldComponent(int width, int height, boolean isRequired) {
        this.contactNumberField = createTextField("Contact No. (Phone)", width, height);

        AbstractDocument abstractDocument = (AbstractDocument) contactNumberField.getDocument();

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

                if (incomingString.isBlank() || !validateNumeric(incomingString)) return;

                int currentStringLength = fb.getDocument().getLength();
                int totalCalculatedLength = currentStringLength - length + incomingString.length();

                /* Allow exceed 1 char to trigger the validation error */
                if (totalCalculatedLength <= MAX_CHAR_SIZE + 1) {
                    super.replace(fb, offset, length, incomingString, attrs);
                }
            }
        });

        contactNumberField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                if (isRequired) {
                    validateNotEmpty();
                }

                validateLength();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                if (isRequired) {
                    validateNotEmpty();
                }

                validateLength();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {

            }
        });

        contactNumberField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!isRequired) return;

                validateNotEmpty();
            }
        });
    }

    private void validateLength() {
        String contactNumber = getFieldValue();

        if (contactNumber.length() > MAX_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH, "Maximum contact number length reached");
        } else {
            removeHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH);
        }
    }

    private boolean validateNumeric(String incomingString) {
        Pattern digitPattern = Pattern.compile("[0-9]+");

        return digitPattern.matcher(incomingString).matches();
    }

    private void validateNotEmpty() {
        if (getFieldValue().isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Contact number required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    @Override
    public String getFieldValue() {
        return contactNumberField.getText();
    }

    @Override
    public void setFieldValue(String value) {
        contactNumberField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        contactNumberField.setText(null);
        removeAllHint();
    }
}
