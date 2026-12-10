package org.example.ui;
// Paquete UI. En esta capa solo se muestran los datos por pantalla.

import org.example.common.Categoria;
import org.example.common.CategoriaException;
import org.example.common.Constantes;
import org.example.dao.Elementos;
import org.example.domain.Elemento;
import org.example.service.GestionElementos;
import org.example.service.GestionJuego;

import java.io.IOException;
import java.sql.SQLOutput;
import java.util.Scanner;

/**
 * Clase con métodos de administración para consola
 */
public class GestionDiccionario {
    private GestionElementos ge;
    private GestionJuego gj;//este es el que pide la palabra aleatoria a ge y arranca el juego con el constructor con parámetros, métodos jugar que interaccionan con el usuario
    private static final String pass = "2223";

    public static void identificacion() throws IOException {
        int intentos = 3;
        String contra;
        Scanner lector = new Scanner(System.in);
        System.out.println("Identificate para inciar sesion como administrador de juego. \nIntroduce contraseña: ");
        do {
            contra = lector.nextLine();
            if (contra.equals(pass)) {
                mostrarMenu();
                intentos = 0;
            } else {
                intentos--;
                System.out.println("Contraseña no valida, tienes " + intentos + " intentos más.");
                if (intentos == 0)
                    System.out.println("Has gastado todos los intentos, vuelve a intentarlo mas tarde.");
            }
        } while (intentos != 0);
    }

    public static int mostrarMenu() throws IOException {
        int num = 0;
        int id;
        boolean noNum = false;
        GestionElementos gestionElementos = new GestionElementos();
        Scanner lector = new Scanner(System.in);
        do {//Envuelve la excepcion en un bucle y no sale hasta que se introduce una opcion correcta.
            System.out.println(Constantes.MENU + "\n" + Constantes.OPCION1 + "\n" + Constantes.OPCION2 + "\n" + Constantes.OPCION3 + "\n" + Constantes.OPCION4 + "\n" + Constantes.OPCION5);
            try {
                num = lector.nextInt(); //tratar la excepción para evitar que se pare el programa si no introduce un número
                switch (num) {
                    case 1:
                        try {
                            gestionElementos.listarElementos(true).toString();
                            gestionElementos.escribirFichero();
                            for (int i = 0; i < gestionElementos.getListaElementos().size(); i++) {
                                System.out.println(gestionElementos.getListaElementos().get(i).toString());
                            }
                        } catch (CategoriaException e) {
                            throw new RuntimeException(e);
                        }
                        break;
                    case 2:

                        System.out.println("Introduce ID:");
                        int ideNuevo = lector.nextInt();
                        System.out.println("Introduce nivel:");
                        int levelNuevo = lector.nextInt();
                        lector.nextLine();
                        System.out.println("Introduce palabra a adivinar:");
                        String incogNueva = lector.nextLine();
                        boolean ok = false;
                        while (!ok) {
                            try {
                                System.out.println("Introduce categoria");
                                String categoriaNueva = lector.nextLine();
                                gestionElementos.insertarElemento(new Elemento(ideNuevo, levelNuevo, incogNueva, categoriaNueva));
                                ok=true;
                            } catch (CategoriaException e) {
                                System.out.println("Introduce una categoría válida (comedia/acción/)");

                            }
                        }

                        break;
                    case 3:
                        System.out.println("Introduce el ID del elemento para cambiar la palabra a adivinar: ");
                        id = lector.nextInt();
                        System.out.println("Introduce la nueva palabra: ");
                        lector.nextLine();
                        for (int i = 0; i < gestionElementos.getListaElementos().size(); i++) {
                            if (id == gestionElementos.getListaElementos().get(i).getId()) {
                                gestionElementos.modificarElemento(id, lector.nextLine());
                            }
                        }
                        System.out.println("Palabra cambiada");
                        break;
                    case 4:
                        System.out.println("Introduce el id del elemento que quieras borrar:");
                        id = lector.nextInt();
                        for (int i = 0; i < gestionElementos.getListaElementos().size(); i++) {
                            if (id == gestionElementos.getListaElementos().get(i).getId()) {
                                gestionElementos.eliminarElemento(gestionElementos.getListaElementos().get(i));
                            }
                        }
                        //gestionElementos.eliminarElemento(id);
                        break;
                    case 5:
                        System.out.println("Hasta luego!");
                        noNum = true;
                        break;
                    default:
                        System.out.println("Introduce un numero valido:");
                }
            } catch (RuntimeException e) {
                System.out.println("Introduce un numero");
                lector.close(); //Sirve para limpiar el escaner.
            }
        } while (noNum == false);
        return num;
    }
}
