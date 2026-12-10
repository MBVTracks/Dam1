package org.example.service;

import org.example.common.CategoriaException;
import org.example.domain.Elemento;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

public class GestionJuego implements IGestionElementos{
    @Override
    public boolean isEmptyElementosList() {
        return false;
    }

    @Override
    public List<Elemento> getListaElementos() {
        return null;
    }

    @Override
    public boolean insertarElemento(Elemento Elemento) {
        return false;
    }

    @Override
    public boolean insertarElemento(int id, int level, String incognita, String categoria) throws CategoriaException {
        return false;
    }

    @Override
    public List<Elemento> listar(String categoria) {
        return null;
    }

    @Override
    public List<Elemento> listar(int nivel, String categoria) {
        return null;
    }

    @Override
    public List<Elemento> listar(int nivel) {
        return null;
    }

    @Override
    public List<Elemento> listarElementos(boolean ascendente) {
        return null;
    }

    @Override
    public boolean modificarCategoria(int id, String categoria) throws CategoriaException {
        return false;
    }

    @Override
    public boolean modificarElemento(int id, String incognita) {
        return false;
    }

    @Override
    public List<Elemento> getListaElementosCategoria(String categoria) {
        return null;
    }

    @Override
    public void eliminarElemento(Elemento Elemento) {

    }

    @Override
    public void eliminarElemento(int id) {

    }

    @Override
    public void crearFicheros() throws IOException {

    }

    @Override
    public boolean cargarFichero() throws IOException, CategoriaException {
        return false;
    }

    @Override
    public boolean escribirFichero() throws CategoriaException {
        return false;
    }

    @Override
    public boolean escribirFicheroBinario() {
        return false;
    }

    @Override
    public boolean cargarFicheroBinario() throws FileNotFoundException {
        return false;
    }

    @Override
    public String obtenerPalabraAleatoria() {
        return null;
    }
}
