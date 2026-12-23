/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.exceptions;

import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.champs.FilterableField;

/**
 *
 * @author e-frame
 */
public class UnsupportedOperationException extends RuntimeException {
    
    public UnsupportedOperationException(FilterableField field, Operation operation) {
        super( "L'opération '" + operation.getCode() + "' n'est pas compatible avec le champ '" + field.getDisplayName() + "'.");
    }
}
