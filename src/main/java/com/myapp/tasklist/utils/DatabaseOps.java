package com.myapp.tasklist.utils;

public enum DatabaseOps {
    EQUALS("="),
    NOT_EQUALS("!="),
    GREATER_THAN(">"),
    LESS_THAN("<"),
    GREATER_THAN_EQUALS(">="),
    LESS_THAN_EQUALS("<="),
    LIKE("LIKE");

    private final String symbol;

    DatabaseOps(String symbol){
        this.symbol = symbol;
    }

    public String get() {
        return symbol;
    }
}
