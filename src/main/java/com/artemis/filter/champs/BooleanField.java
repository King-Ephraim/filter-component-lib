/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorIsFalse;
import com.artemis.filter.Operateurs.OperatorIsTrue;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.BooleanFilterLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class BooleanField extends FilterableField {

    private final List<Operation> possiblesOperations;

    public BooleanField(String name, String displayName) {
        super(name, displayName);
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorIsTrue.getINSTANCE());
        this.possiblesOperations.add(OperatorIsFalse.getINSTANCE());

    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        BooleanFilterLine lineBoolean = new BooleanFilterLine();
        lineBoolean.setFilterableField(field);
        lineBoolean.setOperation(operation);
        if (field.getDefaultValue() != null) {
            lineBoolean.setValue((Boolean) field.getDefaultValue());
        }
        return lineBoolean;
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

}
