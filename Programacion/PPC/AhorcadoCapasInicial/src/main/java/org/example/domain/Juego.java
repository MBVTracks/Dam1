package org.example.domain;
// Paquete Domain. Esta capa recibe datos y los procesa. Se encarga de la logica de la aplicacion.

import org.example.common.CategoriaException;
import org.example.service.GestionElementos;
import org.example.ui.GestionDiccionario;

import java.io.IOException;
import java.io.Serializable;
import java.util.Scanner;

public class Juego {
    //pensar en los atributos que definen el estado del juego en ese instante para que que si lo paran se pueda recuperar
    private Elemento aAdivinar; //o el String directamente
    private Jugador jugador;
    private int intentos;
    private int dificultad; //opcional, aquí o por elemento.

    public Juego(Elemento aAdivinar, Jugador jugador, int intentos, int dificultad) {
        this.aAdivinar = aAdivinar;
        this.jugador = jugador;
        this.intentos = intentos;
        this.dificultad = dificultad;
    }
    public Juego(){

    }



    public void jugar() throws IOException { //Version sin terminar, queda preguntar al usuario si quiere jugar por categoria o nivel de dificultad y preguntar en cada ronda si quiere seguir (s/n).
        int aleatorio;
        String palabra = null;
        Scanner lector = new Scanner(System.in);
        GestionElementos gestionElementos = new GestionElementos();
        aleatorio = (int) (Math.random()*gestionElementos.getListaElementos().size()); //Escoge un numero al azar entre la longitud de los elementos (max) y 1 (min).
        System.out.println("Adivina la palabra: ");
        /*for (int i = 0; i < gestionElementos.getListaElementos().size(); i++) {
            if (aleatorio == gestionElementos.getListaElementos().get(i).getId()){
                palabra = gestionElementos.getListaElementos().get(i).getIncognita().toLowerCase(); //Si el random generado es igual al ID de alguno de los elementos entonces..
            }
        }*/ //pasarlo al gestionElementos y hacer una llamada para obtener la palabra, bajar intentos si falla y volver a obtener palabra para nuevo juego
        System.out.println(palabra); //Ayuda, esto en la version final no sale.
        char palabraTrozos[] = new char[palabra.length()];
        for (int i = 0; i < palabra.length(); i++) {
            palabraTrozos[i] = palabra.charAt(i); //Pasa esa incognita a un array de caracteres.
            if (palabra.charAt(i) == ' ')
                palabraTrozos[i] = ' ';
            else
                palabraTrozos[i] = '_';
            System.out.print(palabraTrozos[i]);
        }
        boolean fin = false;
        char letraUsuario;
        int numGuiones = 0;
        int aux = 0;
        do{
            System.out.println("\nIntroduce una letra:");
            letraUsuario = lector.next().charAt(0); //El usuario introduce letra por letra con el objetivo de adivinar la palabra.
            for (int i = 0; i < palabra.length(); i++) {
                if (palabra.charAt(i) == letraUsuario){ //Si la palabra introducida es igual a una letra que este en una posicion de la palabra...
                    palabraTrozos[i] = letraUsuario; //la letra se muestra.
                    if (palabraTrozos[i] != '_' || palabraTrozos[i] != ' ') {
                        numGuiones += 1;
                        if (numGuiones == palabraTrozos.length){ //Si el array de caracteres es distinto a los guiones bajos o a espacios, el contador se va sumando.
                            fin = true; //Cuando no hayan mas guiones, salimos del bucle.
                        }
                    }
                }
                System.out.print(palabraTrozos[i]);
            }
        }while (fin != true);
        if (fin == true)
            System.out.println("\nEnhorabuena has ganado!\n"); //Una vez se salga del bucle se imprime el mensaje de enhorabuena y se vuelve al menu.
    }
    public static void cargarPartida(){
        System.out.println("Proximamente.");
    }
    public static void Panel(){ //el static está mal
        int opcion = 0;
        Scanner lector = new Scanner (System.in);
        System.out.println("Bienvenido al juego del ahorcado:");
        do {
            try{
                System.out.println("Pulsa 1 para jugar. \nPulsa 2 para cargar partida. \nPulsa 3 para entrar como administrador de juego. \nPulsa 4 para salir.");
                opcion = lector.nextInt();
                if (opcion == 1){
                    Juego juego = new Juego(); //llamada a gestionjuego/gestionelemento
                    juego.jugar();
                }else if (opcion == 2){
                    cargarPartida();
                }else if (opcion == 3){
                    GestionDiccionario.identificacion();
                }else if (opcion == 4){
                    System.out.println("Hasta luego!");
                }else
                    System.out.println("Introduce una opcion valida:");
            }catch (RuntimeException | IOException e){
                System.out.println("Introduce una opcion valida:");
                lector.next();
            }
        }while(opcion != 4);

    }
    public int getIntentos() {
        return intentos;
    }

    public void setIntentos(int intentos) {
        this.intentos = intentos;
    }
}
