package com.gmach.operations;

import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import com.gmach.conditions.Condition;
import java.util.ArrayList;
import java.util.List;

// Command Pattern
public class UpdateOperation implements Operation {
    private Condition condition;
    private String columnName;
    private Object newValue;

    public UpdateOperation(Condition condition, String columnName, Object newValue) {
        this.condition = condition;
        this.columnName = columnName;
        this.newValue = newValue;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        List<Row> updated = new ArrayList<>();
        for (Row row : table.getRows()) {
            if (condition.evaluate(row)) {
                row.setValue(columnName, newValue);
                updated.add(row);
            }
        }
        database.notifyUpdate(table.getName(), updated.size());
        return updated;
    }
}
