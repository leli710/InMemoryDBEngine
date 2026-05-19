package com.gmach.model;

import com.gmach.conditions.Condition;
import com.gmach.observer.DatabaseObserver;
import com.gmach.operations.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Observer Pattern

public class Database {
    private String name;
    private Map<String, Table> tables;
    private List<DatabaseObserver> observers;

    public Database(String name) {
        this.name = name;
        this.tables = new HashMap<>();
        this.observers = new ArrayList<>();
    }

    public void addObserver(DatabaseObserver observer) {
        observers.add(observer);
    }

    public void notifyInsert(String tableName, int rowCount) {
        for (DatabaseObserver observer : observers) {
            observer.onInsert(tableName, rowCount);
        }
    }

    public void notifyUpdate(String tableName, int rowCount) {
        for (DatabaseObserver observer : observers) {
            observer.onUpdate(tableName, rowCount);
        }
    }

    public void notifyDelete(String tableName, int rowCount) {
        for (DatabaseObserver observer : observers) {
            observer.onDelete(tableName, rowCount);
        }
    }

    public void addTable(Table table) {
        tables.put(table.getName(), table);
    }

    public void removeTable(String tableName) {
        tables.remove(tableName);
    }

    public Table getTable(String name) {
        return tables.get(name);
    }

    public Map<String, Table> getTables() {
        return new HashMap<>(tables);
    }

    public String getName() {
        return name;
    }

    public List<Row> insert(String tableName, Row row) {
        Table table = getTable(tableName);
        if (table == null) {
            throw new IllegalArgumentException("Table not found: " + tableName);
        }
        InsertOperation op = new InsertOperation(row);
        return op.execute(table, this);
    }

    // Client API - Query
    public List<Row> query(String tableName, Condition condition) {
        Table table = getTable(tableName);
        if (table == null) {
            throw new IllegalArgumentException("Table not found: " + tableName);
        }
        QueryOperation op = new QueryOperation(condition);
        return op.execute(table, this);
    }

    // Client API - Update
    public List<Row> update(String tableName, Condition condition, String columnName, Object newValue) {
        Table table = getTable(tableName);
        if (table == null) {
            throw new IllegalArgumentException("Table not found: " + tableName);
        }
        UpdateOperation op = new UpdateOperation(condition, columnName, newValue);
        return op.execute(table, this);
    }

    // Client API - Delete
    public List<Row> delete(String tableName, Condition condition) {
        Table table = getTable(tableName);
        if (table == null) {
            throw new IllegalArgumentException("Table not found: " + tableName);
        }
        DeleteOperation op = new DeleteOperation(condition);
        return op.execute(table, this);
    }
}
