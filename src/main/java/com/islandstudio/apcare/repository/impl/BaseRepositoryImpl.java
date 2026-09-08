package com.islandstudio.apcare.repository.impl;

import com.islandstudio.apcare.entity.BaseDataEntityConfiguration;
import com.islandstudio.apcare.repository.BaseRepository;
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
public abstract class BaseRepositoryImpl<T> implements BaseRepository<T> {
    private final File persistenceFile;
    private final BaseDataEntityConfiguration<T> dataEntityConfiguration;

    public BaseRepositoryImpl(File persistenceFile, BaseDataEntityConfiguration<T> dataEntityConfiguration) {
        this.persistenceFile = persistenceFile;
        this.dataEntityConfiguration = dataEntityConfiguration;
    }

    protected final File getPersistenceFile() {
        return this.persistenceFile;
    }

    protected final BaseDataEntityConfiguration<T> getDataEntityConfiguration() {
        return dataEntityConfiguration;
    }

    /**
     * Get single data entity by find predicate
     *
     * @param findPredicate Find predicate
     * @return Data entity
     */
    @Override
    public final Optional<T> findBy(Predicate<T> findPredicate) {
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

    /**
     * Get a list of data entity by find predicate
     *
     * @param findPredicate The find predicate. E.g.: userData -> userData.userId
     * @return A list of data entity
     */
    @Override
    public final List<T> findListBy(Predicate<T> findPredicate) {
        List<T> result = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(persistenceFile))) {
            result = prepareEntityDataStream(bufferedReader.lines())
                    .filter(findPredicate)
                    .toList();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Get all data entity
     *
     * @return A list of data entity
     */
    @Override
    public final List<T> findAll() {
        List<T> result = new ArrayList<>();

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(persistenceFile))) {
            result = prepareEntityDataStream(bufferedReader.lines()).toList();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Check if the entity is existed by the defined predicate.
     *
     * @param existPredicate Exist predicate. E.g.:
     *                       isExistBy(userData -> userData.getUserId().toLowerCase().equals("ID"))
     * @return True if existed, otherwise false
     */
    @Override
    public final boolean isExistBy(Predicate<T> existPredicate) {
        return this.findAll().stream().anyMatch(existPredicate);
    }

    /**
     * Insert data entity
     *
     * @param dataEntity The data entity
     */
    @Override
    public final void insert(T dataEntity) {
        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile, true))) {
            String dataRow = dataEntityConfiguration.toDataRow(dataEntity);

            bufferedWriter.newLine();
            bufferedWriter.append(dataRow);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Insert and return data entity
     *
     * @param dataEntity The data entity
     * @return Inserted data entity
     */
    @Override
    public final Optional<T> insertAndReturn(T dataEntity) {
        Optional<T> result = Optional.empty();

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile, true))) {
            String dataRow = dataEntityConfiguration.toDataRow(dataEntity);

            bufferedWriter.newLine();
            bufferedWriter.append(dataRow);

            result = Optional.of(dataEntity);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Delete data entity by predicate
     *
     * @param findPredicate Find predicate
     * @return Deleted record count
     */
    @Override
    public final int deleteBy(Predicate<T> findPredicate) {
        int toBeDeletedCount = this.findListBy(findPredicate).size();

        if (toBeDeletedCount == 0) return 0;

        List<String> result = this.findAll().stream()
                .filter(findPredicate.negate())
                .map(dataEntityConfiguration::toDataRow)
                .toList();

        int resultSize = result.size();

        StringBuilder stringBuilder = new StringBuilder();

        for (int i = 0; i <resultSize; i++) {
            if (i != resultSize - 1) {
                stringBuilder.append(result.get(i)).append("\n");
                continue;
            }

            stringBuilder.append(result.get(i));
        }

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(persistenceFile))) {
            bufferedWriter.append(stringBuilder);
        } catch (Exception e) {
            e.printStackTrace();
        }

        return toBeDeletedCount;
    }

    private Stream<T> prepareEntityDataStream(Stream<String> rawDataStream) {
        return prepareStructuredDataStream(rawDataStream)
                .map(dataEntityConfiguration::toDataEntity)
                .filter(Optional::isPresent)
                .map(Optional::get);
    }

    private Stream<String[]> prepareStructuredDataStream(Stream<String> rawDataStream) {
        return rawDataStream
                .map(DataUtil::splitDataColumn)
                .filter(dataColumn -> DataUtil.isValidDataColumnLength(dataColumn, dataEntityConfiguration.getDataColumnLength()));
    }
}
