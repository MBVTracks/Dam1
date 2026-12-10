package org.example.service;
// Paquete Service. Se encarga de la comunicacion entre las capas UI, Domain y Dao. Utiliza la logica de la capa de dominio (Domain) y los dato de la capa de acceso a datos (Dao).

import org.example.common.CategoriaException;
import org.example.domain.Elemento;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public interface IGestionElementos { // Clase interfaz. Todos los atributos son estaticos y todos sus metodos abstractos.
    public boolean isEmptyElementosList();
    public List<Elemento> getListaElementos();
    public boolean insertarElemento(Elemento Elemento);

    /**
     *
     * @param id
     * @param level
     * @param incognita
     * @param categoria si la categoria no es válida se lanzará una excepción y no será insertado el elememto
     * @return
     * @throws CategoriaException
     */
    // Metodos (abstractos)
    public boolean insertarElemento(int id, int level, String incognita, String categoria) throws CategoriaException;
    public List<Elemento> listar(String categoria);
    public List<Elemento> listar(int nivel, String categoria);
    public List<Elemento> listar (int nivel);
    public List<Elemento> listarElementos(boolean ascendente);
    public boolean modificarCategoria(int id, String categoria) throws CategoriaException;
    public boolean modificarElemento(int id, String incognita);

    public List<Elemento> getListaElementosCategoria(String categoria);

    public void eliminarElemento(Elemento Elemento);

    void eliminarElemento(int id);

    public void crearFicheros()throws IOException;
    public boolean cargarFichero() throws IOException, CategoriaException;
    public boolean escribirFichero() throws CategoriaException;
    public boolean escribirFicheroBinario();
    public boolean cargarFicheroBinario() throws FileNotFoundException;

    public String obtenerPalabraAleatoria();

}
