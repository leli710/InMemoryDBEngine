package com.gmach.operations;

import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import java.util.ArrayList;
import java.util.List;

public class CreateTableOperation implements Operation {
    private Table table;

    public CreateTableOperation(Table table) {
        this.table = table;
    }

    @Override
    public List<Row> execute(Table table, Database database) {
        database.addTable(this.table);
        System.out.println("Table '" + this.table.getName() + "' created successfully");
        return new ArrayList<>();
    }
}
