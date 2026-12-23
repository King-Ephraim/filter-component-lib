/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import com.artemis.filter.champs.MultiSelectField;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class MultiSelectLine<T> extends FilterLine {

    private List<T> selectedValues = new ArrayList<>();

    @Override
    public Object getFilterValue() {
        return selectedValues;
    }

    @Override
    public String getFieldType() {
        return "MULTI_SELECT";
    }

    @Override
    public boolean satisfied(Object object) {

        if (selectedValues == null || selectedValues.isEmpty()) {
            return false;
        }

        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            Object objectValue = getter.invoke(object);
            if (this.filterableField instanceof MultiSelectField) {

                MultiSelectField<?> multiSelectField = (MultiSelectField<?>) this.filterableField;
                String itemValue = multiSelectField.getItemValue();
                if (itemValue != null && objectValue != null) {
                    PropertyDescriptor valueDescriptor = new PropertyDescriptor( itemValue, objectValue.getClass());
                    Method valueGetter = valueDescriptor.getReadMethod();
                    objectValue = valueGetter.invoke(objectValue);
                }
            }

            return operation.test(objectValue, selectedValues);

        } catch (IntrospectionException| IllegalAccessException| InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log( System.Logger.Level.ERROR, "Erreur lors de l'évaluation du filtre multi-select",ex);
            return false;
        }
    }

    public List<T> getSelectedValues() {
        return selectedValues;
    }

    public void setSelectedValues(List<T> selectedValues) {
        this.selectedValues = selectedValues;
    }
}