/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.artemis.filter.exceptions;

/**
 *
 * @author e-frame
 */
public class UnknownOperationException extends RuntimeException {

    public UnknownOperationException(String code) {
        super("Code d'opération inconnu : " + code);
    }
}
