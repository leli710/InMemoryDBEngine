package com.gmach.operations;

import com.gmach.conditions.Condition;
import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import java.util.ArrayList;
import java.util.List;

// Command Pattern
public class DeleteOperation implements Operation {
    private Condition condition;

    public DeleteOperation(Condition condition) {
        this.condition = condition;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        List<Row> toDelete = new ArrayList<>();
        for (Row row : table.getRows()) {
            if (condition.evaluate(row)) {
                toDelete.add(row);
            }
        }
        toDelete.forEach(table::removeRow);
        database.notifyDelete(table.getName(), toDelete.size());
        return toDelete;
    }
}
