package com.gmach.conditions;

import com.gmach.model.Row;

public class LessThanCondition implements Condition {
    private String columnName;
    private Comparable expectedValue;

    public LessThanCondition(String columnName, Comparable expectedValue) {
        this.columnName = columnName;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean evaluate(Row row) {
        Object actualValue = row.getValue(columnName);
        if (actualValue == null) return false;
        return ((Comparable) actualValue).compareTo(expectedValue) < 0;
    }
}
