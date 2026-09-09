package com.islandstudio.apcare.persistence;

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

    protected abstract String getId(T entity);
    protected abstract int getDataColumnLength();
    protected abstract T fromDataRow(String[] dataRow);
    protected abstract String toDataRow(T entity);
    protected abstract void validate(T entity);

    public synchronized T getById(String id) {
        return getAll().stream()
                .filter(entity -> getId(entity).equals(id))
                .findFirst()
                .orElse(null);
    }

    public synchronized List<T> getAll() {
        List<T> result = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(persistenceFile))) {
            result = prepareStructuredDataStream(bufferedReader.lines())
                    .map(this::fromDataRow)
                    .filter(Objects::nonNull)
                    .toList();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    public synchronized void save(T entity, boolean isUpdate) {
        validate(entity);

        List<T> allData = getAll();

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

    private synchronized void writeToFile(List<T> entities) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile, true))) {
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

    private Stream<String[]> prepareStructuredDataStream(Stream<String> rawDataStream) {
        return rawDataStream
                .map(DataUtil::splitDataColumn)
                .filter(dataColumn -> DataUtil.isValidDataColumnLength(dataColumn, getDataColumnLength()));
    }
}
