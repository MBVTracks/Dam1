package org.example.Dao;

import org.example.Common.Categoria;
import org.example.Common.DestinoException;
import org.example.Domain.Articulo;
import org.example.Domain.Pedido;
import org.example.Domain.Usuario;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


public class DaoPedidosImplementacion implements DaoPedidos{
    private Pedido pedido;
    private Pedidos pedidos;
    private Articulos articulos = new Articulos();
    private Usuarios usuarios;
    private static List<Articulo> aux = new ArrayList<Articulo>();
    private static List<Pedido> aux2 = new ArrayList<Pedido>();
    private static List<Usuario> aux3 = new ArrayList<Usuario>();
    public DaoPedidosImplementacion() throws IOException {
        pedidos = new Pedidos();
        pedido = new Pedido();
    }
    public DaoPedidosImplementacion(Pedidos pedidos, Pedido pedido) throws IOException {
        this.pedidos = pedidos;
        this.pedido = pedido;

    }
    @Override
    public boolean listaVacia() {
        if(pedido.getCarrito().size() == 0){
            return true;
        }
        return false;
    }

    @Override
    public List<Articulo> getArticulos() throws IOException { //Todos los articulos (Clase admin).
        List<Articulo> auxList = new ArrayList<Articulo>();
        for (int i = 0; i < articulos.getListaArticulos().size(); i++) {
            if (articulos.getListaArticulos().get(i).isDisponibilidad() == true)
                auxList.add(articulos.getListaArticulos().get(i));
        }
        return auxList;
    }

    @Override
    public boolean aniadirArticulo(int id) throws IOException { //Articulos que añade el usuario.
        List<Articulo> articuloList = new ArrayList<>();
        for (int i = 0; i < articulos.getListaArticulos().size(); i++) {
            if (articulos.getListaArticulos().get(i).getId() == id && articulos.getListaArticulos().get(i).isDisponibilidad() == true){
                articuloList.add(articulos.getListaArticulos().get(i));
                return true;
            }
        }
        return false;
    }

    @Override
    public List<Articulo> verCarrito(){ //Articulos que puede ver el usuario en su carrito.
        if (aux.size() == 0){
            return null;
        }
        return aux;
    }

    @Override
    public Pedido aniadirPedido(String destino, String nickName, LocalDate localDate, List<Articulo> carrito, boolean finalizado) throws DestinoException { //Se añade UN solo pedido.
        List<Articulo> articuloList = new ArrayList<Articulo>();
        for (int i = 0; i < aux.size(); i++) {
            articuloList.add(aux.get(i));
            if (carrito.isEmpty()){
                return null;
            }else{
                pedido = new Pedido(destino, nickName, localDate, articuloList, true);
            }
        }
        aux.clear();
        return pedido;
    }

    @Override
    public List<Pedido> aniadirPedidos(Pedido pedido) throws DestinoException { //Array de pedidos. Falta por completar.
        aux2.add(pedido);
        return aux2;
    }

    @Override
    public List<Pedido> getPedidos(List<Pedido> aux2) { //Clase pedidos.
        for (int i = 0; i < aux2.size(); i++) {
            aux2.get(i);
        }
        return aux2;
    }


    @Override
    public boolean quitarArticulo(int id) {
        for (int i = 0; i < aux.size(); i++){
            if (aux.get(i).getId() == id){
                aux.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean quitarArticulo(Articulo articulo) {
        return aux.remove(articulo);
    }

    @Override
    public boolean quitarTodosArticulos() {
        for (int i = 0; i < aux.size(); i++) {
            aux.removeAll(aux);
        }
        return true;
    }

    @Override
    public boolean quitarTodosPedidos() {
        for (int i = 0; i < aux2.size(); i++) {
            aux2.removeAll(aux2);
        }
        return false;
    }

    @Override
    public void nuevoArticulo() {
        aux.clear();
        articulos = new Articulos(aux);
    }


    //POR MIRAR.
    @Override
    public void listarDestinos() {

    }

    @Override
    public void aniadirDestino(String destino) {

    }

    @Override
    public void verFechaPedido(int idPedido) {
        for (int i = 0; i < pedido.getCarrito().size(); i++) {
            if (pedido.getCarrito().get(i).getId() == idPedido){
                pedido.getLocalDate();
            }
        }
    }

    @Override
    public void comprobarDestinoPedido(int idPedido) {
        for (int i = 0; i < pedido.getCarrito().size(); i++) {
            if(pedido.getCarrito().get(i).getId() == idPedido){
                pedido.getDestino();
            }
        }
    }

    @Override
    public void mostrarPedidosPosteriores(LocalDate localdate) {
        for (int i = 0; i < pedido.getCarrito().size(); i++) {
            if(pedido.getLocalDate().isBefore(localdate)){
                pedido.getCarrito().get(i);
            }
        }
    }

    @Override
    public void listarPedidosEntregados() {

    }
    @Override
    public void crearPackArt(Categoria categoria) {

    }
    public Map<String, List<Pedidos>> obtenerPedidosUsuario(){
        //this.pedidos.getPedidos()
        //Ver censo estadística (gitHub)
        return null;

    }

    @Override
    public String toString() {
        return "DaoPedidosImplementacion{" +
                "pedidos=" + pedidos +
                ", pedido=" + pedido +
                ", articulos=" + articulos +
                '}';
    }
}
