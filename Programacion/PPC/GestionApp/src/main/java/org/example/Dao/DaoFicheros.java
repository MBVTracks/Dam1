package org.example.Dao;

import java.io.*;
import java.util.Scanner;

public class DaoFicheros {
    private static Articulos articulos = new Articulos();
    private static String FICHERO = "C:\\Users\\rc\\Documents\\Programacion\\Programacion\\GestionApp\\src\\main\\java\\Articulos.txt";
    private static final String FICHEROB = "C:\\Users\\rc\\Documents\\Programacion\\Programacion\\GestionApp\\src\\main\\java\\Clientes.bin";

    public static void crearFicheros() throws IOException {
        File fichero1 = new File(FICHERO);
        File fichero2 = new File(FICHEROB);
        if (!fichero1.exists())
            fichero1.createNewFile();
        if (!fichero2.exists())
            fichero2.createNewFile();
    }
    public static void escribirFicheroTexto() {
        try {
            crearFicheros();
            FileWriter fw = new FileWriter(FICHERO);
                for (int i = 0; i < articulos.getListaArticulos().size(); i++) {
                    fw.write(articulos.getListaArticulos().get(i).toString());
                    fw.write("\n");
                }
                fw.close();
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero");
        }
    }
    public void leerFicheroTexto(){
        Scanner lector = null;
        try {
            lector = new Scanner(new File(FICHERO));
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }while (lector.hasNextLine()){
            String articulo = lector.nextLine();
            System.out.println(articulo);
        }
        lector.close();
    }
    //Binarios.
    public void escribirFicheroBinario(Usuarios usuarios){
        FileOutputStream ficheroB = null;
        try {
            ficheroB = new FileOutputStream(FICHEROB,true);
            ObjectOutputStream outputStream = new ObjectOutputStream(ficheroB);
            outputStream.writeObject(usuarios);
            System.out.println("Añadido a la biblioteca de clientes.");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            e.printStackTrace();
        }finally {
            try {
                assert ficheroB != null;
                ficheroB.close();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
    public void leerFicheroBinario(Usuarios usuarios){
        FileInputStream ficherB = null;
        try {
            ficherB = new FileInputStream(FICHEROB);
            ObjectInputStream objectInputStream = new ObjectInputStream(ficherB);
            usuarios = (Usuarios) objectInputStream.readObject();
            System.out.println(usuarios.toString());
        }catch (FileNotFoundException e){
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }finally {
            try {
                ficherB.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
