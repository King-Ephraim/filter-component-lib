/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.Operateurs;


import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author e-frame
 */
public abstract class Operation implements Serializable{
    
    protected String code ;
    protected int value ;
    
    
    protected Operation(String code , int value){
        this.code = code ;
        this.value = value;
    }
    
    public abstract boolean test(String fieldValue , String value);
    public abstract boolean test(Double fieldValue ,Double value1 , Double value2);
    public abstract boolean test(LocalDate fieldValue , LocalDate date1 , LocalDate date2);
    public abstract boolean test(Boolean fieldValue , Boolean value);
    public abstract boolean test(Enum<?> fieldValue , Enum<?> value);
    public abstract boolean test(Object fieldValue , Object value);
    public abstract boolean test(Object fieldValue, List<?> values);

    
    public abstract String getDisplayName();

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }    

    @Override
    public int hashCode() {
        int hash = 5;
        hash = 37 * hash + Objects.hashCode(this.code);
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Operation other = (Operation) obj;
        return Objects.equals(this.code, other.code);
    }
    
    public static Operation fromCode(String code) {

        if (code == null) {
            return null;
        }

        return switch (code) {

            case "EQUAL" -> OperatorEqual.getINSTANCE();
            case "NOT_EQUAL" -> OperatorNotEqual.getINSTANCE();
            
            case "IN" -> OperatorIn.getINSTANCE();
            case "NOT_IN" -> OperatorNotIn.getINSTANCE();

            case "CONTAINS" -> OperatorContains.getINSTANCE();
            case "STARTS_WITH" -> OperatorStartsWith.getINSTANCE();
            case "ENDS_WITH" -> OperatorEndsWith.getINSTANCE();

            case "GREATER_THAN" -> OperatorGreaterThan.getINSTANCE();
            case "GREATER_OR_EQUAL" -> OperatorGreaterOrEqual.getINSTANCE();

            case "LESS_THAN" -> OperatorLessThan.getINSTANCE();
            case "LESS_OR_EQUAL" -> OperatorLessOrEqual.getINSTANCE();

            case "BETWEEN" -> OperatorBetween.getINSTANCE();

            case "IS_TRUE" -> OperatorIsTrue.getINSTANCE();
            case "IS_FALSE" -> OperatorIsFalse.getINSTANCE();

            case "BEFORE" -> OperatorBefore.getINSTANCE();
            case "AFTER" -> OperatorAfter.getINSTANCE();

            default -> null;
        };
    }
}
