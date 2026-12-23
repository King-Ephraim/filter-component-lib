/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import com.artemis.filter.Operateurs.OperatorIsFalse;
import com.artemis.filter.Operateurs.OperatorIsTrue;
import com.artemis.filter.Operateurs.Operation;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 *
 * @author e-frame
 */
public class BooleanFilterLine extends FilterLine {

    private Boolean value;

    public BooleanFilterLine() {
        this.setFilterableField(filterableField);
        this.setOperation(operation);
    }
    
    @Override
    public Object getFilterValue() {
        return value;
    }

    @Override
    public String getFieldType() {
        return "BOOLEAN";
    }

    @Override
    public boolean satisfied(Object object) {
        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            boolean valBool = (boolean) getter.invoke(object) ;
            return operation.test(valBool, value) ;
        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR,"Erreur lors de l'évaluation du filtre boolean", ex);
        }
        return false;
    }

    public Boolean getValue() {
        return value;
    }

    public void setValue(Boolean value) {
        this.value = value;
    }

    
    @Override
    public void setOperation(Operation operation){
        super.setOperation(operation);
        
        if (operation == OperatorIsTrue.getINSTANCE()) {
            value = true ;
        }
        if (operation == OperatorIsFalse.getINSTANCE()) {
            value = false ;
        }
    }

    

}
