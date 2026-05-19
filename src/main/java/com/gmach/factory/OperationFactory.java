package com.gmach.factory;

import com.gmach.conditions.Condition;
import com.gmach.model.Row;
import com.gmach.model.Table;
import com.gmach.operations.*;

// Factory Pattern
public class OperationFactory {

    public static Operation createInsertOperation(Row row) {
        return new InsertOperation(row);
    }

    public static Operation createDeleteOperation(Condition condition) {
        return new DeleteOperation(condition);
    }

    public static Operation createUpdateOperation(Condition condition, String columnName, Object newValue) {
        return new UpdateOperation(condition, columnName, newValue);
    }

    public static Operation createQueryOperation(Condition condition) {
        return new QueryOperation(condition);
    }

    public static Operation createCreateTableOperation(Table table) {
        return new CreateTableOperation(table);
    }

    public static Operation createRemoveTableOperation(String tableName) {
        return new RemoveTableOperation(tableName);
    }
}
