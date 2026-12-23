/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.converters;

import com.artemis.filter.Operateurs.Operation;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;

/**
 *
 * @author e-frame
 */
@FacesConverter(value = "operationConverter" , managed = true)
public class OperationConverter implements Converter<Operation>{

    @Override
    public Operation getAsObject(FacesContext fc, UIComponent uic, String value) {
        if (value == null || value.isBlank()){
            return null ;
        }
        return Operation.fromCode(value);
    }

    @Override
    public String getAsString(FacesContext fc, UIComponent uic, Operation operation) {
        if (operation == null) {
            return "" ;
        }
        return operation.getCode() ;
    }
    
}
