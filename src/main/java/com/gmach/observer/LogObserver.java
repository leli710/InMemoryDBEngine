package com.gmach.observer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class LogObserver implements DatabaseObserver {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private String timestamp() {
        return LocalDateTime.now().format(FORMATTER);
    }

    @Override
    public void onInsert(String tableName, int rowCount) {
        System.out.println("[" + timestamp() + "] INSERT: " + rowCount + " row(s) added to '" + tableName + "'");
    }

    @Override
    public void onUpdate(String tableName, int rowCount) {
        System.out.println("[" + timestamp() + "] UPDATE: " + rowCount + " row(s) updated in '" + tableName + "'");
    }

    @Override
    public void onDelete(String tableName, int rowCount) {
        System.out.println("[" + timestamp() + "] DELETE: " + rowCount + " row(s) deleted from '" + tableName + "'");
    }
}
