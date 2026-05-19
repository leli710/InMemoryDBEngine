package com.gmach.model;

import java.util.ArrayList;
import java.util.List;

// Prototype Pattern
public class Table implements Cloneable {
    private String name;
    private Schema schema;
    private List<Row> rows;

    public Table(String name, Schema schema) {
        this.name = name;
        this.schema = schema;
        this.rows = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public Schema getSchema() {
        return schema;
    }

    public List<Row> getRows() {
        return rows;
    }

    public void addRow(Row row) {
        rows.add(row);
    }

    public void removeRow(Row row) {
        rows.remove(row);
    }

//שכפול הטבלה
    @Override
    public Table clone() {
        try {
            Table cloned = (Table) super.clone();
            cloned.rows = new ArrayList<>();
            for (Row row : this.rows) {
                Row clonedRow = new Row();
                row.getValues().forEach(clonedRow::setValue);
                cloned.rows.add(clonedRow);
            }
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
}
