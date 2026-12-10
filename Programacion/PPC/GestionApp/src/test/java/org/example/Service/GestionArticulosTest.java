package org.example.Service;

import org.example.Dao.DaoArticulosImplementacion;
import org.example.Domain.Articulo;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ExtendWith(MockitoExtension.class)

class GestionArticulosTest {
    @Mock
    private DaoArticulosImplementacion daoArticulosImplementacion;
    @InjectMocks
    private GestionArticulos gestionArticulos;
    private Articulo articulo;
    private List<Articulo> articuloList;
    private List<Articulo> articuloListAux;

    @Test
    void getDaoArticulos() {
    }

    @Test
    void aniadirCategoria() {
    }

    @Test
    void aniadirArticulo() {
    }

    @Test
    void quitarArticulo() {
    }

    @Test
    void testQuitarArticulo() {
    }

    @Test
    void modificarArticulo() {
    }

    @Test
    void testModificarArticulo() {
    }

    @Test
    void modificarPrecioArt() {
    }

    @Test
    void modificarCategoriaArt() {
    }

    @Test
    void comprobarStockArt() {
    }

    @Test
    void comprobarStockDisponibles() {
    }

    @Test
    void getArticulos() {
    }

    @Test
    void testGetArticulos() {
    }

    @Test
    void getArticulosCategoria() {
    }

    @Test
    void getArticulosDisponiblidad() {
    }

    @Test
    void getArticulosPrecio() {
    }

    @Test
    void escribirFicheroTexto() {
    }
}