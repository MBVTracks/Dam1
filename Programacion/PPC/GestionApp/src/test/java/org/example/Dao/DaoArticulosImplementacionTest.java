package org.example.Dao;

import org.example.Common.Categoria;
import org.example.Common.CategoriaException;
import org.example.Domain.Articulo;
import org.example.Service.GestionArticulos;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
@TestMethodOrder(OrderAnnotation.class)
@ExtendWith(MockitoExtension.class)

class DaoArticulosImplementacionTest {
    @Mock
    private DaoArticulosImplementacion daoArticulosImplementacion;
    @InjectMocks
    private GestionArticulos gestionArticulos;
    private Articulo articulo;
    private List<Articulo> articuloList;
    private List<Articulo> articuloListAux;

    @BeforeEach
    void setUp() throws CategoriaException {
        articuloList = new ArrayList<Articulo>();
        articuloListAux = new ArrayList<Articulo>();
        articulo = new Articulo("Cable RGB", String.valueOf(Categoria.CABLES), 3.5, false);
    }
    @Test
    @Order(1)
    void aniadirArticulo() throws CategoriaException {
        articuloList.add(new Articulo("Cable RGB", String.valueOf(Categoria.CABLES), 3.5, false));
        Mockito.when(daoArticulosImplementacion.aniadirArticulo("Cable RGB", String.valueOf(Categoria.CABLES), 3.5, false))
                .thenReturn(articuloList);
        articuloListAux = gestionArticulos.aniadirArticulo("Cable RGB", String.valueOf(Categoria.CABLES), 3.5, false);
        assertEquals(articuloList,articuloListAux);
    }
    @Nested
    class quitarArticulo {
        @Test
        @Order(2)
        void quitarArticuloTest() {
            int id = 1;
            Mockito.when(daoArticulosImplementacion.quitarArticulo(id)).thenReturn(true);
            boolean result = gestionArticulos.quitarArticulo(id);
            assertEquals(articuloList.isEmpty(),result);
        }
        @Test
        @Order(3)
        void testQuitarArticulo() {
            articuloList.add(articulo);
            articuloList.remove(articulo);
            Mockito.when(daoArticulosImplementacion.quitarArticulo(articulo)).thenReturn(true);
            boolean result = gestionArticulos.quitarArticulo(articulo);
            assertEquals(articuloList.isEmpty(),result,"Artículo eliminado.");
        }

    }
    @Nested
    class modificarArticulo{
        @Test
        @Order(6)
        void testModificarArticulo() throws CategoriaException {
            int id = 1;
            String categoria = String.valueOf(Categoria.valueOf("SONIDO"));
            Mockito.when(daoArticulosImplementacion.modificarArticulo(id, categoria)).thenReturn(true);
            boolean result = gestionArticulos.modificarArticulo(1, String.valueOf(Categoria.valueOf("SONIDO")));
            assertTrue(result);
        }
        @Test
        @Order(5)
        void modificarPrecioArt() {
            int id = 1;
            double precio = 99.99;
            Mockito.when(daoArticulosImplementacion.modificarPrecioArt(id,precio)).thenReturn(true);
            boolean result = gestionArticulos.modificarPrecioArt(1, 99.99);
            assertEquals(daoArticulosImplementacion.modificarPrecioArt(id,precio),result);
        }

        @Test
        @Order(4)
        void modificarCategoriaArt() throws CategoriaException {
            int id = 1;
            String categoria = String.valueOf(Categoria.valueOf("DJ"));
            Mockito.when(daoArticulosImplementacion.modificarCategoriaArt(id,categoria)).thenReturn(articuloList);
            articuloListAux = gestionArticulos.modificarCategoriaArt(1,String.valueOf(Categoria.valueOf("DJ")));
            assertEquals(articuloList,articuloListAux);
        }

    }
    @Nested
    class stocks{
        @Test
        @Order(7)
        void comprobarStockArt() {
            int id = 2;
            Mockito.when(daoArticulosImplementacion.comprobarStockArt(id)).thenReturn(articuloList);
            articuloListAux = gestionArticulos.comprobarStockArt(2);
            assertEquals(articuloList,articuloListAux);
        }
        @Test
        @Order(8)
        void comprobarStockDisponibles() {
            Mockito.when(daoArticulosImplementacion.comprobarStockDisponibles(true)).thenReturn(articuloList);
            articuloListAux = gestionArticulos.comprobarStockDisponibles(true);
            assertEquals(articuloList,articuloListAux);
        }
    }
    @Nested
    class obtenerArticulos{
        @Test
        @Order(9)
        void getArticulos() {
            Mockito.when(daoArticulosImplementacion.getArticulos()).thenReturn(articuloList);
            articuloList = gestionArticulos.getArticulos();
            assertEquals(articuloList, articuloListAux);
        }
        @Test
        @Order(10)
        void testGetArticulos() {
            Mockito.when(daoArticulosImplementacion.getArticulos(true)).thenReturn(articuloList);
            articuloList = gestionArticulos.getArticulos(true);
            assertTrue(true);
        }
    }
}