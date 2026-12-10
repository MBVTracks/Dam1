package org.example.domain;
// Paquete Domain. Esta capa recibe datos y los procesa. Se encarga de la logica de la aplicacion.

import org.example.common.CategoriaException;
import org.example.common.Comprobacion;
import org.example.dao.Elementos;


public class Elemento implements Comparable{
    private int id;
    private int level;
    private String incognita;
    private String categoria;

    /**
     *
     * @param id identicador único de cada elemento, el String incognita puede tener espacios, mayúsculas, mínúsculas que no lo hagan único
     * @param level indica la dificultad que le asignamos a la incognita a adivinar por el tamaño de caracteres por ejemplo
     * @param incognita palabra a adivinar
     * @param categoria String que debe se un elemento de Categoria, si no lo es se lanzará CategoriaEx y así no se creará el objeto
     * @throws CategoriaException
     */

    public Elemento(int id, int level, String incognita, String categoria) throws CategoriaException {
        this.id = id;
        this.level = level;
        this.incognita = incognita;
        Comprobacion.categoriaOk(categoria);
        this.categoria = categoria;
    }
    public Elemento(int level, String incognita, String categoria) throws CategoriaException {
        this.id = Elementos.getAutonumerico();
        Elementos.setAutonumerico(Elementos.getAutonumerico()+1);
        this.level = level;
        this.incognita = incognita;
        Comprobacion.categoriaOk(categoria);
        this.categoria = categoria;
    }
    public Elemento(){

    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getIncognita() {
        return incognita;
    }

    public void setIncognita(String incognita) {
        this.incognita = incognita;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) throws CategoriaException {
        Comprobacion.categoriaOk(categoria);
        this.categoria = categoria;
    }

    @Override
    public int compareTo(Object o) {
        Elemento elemento = (Elemento) o;
        return (this.categoria.charAt(0) - elemento.categoria.charAt(0));

    }

    @Override
    public String toString() {
        return "id=" + id +
                ", level=" + level +
                ", incognita='" + incognita + '\'' +
                ", categoria='" + categoria + '\'';
    }
    public String toStringFichero(){
        return  id + ";" + level +";"+ incognita + ";" + categoria;

    }
    /**
     * Interfaz comparable: Al declararse, se implementa y se sobreescribe el metodo compareTo. Esto sirve para
     * ordenar el array del metodo getElementos de la clase DaoElementosImplementacion.*/

}
