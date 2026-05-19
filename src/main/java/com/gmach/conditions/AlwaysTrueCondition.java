package com.gmach.conditions;

import com.gmach.model.Row;

public class AlwaysTrueCondition implements Condition {
    
    @Override
    public boolean evaluate(Row row) {
        return true;
    }
}
