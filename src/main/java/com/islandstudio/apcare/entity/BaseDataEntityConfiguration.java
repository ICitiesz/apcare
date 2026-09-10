package com.islandstudio.apcare.entity;

import com.islandstudio.apcare.utils.DataUtil;

import java.util.Optional;
import java.util.function.Function;

/**
 * This is the entity configuration which configure the mapping from
 * raw data row to entity object or entity object to raw data row
 * @param <T> The general entity
 */

// assign role to T
@Deprecated(forRemoval = true)
public abstract class BaseDataEntityConfiguration<T> {
    public abstract Optional<T> toDataEntity(String[] dataRow); // how to read
    public abstract String toDataRow(T dataEntity); // how to write
    public abstract int getDataColumnLength(); // how many columns

    // join words and connect with comma
    protected final String constructDataRow(String... values) { 
        return String.join(DataUtil.DATA_DELIMITER, values);
    }

    //if data is empty, write "NULL" into txt file, else, turn it into string
    protected final String getValueAsString(Object value) {
        if (value == null) return "NULL";

        return String.valueOf(value);
    }

    //if the file gives "NULL", return null
    protected final String getValueFromString(String stringValue) {
        return getValueFromString(stringValue, null, (value) -> {
            if (value.equalsIgnoreCase("NULL")) return null;

            return value;
        });
    }

    // 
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
