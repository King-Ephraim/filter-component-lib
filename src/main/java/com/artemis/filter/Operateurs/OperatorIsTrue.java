/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.Operateurs;

import java.time.LocalDate;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class OperatorIsTrue extends Operation {

    private static final OperatorIsTrue INSTANCE = new OperatorIsTrue();

    public static OperatorIsTrue getINSTANCE() {
        return INSTANCE;
    }

    private OperatorIsTrue() {
        super("IS_TRUE", 0);
    }

    @Override
    public String getDisplayName() {
        return "est vrai";
    }

    @Override
    public boolean test(String fieldValue, String value) {
        return false;
    }

    @Override
    public boolean test(Double fieldValue, Double value1, Double value2) {
        return false;
    }

    @Override
    public boolean test(LocalDate fieldValue, LocalDate date1, LocalDate date2) {
        return false;
    }

    @Override
    public boolean test(Boolean fieldValue, Boolean value) {
        return fieldValue.equals(value);
    }

    @Override
    public boolean test(Enum<?> fieldValue, Enum<?> value) {
        return false;
    }
    
    @Override
    public boolean test(Object fieldValue, Object value) {
        return false;
    }
    
    @Override
    public boolean test(Object fieldValue, List<?> values) {
        return false;
    }

}
