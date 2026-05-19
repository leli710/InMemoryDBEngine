package com.gmach.operations;

import com.gmach.model.*;
import java.util.ArrayList;
import java.util.List;

// Command Pattern
public class InsertOperation implements Operation {
    private Row row;

    public InsertOperation(Row row) {
        this.row = row;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        validateRequiredFields(table.getSchema());
        validateUniqueFields(table);
        table.addRow(row);
        database.notifyInsert(table.getName(), 1);
        return List.of(row);
    }

    private void validateRequiredFields(Schema schema) {
        for (Column column : schema.getColumns()) {
            if (column.isRequired() && row.getValue(column.getName()) == null) {
                throw new IllegalArgumentException(
                        "Missing required field: '" + column.getName() + "'"
                );
            }
        }
    }

    private void validateUniqueFields(Table table) {
        for (Column column : table.getSchema().getColumns()) {
            if (column.isUnique()) {
                Object newValue = row.getValue(column.getName());
                if (newValue != null) {
                    for (Row existingRow : table.getRows()) {
                        if (newValue.equals(existingRow.getValue(column.getName()))) {
                            throw new IllegalArgumentException(
                                    "Duplicate value '" + newValue + "' in unique field '" + column.getName() + "'"
                            );
                        }
                    }
                }
            }
        }
    }
}
