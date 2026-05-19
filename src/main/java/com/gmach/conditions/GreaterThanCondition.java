package com.gmach.conditions;

import com.gmach.model.Row;

public class GreaterThanCondition implements Condition {
    private String columnName;
    private Comparable expectedValue;

    public GreaterThanCondition(String columnName, Comparable expectedValue) {
        this.columnName = columnName;
        this.expectedValue = expectedValue;
    }

    @Override
    public boolean evaluate(Row row) {
        Object actualValue = row.getValue(columnName);
        if (actualValue == null) return false;
        return ((Comparable) actualValue).compareTo(expectedValue) > 0;
    }
}
