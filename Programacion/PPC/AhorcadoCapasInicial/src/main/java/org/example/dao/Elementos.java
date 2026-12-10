package org.example.dao;
// Paquete Dao. En esta capa se almacenan los datos, colecciones, ficheros, bases de datos... aqui se definen las interfaces de acceso a datos que son que son implementados por los objetos DAO.

import com.github.javafaker.Faker;
import org.example.common.CategoriaException;
import org.example.common.Categoria;
import org.example.domain.Elemento;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Elementos {
    private final List<Elemento> elementos;
    private static int autonumerico; //Al pedirle al usuario que introduzca un ID, si este no quiere introducirlo, se generará un autonumerico aleatorio. Hay que comprobar que no se repita.
    public Elementos() throws IOException { // Constructor.
        this.elementos = new ArrayList<>();
        for (int i = 0; i < elementos.size(); i++) {
            //elementos.add(new Elemento(autonumerico++, 2, faker.pokemon().name(), Categoria.pokemon.name()));
            System.out.println(elementos.get(i).toString());
        }

    try {
        elementos.add(new Elemento(autonumerico++, 3, "El mejor verano de mi vida", Categoria.comedia.name()));
        elementos.add(new Elemento(autonumerico++, 3, "Mision Imposible IV fallout", Categoria.accion.name()));
        elementos.add(new Elemento(autonumerico++, 2, "Don Giovanni", Categoria.musica.name()));
        elementos.add(new Elemento(autonumerico++,1,"Vertigo",Categoria.thriller.name()));
        elementos.add(new Elemento(autonumerico++,2,"Ciudadano Kane",Categoria.drama.name()));
        elementos.add(new Elemento(autonumerico++,2,"Fantasia 2000",Categoria.musical.name()));
        elementos.add(new Elemento(autonumerico++,1,"IT",Categoria.miedo.name()));
        elementos.add(new Elemento(autonumerico++,1,"Batman",Categoria.accion.name()));
        elementos.add(new Elemento(autonumerico++,1,"Fornite",Categoria.videojuego.name()));
        elementos.add(new Elemento(autonumerico++,2,"Super Mario",Categoria.videojuego.name()));
        //librería generadora de elementos mediante categoria maven
        //Faker faker = new Faker();
        //String nombre = faker.gameOfThrones().character();
    }catch(CategoriaException e){
        System.out.println(e.getMessage());
    }

    //elementos = DaoElementosFicheros.leerFichero();
    }

    public List<Elemento> getElementos() {
        return elementos;
    }

    public Elementos (List<Elemento> elementos){
        this.elementos = elementos;
    }

    public static void setAutonumerico(int i) {
        autonumerico=i;
    }

    public List<Elemento> getListaelementos() {
        return elementos;
    }

    public static int getAutonumerico() {
        return autonumerico;
    }

    public void setListaelementos(List<Elemento> elementos) {
        this.elementos.clear();
        this.elementos.addAll(elementos);
    }
}

