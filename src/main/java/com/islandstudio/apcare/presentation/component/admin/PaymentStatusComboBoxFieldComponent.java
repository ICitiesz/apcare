package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.constant.PaymentStatus;
import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Objects;
import java.util.function.Consumer;

public class PaymentStatusComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> paymentStatusComboBoxField;

    public PaymentStatusComboBoxFieldComponent() {
        this(180, 40);
    }

    public PaymentStatusComboBoxFieldComponent(int width, int height) {
        this.paymentStatusComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Payment Status"));

        selectionValue.addAll(Arrays.stream(PaymentStatus.values()).map(PaymentStatus::toString).toList());

        paymentStatusComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));

        paymentStatusComboBoxField.addItemListener(_ -> validateSelected());
        paymentStatusComboBoxField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateSelected();
            }
        });
    }

    private void validateSelected() {
        if (paymentStatusComboBoxField.getSelectedIndex() == 0 && Objects.equals(paymentStatusComboBoxField.getSelectedItem(), "Select Payment Status")) {
            addHint(ValidationHintType.EMPTY_VALUE, "Payment Status is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    public void onSelectionChange(Consumer<String> action) {
        paymentStatusComboBoxField.addItemListener(_ -> action.accept(getFieldValue()));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(paymentStatusComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        paymentStatusComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().equals("Select Payment Status") && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        paymentStatusComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
