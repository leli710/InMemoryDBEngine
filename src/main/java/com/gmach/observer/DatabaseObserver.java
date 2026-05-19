package com.gmach.observer;

public interface DatabaseObserver {
    void onInsert(String tableName, int rowCount);
    void onUpdate(String tableName, int rowCount);
    void onDelete(String tableName, int rowCount);
}
