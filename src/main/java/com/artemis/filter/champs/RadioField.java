/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorEqual;
import com.artemis.filter.Operateurs.OperatorNotEqual;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.RadioLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class RadioField<T> extends FilterableField {

    private List<T> possibleValues;
    private final List<Operation> possiblesOperations;
    private String itemLabel;
    private String itemValue;

    public RadioField(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {

        super(name, displayName);

        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorNotEqual.getINSTANCE());

        this.possibleValues = possibleValues;
        this.itemLabel = itemLabel;
        this.itemValue = itemValue;
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {

        RadioLine<T> radioLine = new RadioLine<>();

        radioLine.setFilterableField(field);
        radioLine.setOperation(operation);

        if (field.getDefaultValue() != null) {
            radioLine.setSelectedValue((T) field.getDefaultValue());
        }

        return radioLine;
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
