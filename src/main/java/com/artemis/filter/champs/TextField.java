/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.OperatorContains;
import com.artemis.filter.Operateurs.OperatorEndsWith;
import com.artemis.filter.Operateurs.OperatorEqual;
import com.artemis.filter.Operateurs.OperatorNotEqual;
import com.artemis.filter.Operateurs.OperatorStartsWith;
import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.lignes.FilterLine;
import com.artemis.filter.lignes.TextFilterLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class TextField extends FilterableField {
    
    private final List<Operation> possiblesOperations ;

    public TextField(String name, String displayName) {
        super(name, displayName);
        this.possiblesOperations = new ArrayList<>();
        this.possiblesOperations.add(OperatorEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorNotEqual.getINSTANCE());
        this.possiblesOperations.add(OperatorContains.getINSTANCE());
        this.possiblesOperations.add(OperatorStartsWith.getINSTANCE());
        this.possiblesOperations.add(OperatorEndsWith.getINSTANCE());
    }

    @Override
    public FilterLine createFilterRow(FilterableField field, Operation operation) {
        TextFilterLine textLine = new TextFilterLine() ;
        textLine.setFilterableField(field);
        textLine.setOperation(operation);
        if (field.getDefaultValue()!= null) {
            textLine.setValue((String)field.getDefaultValue());
        }
        return textLine;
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
