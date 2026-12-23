/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.lignes;

import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.time.LocalDate;
import java.util.Arrays;

/**
 *
 * @author e-frame
 */
public class DateFilterLine extends FilterLine {

    private LocalDate date1;
    private LocalDate date2;
    
    @Override
    public Object getFilterValue() {
        if (operation.getValue() == 2) {
            return Arrays.asList(date1, date2);
        }
        return date1;

    }

    @Override
    public String getFieldType() {
        return "DATE";
    }

    @Override
    public boolean satisfied(Object object) {
        try {
            PropertyDescriptor pd = new PropertyDescriptor(this.filterableField.getName(), object.getClass());
            Method getter = pd.getReadMethod();
            LocalDate date = (LocalDate) getter.invoke(object);
            return operation.test(date,date1, date2);
        } catch (IntrospectionException | IllegalAccessException | InvocationTargetException ex) {
            System.getLogger(getClass().getName()).log(System.Logger.Level.ERROR, "Erreur lors de l'évaluation du filtre date", ex);
        }
        return false;
    }

    public LocalDate getDate1() {
        return date1;
    }

    public void setDate1(LocalDate date1) {
        this.date1 = date1;
    }

    public LocalDate getDate2() {
        return date2;
    }

    public void setDate2(LocalDate date2) {
        this.date2 = date2;
    }

}
