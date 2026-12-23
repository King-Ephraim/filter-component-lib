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
public class OperatorContains extends Operation {

    private static final OperatorContains INSTANCE = new OperatorContains();

    public static OperatorContains getINSTANCE() {
        return INSTANCE;
    }

    private OperatorContains() {
        super("CONTAINS", 1);
    }

    @Override
    public String getDisplayName() {
        return "contient";
    }

    @Override
    public boolean test(String fieldValue, String value) {
        return fieldValue.contains(value);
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
