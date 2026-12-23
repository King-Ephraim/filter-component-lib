/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import com.artemis.filter.champs.DropDownField;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/**
 *
 * @author e-frame
 */
public class DropDownLine<T> extends FilterLine {

    private T selectedValue;

    @Override
    public Object getFilterValue() {
        return selectedValue;
    }

    @Override
    public String getFieldType() {
        return "DROP_DOWN";
    }

    @Override
    public boolean satisfied(Object object) {

        if (selectedValue == null) {
            return false;
        }

        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            Object objectValue = getter.invoke(object);

            if (this.filterableField instanceof DropDownField) {
                DropDownField<?> dropDownField = (DropDownField<?>) this.filterableField;
                String itemValue = dropDownField.getItemValue();
                if (itemValue != null && objectValue != null) {
                    PropertyDescriptor valueDescriptor = new PropertyDescriptor(itemValue, objectValue.getClass());
                    Method valueGetter = valueDescriptor.getReadMethod();
                    objectValue = valueGetter.invoke(objectValue);
                }
            }
            return operation.test( String.valueOf(objectValue), String.valueOf(selectedValue));
        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR,"Erreur lors de l'évaluation du filtre dropdown", ex);
        }
        return false;
    }

    public T getSelectedValue() {
        return selectedValue;
    }

    public void setSelectedValue(T selectedValue) {
        this.selectedValue = selectedValue;
    }

}
