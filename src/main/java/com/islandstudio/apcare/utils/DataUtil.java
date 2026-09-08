package com.islandstudio.apcare.utils;

public final class DataUtil {
    public static String DATA_DELIMITER = ",";

    public static String[] splitDataColumn(String dataRow) {
        return dataRow.split(DATA_DELIMITER);
    }

    public static boolean isValidDataColumnLength(String[] dataColumn, int length) {
        return !(dataColumn.length > length);
    }
}
