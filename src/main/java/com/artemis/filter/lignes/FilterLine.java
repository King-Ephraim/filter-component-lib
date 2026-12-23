/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.champs.FilterableField;

/**
 *
 * @author e-frame
 */
public abstract class FilterLine {

    protected FilterableField filterableField;
    protected Operation operation;

    public abstract Object getFilterValue();

    public abstract String getFieldType();

    public abstract boolean satisfied(Object object);

    public FilterableField getFilterableField() {
        return filterableField;
    }

    public void setFilterableField(FilterableField filterableField) {
        this.filterableField = filterableField;
    }

    public Operation getOperation() {
        return operation;
    }

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

}
