package org.example.service;
// Paquete Service. Se encarga de la comunicacion entre las capas UI, Domain y Dao. Utiliza la logica de la capa de dominio (Domain) y los dato de la capa de acceso a datos (Dao).

import org.example.common.CategoriaException;
import org.example.common.Constantes;
import org.example.dao.DaoElementos;
import org.example.dao.DaoElementosFicheros;
import org.example.dao.DaoElementosImplementacion;
import org.example.domain.Elemento;

import java.io.*;
import java.util.List;
import java.util.Scanner;

public class GestionElementos implements IGestionElementos { // Clase que implementa la interfaz IGestionElementos heredando sus metodos.

    private final DaoElementos daoElementos;


    public GestionElementos() throws IOException {
        this.daoElementos = new DaoElementosImplementacion();
    } // Constructor que tiene por parametros la clase DaoElementosImplementacion del paquete dao.

    public GestionElementos(DaoElementos daoElementos) {
        this.daoElementos = daoElementos;
    } //Constructor que tiene por parametros DaoElementos del paquete dao.

    // Metodos de la interfaz IGestionElementos
    @Override
    public boolean isEmptyElementosList() {
        return daoElementos.isEmptyElementosList();
    }

    @Override
    public List<Elemento> getListaElementos() { // ?
        return daoElementos.getElementos(true);
    }


    @Override
    public boolean insertarElemento(Elemento Elemento) {
        return daoElementos.insertarElemento(Elemento);
    }

    @Override
    public boolean insertarElemento(int id, int level, String incognita, String categoria) throws CategoriaException {
        return daoElementos.insertarElemento(id, level, incognita, categoria);
    }

    @Override
    public List<Elemento> listar(String categoria) {
        return daoElementos.getElementosCategoria(categoria);
    }

    @Override
    public List<Elemento> listar(int nivel, String categoria) {
        return daoElementos.getElementosNivelCategoria(nivel, categoria);
    }

    @Override
    public List<Elemento> listar(int nivel) {
        return daoElementos.getElementosNivel(nivel);
    }

    @Override
    public List<Elemento> listarElementos(boolean ascendente) {
        return daoElementos.getElementos(ascendente);
    }

    @Override
    public boolean modificarCategoria(int id, String categoria) throws CategoriaException {
        return daoElementos.modificarCategoria(id, categoria);
    }

    @Override
    public boolean modificarElemento(int id, String incognita) {
        return daoElementos.modificarElemento(id, incognita);
    }

    @Override
    public List<Elemento> getListaElementosCategoria(String categoria) {
        return daoElementos.getElementosCategoria(categoria);
    }

    @Override
    public void eliminarElemento(Elemento Elemento) {
    }

    @Override
    public void eliminarElemento(int id) {
        daoElementos.eliminarElemento(id);
    }

    @Override
    public void crearFicheros() {
        String direccion = "C:\\Users\\SHERE\\Documents\\Cursos\\DAM2022\\Programacion\\3ra ev\\Repostorio Gema\\TerceraEvaluacion\\AhorcadoCapas\\AhorcadoCapasInicial\\Biblioteca.txt";
        File biblioteca;
        biblioteca = new File(direccion);
        try {
            if (biblioteca.createNewFile() == false)
                System.out.println("Archivo creado.");
        } catch (IOException e) {
            System.out.println(e);
        }
    }

    @Override
    public boolean cargarFichero() throws IOException { //Leer
        String direccion = "C:\\Users\\SHERE\\Documents\\Cursos\\DAM2022\\Programacion\\3ra ev\\Repostorio Gema\\TerceraEvaluacion\\AhorcadoCapas\\AhorcadoCapasInicial\\Biblioteca.txt";

        try {
            BufferedReader lector = new BufferedReader(new FileReader(direccion));
            String linea = lector.readLine();
            while(linea != null){
                linea = lector.readLine();
                System.out.println(linea);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return false;
    }

    @Override
    public boolean escribirFichero() throws CategoriaException {

        Scanner lector = new Scanner(System.in);
        String direccion = "C:\\Users\\1dam\\Documents\\AhorcadoCapas\\AhorcadoCapasInicial\\Biblioteca.txt";
        try {
            PrintWriter escribir = new PrintWriter(direccion);
            for (int i = 0; i < daoElementos.getElementos().size() ; i++) {
                escribir.println(daoElementos.getElementos().get(i).toStringFichero());
            }
            escribir.close();
        } catch (IOException e) {
            lector.close();
            throw new RuntimeException(e);
        }
        return false;
    }
    @Override
    public boolean escribirFicheroBinario() {
        return DaoElementosFicheros.escribirFicheroBinario(daoElementos.getElementos());
    }

    @Override
    public boolean cargarFicheroBinario(){ //Leer
        try {
            ObjectInputStream objectInputStream = new ObjectInputStream(new FileInputStream(Constantes.FICHEROB));
            //Para leer datos:
            //objectInputStream.readObject.
        } catch (IOException e) {
            throw new RuntimeException(e);
        }return false;
    }

    @Override
    public String obtenerPalabraAleatoria() {

        return null;
    }


}