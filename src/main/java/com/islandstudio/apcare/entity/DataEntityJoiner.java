package com.islandstudio.apcare.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Deprecated(forRemoval = true)
public class DataEntityJoiner<T> {
    private final List<T> targetDataEntityList;
    private final List<JoinFunction<T, ?, ?>> joinFunctionList = new ArrayList<>();

    public DataEntityJoiner(List<T> targetDataEntityList) {
        this.targetDataEntityList = targetDataEntityList;
    }

    public DataEntityJoiner(T targetDataEntity) {
        this.targetDataEntityList = List.of(targetDataEntity);
    }

    public <U, V> DataEntityJoiner<T> join(Function<T, V> targetForeignKey, Function<U, V> otherDataEntityRefKey, List<U> otherDataEntityList, BiConsumer<T, U> joinFunc) {
        joinFunctionList.add(new JoinFunction<>(targetForeignKey, otherDataEntityRefKey, otherDataEntityList, joinFunc));
        return this;
    }

    public List<T> toResultList() {
        for (JoinFunction<T, ?, ?> joinFunction : joinFunctionList) {
            joinFunction.apply(targetDataEntityList);
        }

        return targetDataEntityList;
    }

    public Stream<T> toResultStream() {
        return toResultList().stream();
    }

    private static class JoinFunction<T, U, V> {
        private final Function<T, V> targetForeignKey;
        private final Function<U, V> otherDataEntityRefKey;
        private final List<U> otherDataEntityList;
        private final BiConsumer<T, U> joinFunc;

        private JoinFunction(Function<T, V> targetForeignKey, Function<U, V> otherDataEntityRefKey, List<U> otherDataEntityList, BiConsumer<T, U> joinFunc) {
            this.targetForeignKey = targetForeignKey;
            this.otherDataEntityRefKey = otherDataEntityRefKey;
            this.otherDataEntityList = otherDataEntityList;
            this.joinFunc = joinFunc;
        }

        private void apply(List<T> targetDataEntityList) {
            Map<V, U> otherDataEntityMap = otherDataEntityList
                    .stream()
                    .collect(Collectors.toMap(otherDataEntityRefKey, Function.identity()));

            targetDataEntityList.forEach(targetDataEntity -> {
                /* Get the entity foreign key by given foreign key reference */
                V entityForeignKey = targetForeignKey.apply(targetDataEntity);

                /* Get the reference entity then link to the child entity */
                Optional<U> referenceEntity = Optional.ofNullable(otherDataEntityMap.get(entityForeignKey));

                referenceEntity.ifPresent(u -> joinFunc.accept(targetDataEntity, u));
            });
        }
    }
}
