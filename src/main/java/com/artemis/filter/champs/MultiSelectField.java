/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorIn;
import com.artemis.filter.Operateurs.OperatorNotIn;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.MultiSelectLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class MultiSelectField<T> extends FilterableField {

    private List<T> possibleValues;
    private final List<Operation> possiblesOperations;
    private String itemLabel;
    private String itemValue;

    public MultiSelectField(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {
        super(name, displayName);
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorIn.getINSTANCE());
        this.possiblesOperations.add(OperatorNotIn.getINSTANCE());
        this.possibleValues = possibleValues;
        this.itemLabel = itemLabel;
        this.itemValue = itemValue;
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        MultiSelectLine<T> multiSelectLine = new MultiSelectLine<>();
        multiSelectLine.setFilterableField(field);
        multiSelectLine.setOperation(operation);
        if (field.getDefaultValue() != null) {
            multiSelectLine.setSelectedValues((List<T>) field.getDefaultValue()
            );
        }
        return multiSelectLine;
    }

    @Override
    public List<Operation> getPossibleOperations() {
        return this.possiblesOperations;
    }

    @Override
    public void setPossibleOperations(List<Operation> operations) {
        this.possiblesOperations.clear();
        this.possiblesOperations.addAll(operations);
    }

    public List<T> getPossibleValues() {
        return possibleValues;
    }

    public void setPossibleValues(List<T> possibleValues) {
        this.possibleValues = possibleValues;
    }

    public String getItemLabel() {
        return itemLabel;
    }

    public String getItemValue() {
        return itemValue;
    }
}
