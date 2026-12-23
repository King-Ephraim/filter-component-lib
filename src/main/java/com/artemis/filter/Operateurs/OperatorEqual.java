/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.Operateurs;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author e-frame
 */
public class OperatorEqual extends Operation {

    private static final OperatorEqual INSTANCE = new OperatorEqual();

    public static OperatorEqual getINSTANCE() {
        return INSTANCE;
    }

    private OperatorEqual() {
        super("EQUAL", 1);
    }

    @Override
    public String getDisplayName() {
        return "egal à";
    }

    @Override
    public boolean test(String fieldValue, String value) {
        return fieldValue.equals(value);
    }

    @Override
    public boolean test(Double fieldValue, Double value1, Double value2) {
        return Objects.equals(fieldValue, value1);
    }

    @Override
    public boolean test(LocalDate fieldValue, LocalDate date1, LocalDate date2) {
        return fieldValue.equals(date1);
    }

    @Override
    public boolean test(Boolean fieldValue, Boolean value) {
        return false;
    }

    @Override
    public boolean test(Enum<?> fieldValue, Enum<?> value) {
        return fieldValue.equals(value);
    }

    @Override
    public boolean test(Object fieldValue, Object value) {
        return Objects.equals(fieldValue, value);
    }

    @Override
    public boolean test(Object fieldValue, List<?> values) {
        return false;
    }
}
