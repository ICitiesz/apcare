package com.islandstudio.apcare.entity;

import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;
import java.util.function.Function;

/**
 * This is the entity configuration which configure the mapping from
 * raw data row to entity object or entity object to raw data row
 * @param <T> The general entity
 */
public abstract class BaseDataEntityConfiguration<T> {
    public abstract Optional<T> toDataEntity(String[] dataRow);
    public abstract String toDataRow(T dataEntity);
    public abstract int getDataColumnLength();

    protected final String constructDataRow(String... values) {
        return String.join(DataUtil.DATA_DELIMITER, values);
    }

    protected final String getValueAsString(Object value) {
        if (value == null) return "NULL";

        return String.valueOf(value);
    }

    protected final String getValueFromString(String stringValue) {
        return getValueFromString(stringValue, null, (value) -> {
            if (value.equalsIgnoreCase("NULL")) return null;

            return value;
        });
    }

    protected final <V> V getValueFromString(String stringValue, V defaultValue, Function<String, V> parseFunction) {
        V value;

        try {
            value = parseFunction.apply(stringValue);
        } catch (Exception e) {
            e.printStackTrace();
            value = defaultValue;
        }

        return value;
    }
}
