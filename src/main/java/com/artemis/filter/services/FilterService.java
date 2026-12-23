/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.services;

import com.artemis.filter.lignes.FilterLine;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author e-frame
 */
public class FilterService<T> {

    public List<T> filter(List<T> objects, List<FilterLine> filters) {
        List<T> results = new ArrayList<>();
        for (T objet : objects) {

            boolean valid = true;
            for (FilterLine filtre : filters) {
                if (!filtre.satisfied(objet)) {
                    valid = false;
                    break;
                }
            }

            if (valid) {
                results.add(objet);
            }
        }
        return results;
    }
}
