package com.gmach.conditions;

import com.gmach.model.Row;



public class OrCondition implements Condition {
    private Condition left;
    private Condition right;

    public OrCondition(Condition left, Condition right) {
        this.left = left;
        this.right = right;
    }

    @Override
    public boolean evaluate(Row row) {
        return left.evaluate(row) || right.evaluate(row);
    }
}
