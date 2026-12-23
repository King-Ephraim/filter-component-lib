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
public class OperatorBetween extends Operation {

    private static final OperatorBetween INSTANCE = new OperatorBetween();

    public static OperatorBetween getINSTANCE() {
        return INSTANCE;
    }

    private OperatorBetween() {
        super("BETWEEN", 2);
    }

    @Override
    public String getDisplayName() {
        return "entre";
    }

    @Override
    public boolean test(String fieldValue, String value) {
        return false;
    }

    @Override
    public boolean test(Double fieldValue, Double value1, Double value2) {
        return fieldValue >= value1 && fieldValue <= value2;
    }

    @Override
    public boolean test(LocalDate fieldValue, LocalDate date1, LocalDate date2) {
        return !fieldValue.isBefore(date1) && !fieldValue.isAfter(date1);
    }

    @Override
    public boolean test(Boolean fieldValue, Boolean value) {
        return false;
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
