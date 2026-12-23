/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorBetween;
import com.artemis.filter.Operateurs.OperatorEqual;
import com.artemis.filter.Operateurs.OperatorGreaterOrEqual;
import com.artemis.filter.Operateurs.OperatorGreaterThan;
import com.artemis.filter.Operateurs.OperatorLessOrEqual;
import com.artemis.filter.Operateurs.OperatorLessThan;
import com.artemis.filter.Operateurs.OperatorNotEqual;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.NumberFilterLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class NumberField extends FilterableField {

    private final List<Operation> possiblesOperations;

    public NumberField(String name, String displayName) {
        super(name, displayName);
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorNotEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorLessThan.getINSTANCE());
        this.possiblesOperations.add(OperatorLessOrEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorGreaterThan.getINSTANCE());
        this.possiblesOperations.add(OperatorGreaterOrEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorBetween.getINSTANCE());
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        NumberFilterLine numberLine = new NumberFilterLine();
        numberLine.setFilterableField(field);
        numberLine.setOperation(operation);
        if (field.getDefaultValue() != null) {
            if (operation.getValue() == 2) {
                List<Double> values = (List<Double>) field.getDefaultValue();
                numberLine.setValue1(values.get(0));
                numberLine.setValue2(values.get(1));
            } else {
                numberLine.setValue1((Double) field.getDefaultValue());
            }
        }
        return numberLine;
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
