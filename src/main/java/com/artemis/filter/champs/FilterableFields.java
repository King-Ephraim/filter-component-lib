package com.artemis.filter.champs;

import com.artemis.filter.Operateurs.Operation;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FilterableFields implements Serializable {

    private List<FilterableField> champs;

    private FilterableFields() {
        this.champs = new ArrayList<>();
    }

    public static FilterableFields nouveau() {
        return new FilterableFields();
    }

    /* TEXT FIELD */
    public FilterableFields text(String name, String displayName) {
        TextField field = new TextField(name, displayName);
        this.champs.add(field);
        return this;
    }

    public FilterableFields text(String name, String displayName, Operation defaultOperation) {
        TextField field = new TextField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public FilterableFields text(String name, String displayName, Operation defaultOperation, String defaultValue) {
        TextField field = new TextField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public FilterableFields text(String name, String displayName, Operation defaultOperation, String defaultValue, Operation... operations) {
        TextField field = new TextField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* NUMBER FIELD */
    public FilterableFields number(String name, String displayName) {
        NumberField field = new NumberField(name, displayName);
        this.champs.add(field);
        return this;
    }

    public FilterableFields number(String name, String displayName, Operation defaultOperation) {
        NumberField field = new NumberField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public FilterableFields number(String name, String displayName, Operation defaultOperation, Double defaultValue1, Double defaultValue2) {
        NumberField field = new NumberField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(List.of(defaultValue1, defaultValue2));
        this.champs.add(field);
        return this;
    }

    public FilterableFields number(String name, String displayName, Operation defaultOperation, Double defaultValue, Operation... operations) {
        NumberField field = new NumberField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* DATE FIELD */
    public FilterableFields date(String name, String displayName) {
        DateField field = new DateField(name, displayName);
        this.champs.add(field);
        return this;
    }

    public FilterableFields date(String name, String displayName, Operation defaultOperation) {
        DateField field = new DateField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public FilterableFields date(String name, String displayName, Operation defaultOperation, LocalDate defaultValue1, LocalDate defaultValue2) {
        DateField field = new DateField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(List.of(defaultValue1, defaultValue2));
        this.champs.add(field);
        return this;
    }

    public FilterableFields date(String name, String displayName, Operation defaultOperation, LocalDate defaultValue, Operation... operations) {
        DateField field = new DateField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* BOOLEAN FIELD */
    public FilterableFields bool(String name, String displayName) {
        BooleanField field = new BooleanField(name, displayName);
        this.champs.add(field);
        return this;
    }

    public FilterableFields bool(String name, String displayName, Operation defaultOperation) {
        BooleanField field = new BooleanField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public FilterableFields bool(String name, String displayName, Operation defaultOperation, Boolean defaultValue) {
        BooleanField field = new BooleanField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public FilterableFields bool(String name, String displayName, Operation defaultOperation, Boolean defaultValue, Operation... operations) {
        BooleanField field = new BooleanField(name, displayName);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* ENUM FIELD */
    public FilterableFields enumeration(String name, String displayName, Class<? extends Enum<?>> enumClass) {
        EnumField field = new EnumField(name, displayName, enumClass);
        this.champs.add(field);
        return this;
    }

    public FilterableFields enumeration(String name, String displayName, Class<? extends Enum<?>> enumClass, Operation defaultOperation) {
        EnumField field = new EnumField(name, displayName, enumClass);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public FilterableFields enumeration(String name, String displayName, Class<? extends Enum<?>> enumClass, Operation defaultOperation, String defaultValue) {
        EnumField field = new EnumField(name, displayName, enumClass);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public FilterableFields enumeration(String name, String displayName, Class<? extends Enum<?>> enumClass, Operation defaultOperation, String defaultValue, Operation... operations) {
        EnumField field = new EnumField(name, displayName, enumClass);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* DROP DOWN FIELD */
    public <T> FilterableFields dropDown(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {
        DropDownField<T> field = new DropDownField<>(name, displayName, possibleValues, itemLabel, itemValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields dropDown(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation) {
        DropDownField<T> field = new DropDownField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields dropDown(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, T defaultValue) {
        DropDownField<T> field = new DropDownField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields dropDown(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, T defaultValue, Operation... operations) {
        DropDownField<T> field = new DropDownField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* CHECK BOX FIELD */
    public <T> FilterableFields checkBox(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {
        CheckBoxField<T> field = new CheckBoxField<>(name, displayName, possibleValues, itemLabel, itemValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields checkBox(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation) {
        CheckBoxField<T> field = new CheckBoxField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields checkBox(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, List<T> defaultValue) {
        CheckBoxField<T> field = new CheckBoxField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields checkBox(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, List<T> defaultValue, Operation... operations) {
        CheckBoxField<T> field = new CheckBoxField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* RADIO FIELD */
    public <T> FilterableFields radio(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {
        RadioField<T> field = new RadioField<>(name, displayName, possibleValues, itemLabel, itemValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields radio(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation) {
        RadioField<T> field = new RadioField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields radio(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, T defaultValue) {
        RadioField<T> field = new RadioField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields radio(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, T defaultValue, Operation... operations) {
        RadioField<T> field = new RadioField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    /* MULTI SELECT FIELD */
    public <T> FilterableFields multiSelect(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue) {
        MultiSelectField<T> field = new MultiSelectField<>(name, displayName, possibleValues, itemLabel, itemValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields multiSelect(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation) {
        MultiSelectField<T> field = new MultiSelectField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields multiSelect(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, List<T> defaultValue) {
        MultiSelectField<T> field = new MultiSelectField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    public <T> FilterableFields multiSelect(String name, String displayName, List<T> possibleValues, String itemLabel, String itemValue, Operation defaultOperation, List<T> defaultValue, Operation... operations) {
        MultiSelectField<T> field = new MultiSelectField<>(name, displayName, possibleValues, itemLabel, itemValue);
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);
        configureOperations(field, defaultOperation, operations);
        field.setDefaultValue(defaultValue);
        this.champs.add(field);
        return this;
    }

    private void configureOperations(FilterableField field, Operation defaultOperation, Operation... operations) {
        field.validateOperation(defaultOperation);
        field.setDefaultOperation(defaultOperation);

        if (operations.length > 0) {
            List<Operation> availableOperations = new ArrayList<>();
            availableOperations.add(defaultOperation);

            for (Operation operation : operations) {
                field.validateOperation(operation);

                if (!availableOperations.contains(operation)) {
                    availableOperations.add(operation);
                }
            }

            field.setPossibleOperations(availableOperations);
        }

    }

    public List<FilterableField> getFields() {
        return champs;
    }
}
