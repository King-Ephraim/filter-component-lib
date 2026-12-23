/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 *
 * @author e-frame
 */
public class TextFilterLine extends FilterLine {

    private String value;

    @Override
    public Object getFilterValue() {
        return value;
    }

    @Override
    public String getFieldType() {
        return "TEXT";
    }

    @Override
    public boolean satisfied(Object object) {
        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            String v = (String) getter.invoke(object);
            String texte = v.toLowerCase();
            return operation.test(texte, value.toLowerCase()) ;
        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR, "Erreur lors de l'évaluation du filtre texte", ex);
        }
        return false;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

}
