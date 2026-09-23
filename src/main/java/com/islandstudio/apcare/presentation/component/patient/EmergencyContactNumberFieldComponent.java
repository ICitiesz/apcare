package com.islandstudio.apcare.presentation.component.patient;

import com.formdev.flatlaf.FlatClientProperties;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.text.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.regex.Pattern;

public class EmergencyContactNumberFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    public static final int MAX_CHAR_SIZE = 12;
    public static final int MIN_CHAR_SIZE = 9;

    private final JTextField emergencyContactNumberField;

    public EmergencyContactNumberFieldComponent() {
        this(280, 40, true);
    }

    public EmergencyContactNumberFieldComponent(int width, int height, boolean isRequired) {
        this.emergencyContactNumberField = createTextField("Emergency Contact No. (Phone)", width, height);

        emergencyContactNumberField.putClientProperty(FlatClientProperties.STYLE, "arc: 15");

        AbstractDocument abstractDocument = (AbstractDocument) emergencyContactNumberField.getDocument();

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

                if (currentStringLength == 0 || offset == 0 && length == currentStringLength) {
                    if (!incomingString.startsWith("6")) {
                        incomingString = "6" + incomingString; // Prepend '6' to the first digit
                    }
                } else if (offset < 2) {
                    length = Math.max(0, length - (2 - offset)); // Adjust length to avoid removing the first two digits
                    offset = 2;
                }

                StringBuilder currentStringBuilder = new StringBuilder(currentString);
                currentStringBuilder.replace(offset, offset + length, incomingString); // Combine the current string with the incoming string

                String filteredDigits = filterDigits(currentStringBuilder.toString());
                String formattedString = formatVisual(filteredDigits.substring(0, Math.min(filteredDigits.length(), MAX_CHAR_SIZE + 1))); // Format the string for visual representation

                super.replace(fb, 0, currentStringLength, formattedString, attrs);
            }

            @Override
            public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
                Document document = fb.getDocument();
                String currentString = document.getText(0, document.getLength());

                if (currentString.charAt(offset) == '-' || currentString.charAt(offset) == ' ') {
                    super.remove(fb, offset - 1, length);
                } else if (currentString.length() <= 3) {
                    super.remove(fb, 0, currentString.length());
                } else if (offset < 2 && length < currentString.length()) {
                    return;
                } else {
                    super.remove(fb, offset, length);
                }

                currentString = document.getText(0, document.getLength()).replaceAll("[^0-9]", "");

                this.replace(fb, 0, document.getLength(), currentString, null);
            }

            private String filterDigits(String inputValue) {
                return inputValue.replaceAll("[^0-9]", "");
            }

            private String formatVisual(String value) {
                /* Format for visual: +60 1#-#### #### */
                StringBuilder formattedStringBuilder = new StringBuilder(value);

                int valueLength = value.length();

                if (valueLength > 0) {
                    formattedStringBuilder.insert(0, "+");
                }

                if (valueLength > 2) {
                    formattedStringBuilder.insert(3, " ");
                }

                if (valueLength > 4) {
                    formattedStringBuilder.insert(6, "-");
                }

                if (valueLength > 8) {
                    formattedStringBuilder.insert(11, " ");
                }

                return formattedStringBuilder.toString();
            }
        });

        emergencyContactNumberField.getDocument().addDocumentListener(new DocumentListener() {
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

        emergencyContactNumberField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                if (!isRequired) return;

                validateNotEmpty();
            }
        });
    }

    private void validateLength() {
        String contactNumber = getFieldValue();

        if (contactNumber.length() >= MAX_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH, "Maximum emergency contact number length reached");
        } else {
            removeHint(ValidationHintType.INVALID_MAX_VALUE_LENGTH);
        }

        if (!contactNumber.isBlank() && contactNumber.length() < MIN_CHAR_SIZE) {
            addHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH, "Emergency contact number should be minimum 9 digits");
        } else {
            removeHint(ValidationHintType.INVALID_MIN_VALUE_LENGTH);
        }
    }

    private boolean validateNumeric(String incomingString) {
        Pattern digitPattern = Pattern.compile("[0-9]+");

        return digitPattern.matcher(incomingString).matches();
    }

    private void validateNotEmpty() {
        if (getFieldValue().isBlank()) {
            addHint(ValidationHintType.EMPTY_VALUE, "Emergency contact number required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    @Override
    public String getFieldValue() {
        String filteredDigits = emergencyContactNumberField.getText().replaceAll("[^0-9]", "").trim();

        if (filteredDigits.length() > 2) {
            filteredDigits = filteredDigits.substring(1);
        }

        return filteredDigits;
    }

    @Override
    public void setFieldValue(String value) {
        emergencyContactNumberField.setText(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().isBlank() && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        emergencyContactNumberField.setText(null);
        removeAllHint();
    }
}
