package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class CurrencyFieldComponent extends ValidatableFieldComponent<Double> implements ResettableComponent {
    private final JFormattedTextField currencyField;

    public CurrencyFieldComponent() {
        this(180, 40, SwingConstants.RIGHT);
    }

    public CurrencyFieldComponent(int width, int height) {
        this(width, height, SwingConstants.RIGHT);
    }

    public CurrencyFieldComponent(int width, int height, int horizontalAlignment) {
        this.currencyField = createFormattedTextField(width, height);

        NumberFormatter currencyNumberFormatter = new NumberFormatter(NumberFormat.getCurrencyInstance(Locale.of("en", "MY"))); // in RM format

        currencyNumberFormatter.setValueClass(Double.class);
        currencyNumberFormatter.setMinimum(0.0);
        currencyNumberFormatter.setAllowsInvalid(false);
        currencyField.setFormatterFactory(new DefaultFormatterFactory(currencyNumberFormatter));
        currencyField.setValue(0.0);
        currencyField.setHorizontalAlignment(horizontalAlignment);
    }

    public void onFieldValueUpdate(Runnable action) {
        currencyField.addPropertyChangeListener("value", _ -> action.run());
    }

    @Override
    public Double getFieldValue() {
        return (Double) Objects.requireNonNull(currencyField.getValue());
    }

    public void setCurrencyFieldEditable(boolean editable) {
        currencyField.setEditable(editable);
    }

    @Override
    public void setFieldValue(Double value) {
        currencyField.setValue(value);
    }

    @Override
    public boolean isFieldValid() {
        return isHintEmpty();
    }

    @Override
    public void resetComponent() {
        currencyField.setValue(0.0);
        removeAllHint();
    }
}
