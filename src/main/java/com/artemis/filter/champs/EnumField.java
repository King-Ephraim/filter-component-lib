/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorEqual;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.EnumFilterLine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class EnumField extends FilterableField {

    private Class<? extends Enum<?>> enumClass;
    private final List<Operation> possiblesOperations;

    public EnumField(String name, String displayName, Class<? extends Enum<?>> enumClass) {
        super(name, displayName);
        this.enumClass = enumClass;
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorEqual.getINSTANCE());
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        EnumFilterLine enumLine = new EnumFilterLine();
        enumLine.setFilterableField(field);
        enumLine.setOperation(operation);
        if (field.getDefaultValue() != null) {
            enumLine.setEnumValue((String) field.getDefaultValue());
        }
        return enumLine;
    }

    public Class<? extends Enum<?>> getEnumClass() {
        return enumClass;
    }

    @Override
    public List<String> getPossibleValues() {
        return Arrays.stream(enumClass.getEnumConstants())
                .map(Enum::name)
                .toList();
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
