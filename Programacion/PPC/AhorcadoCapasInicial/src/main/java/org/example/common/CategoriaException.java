/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package org.example.common;
// Paquete Common. Se encarga de proporcionar servicios compartidos y de uso general a las otras capas. Se incluyen sevicios de autenticacion, manejo de excepciones...

import java.util.Arrays;

/**
 *
 * @author examen
 */
public class CategoriaException extends Exception {

    public CategoriaException() {
        super("La categoria debe ser alguna de las siguientes"+ Arrays.toString(Categoria.values()));
    }

    public CategoriaException(String categoria) {
        super("La categoria "+ categoria+" no está permitida. Sólo son válidas:"+ Arrays.toString(Categoria.values()));
    }
}
