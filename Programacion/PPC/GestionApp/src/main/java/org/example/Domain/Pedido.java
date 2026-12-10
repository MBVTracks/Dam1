package org.example.Domain;

import org.example.Common.Comprobacion;
import org.example.Common.DestinoException;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.List;



public class Pedido implements Serializable { //usar lombok
    private static int autonumericoPedido;
    private int idPedido;
    private String destino;
    private String nickName;
    private LocalDate localDate = LocalDate.now();
    private List<Articulo> carrito;
    private boolean finalizado;

    public Pedido(){
    }
    public Pedido(String destino, String nickName, LocalDate localDate, List<Articulo> carrito, boolean finalizado) throws DestinoException {
        autonumericoPedido++;
        this.idPedido = autonumericoPedido;
        this.destino = Comprobacion.destinoOk(destino);
        this.nickName = nickName;
        this.localDate = localDate;
        this.carrito = carrito;
        this.finalizado = finalizado;
    }

    public List<Articulo> getCarrito() {
        return carrito;
    }

    public void setCarrito(List<Articulo> carrito) {
        this.carrito = carrito;
    }

    //precio obteniendo la suma total de los getters List<Articulos>

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }
    public String getDestino() {
        return destino;
    }

    public void setDestinos(String destino) {
        this.destino = destino;
    }

    public LocalDate getLocalDate() {
        return localDate;
    }

    public void setLocalDate(LocalDate localDate) {
        this.localDate = localDate;
    }

    public boolean isFinalizado() {
        return finalizado;
    }

    public void setFinalizado(boolean finalizado) {
        this.finalizado = finalizado;
    }

    @Override
    public String toString() {
        return "ID Pedido = " + idPedido +
                ", Destino = " + destino +
                ", Fecha = " + localDate +
                ", Producto(s) = " + carrito;
    }
}
