package com.myapp.tasklist.utils;

public final class DatabaseUtils {

    public static String where(String column, DatabaseOps operator, String value) {
        return String.format("%s %s '%s'", column, operator.get(), value);
    }

    public static String where(String column, DatabaseOps operator, int value) {
        return String.format("%s %s %s", column, operator.get(), value);
    }

    public static String where(String column, DatabaseOps operator, boolean value) {
        return String.format("%s %s %s", column, operator.get(), value);
    }

    public static String and(String... clauses) {
        return String.format("(%s)", String.join(" AND ", clauses));
    }
    
    public static String or(String... clauses) {
        return String.format("(%s)", String.join(" OR ", clauses));
    }
}