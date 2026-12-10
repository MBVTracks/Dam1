package org.example.dao;
// Paquete Dao. En esta capa se almacenan los datos, colecciones, ficheros, bases de datos... aqui se definen las interfaces de acceso a datos que son que son implementados por los objetos DAO.

import org.example.common.Categoria;
import org.example.common.CategoriaException;
import org.example.domain.Elemento;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DaoElementosImplementacion implements DaoElementos{
    // Clase Elemento instanciado como atributo.
    protected final Elementos lista;

    public DaoElementosImplementacion() throws IOException {
        this.lista = new Elementos();
    }
    // Metodos heredados de la interfaz DaoElementos.
    @Override
    public boolean isEmptyElementosList() {
        if(lista.getListaelementos().size() == 0)
            return true;
        else
            return false;
    }

    @Override
    public boolean insertarElemento(Elemento elemento) {
        return lista.getElementos().add(elemento);
    }

    @Override
    public boolean insertarElemento(int id, int level, String incognita, String categoria) {
        try {
            return lista.getListaelementos().add(new Elemento(id,level,incognita,categoria));
        } catch (CategoriaException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Elemento> getElementosCategoria(String categoria) {
        /**Declaracion de un nuevo array dinamico que devuelve si hay mas de una categoria.
         * Con el bucle for comprueba si hay mas de una categoria en la lista de elementos y de ser asi
         * lo añade a la lista2 y la devuelve y si no hay categoria devuelve un null*/
        ArrayList<Elemento> lista2 = new ArrayList<Elemento>();
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).equals(categoria)){
                lista2.add(lista.getListaelementos().get(i));
            }
        }if (lista2.size() > 0)
            return lista2;
        return null;
    }

    @Override
    public List<Elemento> getElementosNivelCategoria(int nivel, String categoria) { // Introduce nivel y categoria por parametros y te devuelve una lista de los elementos.
        /**Declaracion de un nuevo array dinamico que devuelve si hay mas de una categoria.
         * Con el bucle for comprueba si hay mas de una categoria en la lista de elementos y de ser asi
         * lo añade a la lista2 y la devuelve y si no hay categoria devuelve un null*/
        ArrayList<Elemento> lista2 = new ArrayList<Elemento>();
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).getLevel() == (nivel) && lista.getListaelementos().get(i).equals(categoria))
                lista2.add(lista.getListaelementos().get(i));
        }
        if (lista2.size() > 0)
            return lista2;
        return null;
    }

    @Override
    public List<Elemento> getElementosNivel(int nivel) {
        /**Declaracion de un nuevo array dinamico que devuelve si hay mas de una categoria.
         * Con el bucle for comprueba si hay mas de una categoria en la lista de elementos y de ser asi
         * lo añade a la lista2 y la devuelve y si no hay categoria devuelve un null*/
        ArrayList<Elemento> lista2 = new ArrayList<Elemento>();
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).getLevel() == (nivel))
                lista2.add(lista.getListaelementos().get(i));
        }if (lista2.size() > 0)
            return lista2;
        return null;
    }

    @Override
    public List<Elemento> getElementos(boolean ascendente) {
        ArrayList<Elemento> lista2 = new ArrayList<Elemento>(lista.getListaelementos());
        Collections.sort(lista2);

        return lista2;
    }
    @Override
    public List<Elemento> getElementos() {
        return lista.getListaelementos();
    }
    @Override
    public void eliminarElemento(Elemento elemento) {
        //Elimina un elemento de la lista dado un elemento por parametro.
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).equals(elemento))
                lista.getListaelementos().remove(elemento);
        }
    }

    @Override
    public void eliminarElemento(int id) {
        // Elimina un elemento de la lista introduciendo el id por parametro.
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).getId() == id)
                lista.getListaelementos().remove(i);
        }
    }

    @Override
    public boolean modificarCategoria(int id, String categoria) {
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).getId() == id && lista.getListaelementos().get(i).equals(categoria)) {
                try {
                    lista.getListaelementos().get(i).setCategoria(categoria);
                    return true;
                } catch (CategoriaException e) {
                    System.out.println("Categoría no adecuada");
                }
            }
        }
        return false;
    }

    @Override
    public boolean modificarElemento(int id, String incognita) {
        for (int i = 0; i < lista.getListaelementos().size(); i++) {
            if (lista.getListaelementos().get(i).getId() == id || lista.getListaelementos().get(i).equals(incognita)){
                lista.getListaelementos().get(i).setIncognita(incognita);
                return true;
            }
        }
        return false;
    }

    @Override
    public String toString() {
        return "DaoElementosImplementacion{" +
                "lista=" + lista +
                '}';
    }
}
