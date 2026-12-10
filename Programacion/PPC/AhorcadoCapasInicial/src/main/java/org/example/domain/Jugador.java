package org.example.domain;
// Paquete Domain. Esta capa recibe datos y los procesa. Se encarga de la logica de la aplicacion.

public class Jugador {
    //opcional nombre,
    private String nombre;

    public Jugador(String nombre) {
        this.nombre = nombre;
    }
    public Jugador(){

    }

    @Override
    public String toString() {
        return "Jugador{" +
                "nombre='" + nombre + '\'' +
                '}';
    }
}
