/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorAfter;
import com.artemis.filter.Operateurs.OperatorBefore;
import com.artemis.filter.Operateurs.OperatorBetween;
import com.artemis.filter.Operateurs.OperatorEqual;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.DateFilterLine;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class DateField extends FilterableField {

    private final List<Operation> possiblesOperations;

    public DateField(String name, String displayName) {
        super(name, displayName);
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorBefore.getINSTANCE());
        this.possiblesOperations.add(OperatorAfter.getINSTANCE());
        this.possiblesOperations.add(OperatorBetween.getINSTANCE());
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        DateFilterLine dateLine = new DateFilterLine();
        dateLine.setFilterableField(field);
        dateLine.setOperation(operation);
        if (field.getDefaultValue() != null) {
            if (operation.getValue() == 2) {
                List<LocalDate> values = (List<LocalDate>) field.getDefaultValue();
                dateLine.setDate1(values.get(0));
                dateLine.setDate2(values.get(1));
            } else {
                dateLine.setDate1((LocalDate) field.getDefaultValue());
            }
        }
        return dateLine;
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
