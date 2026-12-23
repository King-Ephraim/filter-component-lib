/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import com.artemis.filter.champs.EnumField;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 *
 * @author e-frame
 */
public class EnumFilterLine extends FilterLine {

    private String enumValue;

    @Override
    public Object getFilterValue() {
        return enumValue;
    }

    @Override
    public String getFieldType() {
        return "ENUM";
    }

    public String getEnumValue() {
        return enumValue;
    }

    public void setEnumValue(String enumValue) {
        this.enumValue = enumValue;
    }

    @Override
    public boolean satisfied(Object object) {
        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            EnumField champEnum = (EnumField) this.filterableField;
            Enum<?> critere = Enum.valueOf((Class) champEnum.getEnumClass(), enumValue);
            Enum enumValeur = (Enum) getter.invoke(object);
            return operation.test(enumValeur.name(), critere.name());

        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR, "Erreur lors de l'évaluation du filtre enumeration", ex);
        }
        return false;
    }

}
