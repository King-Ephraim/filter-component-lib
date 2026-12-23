/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;

/**
 *
 * @author e-frame
 */
public class NumberFilterLine extends FilterLine {

    private Double value1;
    private Double value2;

    @Override
    public Object getFilterValue() {
        if (operation.getValue()== 2) {
            return Arrays.asList(value1, value2);
        }
        return value1;
    }

    @Override
    public String getFieldType() {
        return "NUMBER";
    }

    @Override
    public boolean satisfied(Object object) {
       
        
        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            Number n = (Number) getter.invoke(object);
            double nombre = n.doubleValue() ;
            return operation.test(nombre, value1, value2) ;
        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR, "Erreur lors de l'évaluation du filtre  nombre", ex);
        }
        return false;
    }

    
    public Double getValue1() {
        return value1;
    }

    public void setValue1(Double value1) {
        this.value1 = value1;
    }

    public Double getValue2() {
        return value2;
    }

    public void setValue2(Double value2) {
        this.value2 = value2;
    }

}
