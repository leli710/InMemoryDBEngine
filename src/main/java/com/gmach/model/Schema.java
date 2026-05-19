package com.gmach.model;

import java.util.ArrayList;
import java.util.List;

public class Schema {
    private List<Column> columns;

    public Schema() {
        this.columns = new ArrayList<>();
    }

    public void addColumn(Column column) {
        columns.add(column);
    }

    public List<Column> getColumns() {
        return new ArrayList<>(columns);
    }

    public Column getColumn(String name) {
        for (Column column : columns) {
            if (column.getName().equals(name)) {
                return column;
            }
        }
        return null;
    }
}
