package com.gmach.conditions;

import com.gmach.model.Row;


public class EqualsCondition implements Condition {
    private String columnName;
    private Object expectedValue;

    public EqualsCondition(String columnName, Object expectedValue) {
        this.columnName = columnName;
        this.expectedValue = expectedValue;
    }

//בדיקת שוויון
    @Override
    public boolean evaluate(Row row) {
        Object actualValue = row.getValue(columnName);
        if (actualValue == null) {
            return expectedValue == null;
        }
        return actualValue.equals(expectedValue);
    }
}
