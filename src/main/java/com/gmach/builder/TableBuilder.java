package com.gmach.builder;
import com.gmach.model.*;


public class TableBuilder {
    private String tableName;
    private Schema schema;

    public TableBuilder(String tableName) {
        this.tableName = tableName;
        this.schema = new Schema();
    }

    public TableBuilder addColumn(String name, DataType dataType) {
        schema.addColumn(new Column(name, dataType));
        return this;
    }

    public TableBuilder addColumn(String name, DataType dataType, boolean isRequired, boolean isUnique) {
        schema.addColumn(new Column(name, dataType, isRequired, isUnique));
        return this;
    }

    public Table build() {
        return new Table(tableName, schema);
    }
}
