package com.islandstudio.apcare.repository;

import com.islandstudio.apcare.entity.BaseEntityConfiguration;
import com.islandstudio.apcare.utils.DataUtil;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.Stream;

/**
 * This is the base repository which contains most of the base
 * file I/O operation.
 * @param <T> The general entity
 */
public abstract class BaseRepository<T> {
    private final File persistenceFile;
    private final BaseEntityConfiguration<T> entityConfiguration;

    public BaseRepository(File persistenceFile, BaseEntityConfiguration<T> entityConfiguration) {
        this.persistenceFile = persistenceFile;
        this.entityConfiguration = entityConfiguration;
    }

    protected final File getPersistenceFile() {
        return this.persistenceFile;
    }

    protected final BaseEntityConfiguration<T> getEntityConfiguration() {
        return entityConfiguration;
    }

    protected final Optional<T> findBy(Predicate<T> findPredicate) {
        Optional<T> result = Optional.empty();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(persistenceFile))) {
            result = prepareEntityDataStream(bufferedReader.lines())
                    .filter(findPredicate)
                    .findFirst();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    protected final List<T> findAll() {
        return new ArrayList<>();
    }

    protected final void insert(T entity) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile, true))) {
            String dataRow = entityConfiguration.toDataRow(entity);

            bufferedWriter.newLine();
            bufferedWriter.append(dataRow);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected final Optional<T> insertAndReturn(T entity) {
        Optional<T> result = Optional.empty();

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile, true))) {
            String dataRow = entityConfiguration.toDataRow(entity);

            bufferedWriter.newLine();
            bufferedWriter.append(dataRow);

            result = Optional.of(entity);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    protected final void delete() {
        // TODO: Pending implementation
    }

    private Stream<T> prepareEntityDataStream(Stream<String> rawDataStream) {
        return prepareStructuredDataStream(rawDataStream)
                .map(entityConfiguration::toEntity)
                .filter(Optional::isPresent)
                .map(Optional::get);
    }

    private Stream<String[]> prepareStructuredDataStream(Stream<String> rawDataStream) {
        return rawDataStream
                .map(DataUtil::splitDataColumn)
                .filter(dataColumn -> DataUtil.isValidDataColumnLength(dataColumn, entityConfiguration.getDataColumnLength()));
    }
}
