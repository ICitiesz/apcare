package com.islandstudio.apcare.persistence;

import com.islandstudio.apcare.entity.SoftDeletable;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 *
 * @param <T> Domain entity
 */
public abstract class BasePersistenceHandler<T extends SoftDeletable> {
    protected final File persistenceFile;

    public BasePersistenceHandler(File persistenceFile) {
        this.persistenceFile = persistenceFile;
    }

    /* Used to define entity primary key */
    protected abstract String getId(T entity);

    /* Used to define entity data column count */
    protected abstract int getDataColumnLength();

    /* Used to define conversion from raw data string to entity */
    protected abstract T fromDataRow(String[] dataRow);

    /* Used to define conversion from entity to raw data string  */
    protected abstract String toDataRow(T entity);

    /* Used to define validation for the entity's properties */
    protected abstract void validate(T entity);

    /* Common function to get entity by its primary key */
    public synchronized T getById(String id) {
        return getAll().stream()
                .filter(entity -> getId(entity).equals(id))
                .findFirst()
                .orElse(null);
    }

    /* Common function to get all record from the text file  */
    public synchronized List<T> getAll() {
        List<T> result = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(persistenceFile))) {
            result = prepareStructuredDataStream(bufferedReader.lines())
                    .map(this::fromDataRow)
                    .filter(Objects::nonNull)
                    .filter(entity -> !entity.isDeleted())
                    .toList();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /* Save entity to the text file
     * If `isUpdate` is true, then it will update the entity, else insert  */
    public synchronized void save(T entity, boolean isUpdate) {
        validate(entity);

        ArrayList<T> allData = new ArrayList<>(getAll());

        Optional<T> result =  allData.stream()
                .filter(innerEntity -> getId(innerEntity).equals(getId(entity)))
                .findAny();

        if (isUpdate) {
            result.ifPresent(innerEntity -> {
                int innerEntityIndex = allData.indexOf(innerEntity);

                allData.set(innerEntityIndex, entity);
            });
        } else {
            if (result.isPresent()) throw new IllegalArgumentException("Duplicate record");

            allData.add(entity);
        }

        writeToFile(allData);
    }

    /* Used for 'soft' delete entity */
    public synchronized void softDeleteById(String id) {
        AtomicBoolean isSoftDeleted = new AtomicBoolean(false);
        List<T> allData = getAll();

        allData.stream()
                .filter(entity -> getId(entity).equals(id) && !entity.isDeleted())
                .findAny()
                .ifPresent(entity -> {
                    entity.setDeleted(true);
                    isSoftDeleted.set(true);
                });

        if (!isSoftDeleted.get()) return;

        writeToFile(allData);
    }

    /* Helper function to construct raw data string */
    protected final String constructDataRow(String... values) {
        return String.join(DataUtil.DATA_DELIMITER, values);
    }

    /* Helper function to get value as string */
    protected final String getValueAsString(Object value) {
        if (value == null) return "NULL";

        return String.valueOf(value);
    }

    /* Helper function to get value from string (For string value only) */
    protected final String getValueFromString(String stringValue) {
        return getValueFromString(stringValue, null, (value) -> {
            if (value.equalsIgnoreCase("NULL")) return null;

            return value;
        });
    }

    /* Helper function get value from string with default value (For value other that string) */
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

    /* Internal write to file function */
    private synchronized void writeToFile(List<T> entities) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile))) {
            for (T entity : entities) {
                String dataRow = toDataRow(entity);

                bufferedWriter.write(dataRow);

                if (entities.indexOf(entity) != entities.size() - 1) {
                    bufferedWriter.newLine();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* Internal function to get all data as String Stream */
    private Stream<String[]> prepareStructuredDataStream(Stream<String> rawDataStream) {
        return rawDataStream
                .map(DataUtil::splitDataColumn)
                .filter(dataColumn -> DataUtil.isValidDataColumnLength(dataColumn, getDataColumnLength()));
    }
}
