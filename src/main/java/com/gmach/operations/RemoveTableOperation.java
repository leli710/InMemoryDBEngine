package com.gmach.operations;

import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import java.util.ArrayList;
import java.util.List;

public class RemoveTableOperation implements Operation {
    private String tableName;

    public RemoveTableOperation(String tableName) {
        this.tableName = tableName;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        database.removeTable(tableName);
        System.out.println("Table '" + tableName + "' removed successfully");
        return new ArrayList<>();
    }
}
