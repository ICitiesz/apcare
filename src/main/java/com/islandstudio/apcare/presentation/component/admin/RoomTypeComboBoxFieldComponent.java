package com.islandstudio.apcare.presentation.component.admin;

import com.islandstudio.apcare.constant.view.ValidationHintType;
import com.islandstudio.apcare.core.AppContext;
import com.islandstudio.apcare.entity.domain.TestType;
import com.islandstudio.apcare.presentation.component.ResettableComponent;
import com.islandstudio.apcare.presentation.component.shared.ValidatableFieldComponent;

import javax.swing.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

public class RoomTypeComboBoxFieldComponent extends ValidatableFieldComponent<String> implements ResettableComponent {
    private final JComboBox<String> roomTypeComboBoxField;

    public RoomTypeComboBoxFieldComponent() {
        this(180, 40);
    }

    public RoomTypeComboBoxFieldComponent(int width, int height) {
        this.roomTypeComboBoxField = createComboBoxField(width, height);

        ArrayList<String> selectionValue = new ArrayList<>(Collections.singleton("Select Room Type"));

        List<String> testTypeCategories = AppContext.getContext().getTestTypePersistenceHandler().getAll().stream()
                .map(TestType::getCategory)
                .distinct()
                .toList();

        if (!testTypeCategories.isEmpty()) {
            selectionValue.addAll(testTypeCategories);
        }

        roomTypeComboBoxField.setModel(new DefaultComboBoxModel<>(
                selectionValue.toArray(new String[0])
        ));

        roomTypeComboBoxField.addItemListener(_ -> validateSelected());
        roomTypeComboBoxField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
                validateSelected();
            }
        });
    }

    private void validateSelected() {
        if (roomTypeComboBoxField.getSelectedIndex() == 0 && Objects.equals(roomTypeComboBoxField.getSelectedItem(), "Select Room Type")) {
            addHint(ValidationHintType.EMPTY_VALUE, "Room Type is required");
        } else {
            removeHint(ValidationHintType.EMPTY_VALUE);
        }
    }

    public void onSelectionChange(Consumer<String> action) {
        roomTypeComboBoxField.addItemListener(_ -> action.accept(getFieldValue()));
    }

    @Override
    public String getFieldValue() {
        return Objects.requireNonNull(roomTypeComboBoxField.getSelectedItem()).toString();
    }

    @Override
    public void setFieldValue(String value) {
        roomTypeComboBoxField.setSelectedItem(value);
    }

    @Override
    public boolean isFieldValid() {
        return !getFieldValue().equals("Select Room Type") && isHintEmpty();
    }

    @Override
    public void resetComponent() {
        roomTypeComboBoxField.setSelectedIndex(0);
        removeAllHint();
    }
}
