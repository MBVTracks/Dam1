package org.example.Dao;

import org.example.Common.Categoria;
import org.example.Common.CategoriaException;
import org.example.Domain.Articulo;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class DaoArticulosImplementacion implements DaoArticulos{

    private Articulos lista;

    public DaoArticulosImplementacion() throws IOException {
        this.lista = new Articulos();
    }

    public DaoArticulosImplementacion(Articulos lista) {
        this.lista=lista;
    }

    //Admin
    @Override
    public List<Articulo> aniadirArticulo(String nombre, String categoria, double precio, boolean disponibilidad) {
        List<Articulo> articuloList = new ArrayList<Articulo>();
        try {
            articuloList.add(new Articulo(nombre, categoria,precio, disponibilidad));
        }catch (CategoriaException e){
            e.getMessage();
        }
        return articuloList;
    }

    @Override
    public boolean quitarArticulo(int id) {
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).getId() == id){
                lista.getListaArticulos().remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean quitarArticulo(Articulo articulo) {
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).equals(articulo))
                lista.getListaArticulos().remove(articulo);
            return true;
        }return false;
    }
    public boolean modificarArticulo (int id, String categoria) throws CategoriaException {
        Articulo articulo = lista.getListaArticulos().stream().filter(a->a.getId()==id).findFirst().orElse(null);
        if (articulo!= null)
            articulo.setCategoria(categoria);
        return true;
    }


    @Override
    public boolean modificarPrecioArt(int id, double precio) {
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).getId() == id){
                lista.getListaArticulos().get(i).setPrecio(precio);
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Articulo> modificarCategoriaArt(int id, String categoria) {
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).getId() == id){
                try {
                    lista.getListaArticulos().get(i).setCategoria(categoria);
                } catch (CategoriaException e) {
                    throw new RuntimeException(e);
                }
            }
        }
        return lista.getListaArticulos();
    }

    @Override
    public List<Articulo> comprobarStockArt(int id) {
        List<Articulo> aux = new ArrayList<Articulo>();
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).getId() == id){
                aux.add(lista.getListaArticulos().get(i));
                return aux;
            }
        }
        return null;
    }

    @Override
    public List<Articulo> comprobarStockDisponibles(boolean disponibilidad) {
        List<Articulo> aux = new ArrayList<Articulo>();
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).isDisponibilidad() == disponibilidad){
                aux.add(lista.getListaArticulos().get(i));
            }
        }
        if (aux.size() > 0)
            return aux;
        return null;
    }

    @Override
    public List<Articulo> getArticulos() {
        return lista.getListaArticulos();
    }


    @Override
    public List<Articulo> getArticulos(boolean ascendente) {
        ArrayList<Articulo> lista2 = new ArrayList<Articulo>(lista.getListaArticulos());
        Collections.sort(lista2);
        return lista2;
    }

    @Override
    public List<Articulo> getArticulosCategoria(String categoria) {
        List<Articulo> listaAux = new ArrayList<Articulo>();
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (Categoria.valueOf(categoria).equals(lista.getListaArticulos().get(i).getCategoria())){
                listaAux.add(lista.getListaArticulos().get(i));
            }
        }if (listaAux.size() > 0)
            return listaAux;
        return null;
    }


    @Override
    public List<Articulo> getArticulosDisponiblidad(boolean disponibilidad) {
        ArrayList<Articulo> listaAux = new ArrayList<Articulo>();
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).isDisponibilidad() == (disponibilidad))
                listaAux.add(lista.getListaArticulos().get(i));
        }if (listaAux.size() > 0)
            return listaAux;
        return null;
    }

    @Override
    public List<Articulo> getArticulosPrecio(double precio) {
        ArrayList<Articulo> listaAux = new ArrayList<Articulo>();
        for (int i = 0; i < lista.getListaArticulos().size(); i++) {
            if (lista.getListaArticulos().get(i).getPrecio() == precio)
                listaAux.add(lista.getListaArticulos().get(i));
        }if (listaAux.size() > 0)
            return listaAux;
        return null;
    }

    @Override
    public String toString() {
        return "DaoArticulosImplementacion{" +
                "lista =" + lista +
                '}';
    }
}
