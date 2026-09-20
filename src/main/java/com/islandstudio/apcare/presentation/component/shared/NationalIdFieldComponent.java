package com.islandstudio.apcare.presentation.component.shared;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.regex.Pattern;

public class NationalIdFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    public static final int MAX_CHAR_SIZE = 12; // Max size without hyphen `-`
    private final JTextField nationalIdField;

    public NationalIdFieldComponent() {
        this(280, 40);
    }

    public NationalIdFieldComponent(int width, int height) {
        this.nationalIdField = createTextField("National ID (IC)", width, height);

        nationalIdField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        AbstractDocument abstractDocument = (AbstractDocument) nationalIdField.getDocument();

        abstractDocument.setDocumentFilter(new DocumentFilter() {
            @Override
            public void insertString(FilterBypass fb, int offset, String incomingString, AttributeSet attr) throws BadLocationException {
                this.replace(fb, offset, offset, incomingString, attr);
            }

            @Override
            public void replace(FilterBypass fb, int offset, int length, String incomingString, AttributeSet attrs) throws BadLocationException {
                if (incomingString == null) {
                    super.replace(fb, offset, length, null, attrs);
                    return;
                }

                if (incomingString.isBlank() || !validateNumeric(incomingString)) return;

                Document document = fb.getDocument();
                int currentStringLength = document.getLength();
                String currentString = document.getText(0, currentStringLength);

                StringBuilder currentStringBuilder = new StringBuilder(currentString);
                currentStringBuilder.replace(offset, offset + length, incomingString); // Combine the current string with the incoming string

                String filteredDigits = filterDigits(currentStringBuilder.toString());
                String formattedString = formatVisual(filteredDigits.substring(0, Math.min(filteredDigits.length(), MAX_CHAR_SIZE))); // Format the string for visual representation

                int currentCaretPosition = nationalIdField.getCaretPosition();

                super.replace(fb, 0, currentStringLength, formattedString, attrs);

                if (length >= 0 && currentCaretPosition != formattedString.length() - 1) {
                    if (currentCaretPosition == 6 || currentCaretPosition == 9) {
                        nationalIdField.setCaretPosition(Math.min(currentCaretPosition + 2, formattedString.length()));
                    } else {
                        nationalIdField.setCaretPosition(Math.min(currentCaretPosition + 1, formattedString.length()));
                    }
                } else {
                    nationalIdField.setCaretPosition(formattedString.length());
                }
            }

            @Override
            public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
                Document document = fb.getDocument();
                String currentString = document.getText(0, document.getLength());

                if (currentString.charAt(offset) == '-') {
                    super.remove(fb, offset - 1, length);
                } else {
                    super.remove(fb, offset, length);
                }

                currentString = document.getText(0, document.getLength()).replaceAll("[^0-9]", "");

                this.replace(fb, 0, document.getLength(), currentString, null);
            }

            private String filterDigits(String value) {
                return value.replaceAll("[^0-9]", "");
            }

            private String formatVisual(String value) {
                StringBuilder formattedStringBuilder = new StringBuilder(value);

                int valueLength = value.length();

                /* Format for visual: YYMMDD-##-#### */
                if (valueLength > 6) {
                    formattedStringBuilder.insert(6, "-");
                }

                if (valueLength > 8) {
                    formattedStringBuilder.insert(9, "-");
                }

                return formattedStringBuilder.toString();
            }
        });

        abstractDocument.addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validateNotBlank();
                validateNationalId();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validateNotBlank();
                validateNationalId();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
            }
        });

        nationalIdField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateNotBlank();
                validateNationalId();
            }
        });
    }

    private boolean validateNumeric(String incomingString) {
        Pattern digitPattern = Pattern.compile("[0-9]+");

        return digitPattern.matcher(incomingString).matches();
    }

    private void validateNotBlank() {
        String nationalId = getFieldValue();

        if (nationalId.isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "National ID is required");
        } else{
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    private void validateNationalId() {
        String nationalId = getFieldValue();

        if (!nationalId.isEmpty() && nationalId.length() < MAX_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH, "National ID should be 12 digits");
        } else {
            removeHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH);
        }
    }

    @Override
    public String getFieldValue() {
        return nationalIdField.getText().replace("-", "").trim();
    }

    @Override
    public void setFieldValue(String value) {
        nationalIdField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        nationalIdField.setText(null);
        removeAllHint();
    }
}
