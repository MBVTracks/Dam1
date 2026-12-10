package org.example.dao;
// Paquete Dao. En esta capa se almacenan los datos, colecciones, ficheros, bases de datos... aqui se definen las interfaces de acceso a datos que son que son implementados por los objetos DAO.

import org.example.domain.Elemento;
import java.util.List;

public interface DaoElementos { // Clase interfaz. Todos los atributos son estaticos y todos sus metodos abstractos.
    // Metodos.
    public boolean isEmptyElementosList() ;
    public boolean insertarElemento(Elemento elemento) ;
    public boolean insertarElemento(int id, int level, String incognita, String categoria);
    public List<Elemento> getElementosCategoria(String categoria);
    public List<Elemento> getElementosNivelCategoria(int nivel, String categoria);
    public List<Elemento> getElementosNivel (int nivel);
    public List<Elemento> getElementos(boolean ascendente);
    public List<Elemento> getElementos();
    public boolean modificarCategoria(int id, String categoria);
    public boolean modificarElemento(int id, String incognita);
    public void eliminarElemento(Elemento elemento);
    public void eliminarElemento(int id);
    }
