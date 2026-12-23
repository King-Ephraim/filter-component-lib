/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.components;

import com.artemis.filter.Operateurs.Operation;
import com.artemis.filter.champs.FilterableField;
import com.artemis.filter.lignes.FilterLine;
import jakarta.faces.component.FacesComponent;
import jakarta.faces.component.UINamingContainer;
import java.util.List;

/**
 *
 * @author e-frame
 */
@FacesComponent("filterComponent")
public class FilterComponent extends UINamingContainer {

    private String selectedField;

    public void addFilterRow(List<FilterableField> fields, List<FilterLine> lines) {
        if (this.selectedField != null && !this.selectedField.isBlank()) {
            FilterableField field = fields.stream()
                    .filter(c -> c.getName().equals(selectedField))
                    .findFirst()
                    .orElse(null);
            if (field != null) {
                Operation operation = field.getDefaultOperation();
                if (operation == null && field.getPossibleOperations() != null && !field.getPossibleOperations().isEmpty()) {
                    operation = field.getPossibleOperations().get(0);
                }
                FilterLine line = field.createFilterRow(field, operation);
                lines.add(line);
                selectedField = "";
            }
        }
    }

    public void deleteFilterRow(FilterLine line, List<FilterLine> lines) {
        lines.remove(line);
    }

    public String getSelectedField() {
        return selectedField;
    }

    public void setSelectedField(String selectedField) {
        this.selectedField = selectedField;
    }

}
