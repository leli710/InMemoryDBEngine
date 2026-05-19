package com.gmach.model;

public class Column {
    private String name;
    private DataType dataType;
    private boolean isRequired;
    private boolean isUnique;

    public Column(String name, DataType dataType) {
        this.name = name;
        this.dataType = dataType;
        this.isRequired = false;
        this.isUnique = false;
    }

    public Column(String name, DataType dataType, boolean isRequired, boolean isUnique) {
        this.name = name;
        this.dataType = dataType;
        this.isRequired = isRequired;
        this.isUnique = isUnique;
    }

    public String getName() { return name; }
    public DataType getDataType() { return dataType; }
    public boolean isRequired() { return isRequired; }
    public boolean isUnique() { return isUnique; }
    public void setRequired(boolean required) { isRequired = required; }
    public void setUnique(boolean unique) { isUnique = unique; }
}
