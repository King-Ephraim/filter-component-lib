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
public class OperatorGreaterOrEqual extends Operation {

    private static final OperatorGreaterOrEqual INSTANCE = new OperatorGreaterOrEqual();

    public static OperatorGreaterOrEqual getINSTANCE() {
        return INSTANCE;
    }

    private OperatorGreaterOrEqual() {
        super("GREATER_OR_EQUAL", 1);
    }

    @Override
    public String getDisplayName() {
        return "supérieur ou égal";
    }

    @Override
    public boolean test(String fieldValue, String value) {
        return false;
    }

    @Override
    public boolean test(Double fieldValue, Double value1, Double value2) {
        return fieldValue >= value1;
    }

    @Override
    public boolean test(LocalDate valeurChamp, LocalDate date1, LocalDate date2) {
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
