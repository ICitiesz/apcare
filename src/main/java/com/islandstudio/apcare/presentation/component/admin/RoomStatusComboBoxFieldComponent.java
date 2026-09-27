package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.constant.RoomStatus;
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

public class RoomStatusComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> roomStatusComboBoxField;

    public RoomStatusComboBoxFieldComponent() {
        this(180, 40);
    }

    public RoomStatusComboBoxFieldComponent(int width, int height) {
        this.roomStatusComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Room Status"));

        selectionValue.addAll(Arrays.stream(RoomStatus.values()).map(RoomStatus::toString).toList());

        roomStatusComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));

        roomStatusComboBoxField.addItemListener(_ -> validateSelected());
        roomStatusComboBoxField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateSelected();
            }
        });
    }

    private void validateSelected() {
        if (roomStatusComboBoxField.getSelectedIndex() == 0 && Objects.equals(roomStatusComboBoxField.getSelectedItem(), "Select Room Status")) {
            addHint(ValidationHintType.EMPTY_VALUE, "Room Status is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    public void onSelectionChange(Consumer<String> action) {
        roomStatusComboBoxField.addItemListener(_ -> action.accept(getFieldValue()));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(roomStatusComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        roomStatusComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().equals("Select Room Status") && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        roomStatusComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
