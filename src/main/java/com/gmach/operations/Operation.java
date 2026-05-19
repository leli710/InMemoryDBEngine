package com.gmach.operations;

import com.gmach.model.Database;
import com.gmach.model.Row;
import com.gmach.model.Table;
import java.util.List;

// Command Pattern
public interface Operation {
    List<Row> execute(Table table, Database database);
}
