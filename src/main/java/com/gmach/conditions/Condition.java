package com.gmach.conditions;

import com.gmach.model.Row;

public interface Condition {
    boolean evaluate(Row row);
}
