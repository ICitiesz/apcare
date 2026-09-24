package com.islandstudio.apcare.presentation.component.shared;

import com.islandstudio.apcare.presentation.component.ResettableComponent;

import javax.swing.*;
import javax.swing.text.DefaultFormatterFactory;
import javax.swing.text.NumberFormatter;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

public class BaseConsultationRateFieldComponent extends ValidatableFieldComponent<Double> implements ResettableComponent {
    private final JFormattedTextField baseConsultationRateField;

    public BaseConsultationRateFieldComponent() {
        this(180, 40);
    }

    public BaseConsultationRateFieldComponent(int width, int height) {
        this.baseConsultationRateField = createFormattedTextField(width, height);

        NumberFormatter currencyNumberFormatter = new NumberFormatter(NumberFormat.getCurrencyInstance(Locale.of("en", "MY"))); // in RM format

        currencyNumberFormatter.setValueClass(Double.class);
        currencyNumberFormatter.setMinimum(0.0);
        currencyNumberFormatter.setAllowsInvalid(false);
        baseConsultationRateField.setFormatterFactory(new DefaultFormatterFactory(currencyNumberFormatter));
        baseConsultationRateField.setValue(0.0);
    }

    @Override
    public Double getFieldValue() {
        return (Double) Objects.requireNonNull(baseConsultationRateField.getValue());
    }

    public void setBaseConsultationRateFieldEditable(boolean editable) {
        baseConsultationRateField.setEditable(editable);
    }

    @Override
    public void setFieldValue(Double value) {
        baseConsultationRateField.setValue(value);
    }

    @Override
    public boolean isFieldValid() {
        return isHintEmpty();
    }

    @Override
    public void resetComponent() {
        baseConsultationRateField.setValue(0.0);
        removeAllHint();
    }
}
