package com.gmach.operations;

import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import com.gmach.conditions.Condition;
import java.util.ArrayList;
import java.util.List;

// Command Pattern
public class QueryOperation implements Operation {
    private Condition condition;

    public QueryOperation(Condition condition) {
        this.condition = condition;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        List<Row> results = new ArrayList<>();
        for (Row row : table.getRows()) {
            if (condition.evaluate(row)) {
                results.add(row);
            }
        }
        return results;
    }
}
