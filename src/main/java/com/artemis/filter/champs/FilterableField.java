/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.exceptions.UnknownOperationException;
import com.artemis.filter.exceptions.UnsupportedOperationException;
import com.artemis.filter.lignes.FilterLine;
import java.util.List;

/**
 *
 * @author e-frame
 */
public abstract class FilterableField {

    protected String name;
    protected String displayName;
    protected Operation defaultOperation;
    protected Object defaultValue;

    public FilterableField(String name, String displayName) {
        this.name = name;
        this.displayName = displayName;
    }

    public abstract FilterLine createFilterRow(FilterableField field, Operation operation);

    public abstract List<Operation> getPossibleOperations();

    public abstract void setPossibleOperations(List<Operation> operations);

    public List<?> getPossibleValues() {
        return List.of();
    }

    public boolean supportsOperation(Operation operation) {
        return operation != null && getPossibleOperations().contains(operation);
    }

    public void validateOperation(Operation operation) {
        if (operation == null) {
            throw new UnknownOperationException(null);
        }
        if (!supportsOperation(operation)) {
            throw new UnsupportedOperationException(this, operation);
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public Operation getDefaultOperation() {
        return defaultOperation;
    }

    public void setDefaultOperation(Operation defaultOperation) {
        this.defaultOperation = defaultOperation;
    }

    public Object getDefaultValue() {
        return defaultValue;
    }

    public void setDefaultValue(Object defaultValue) {
        this.defaultValue = defaultValue;
    }

}
