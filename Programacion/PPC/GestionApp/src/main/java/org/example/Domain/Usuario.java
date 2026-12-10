package org.example.Domain;

import org.example.Dao.Pedidos;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Usuario implements Serializable {
    private String nickname;
    private List<Pedidos> pedidosList;
    public Usuario(){
        this.pedidosList = new ArrayList<Pedidos>();
        for (int i = 0; i < pedidosList.size(); i++) {
            System.out.println(pedidosList.get(i).toString());
        }
    }
    public Usuario(String nickname){
        this.nickname = nickname;
    }
    public Usuario(String nickname, List<Pedidos> pedidosList) {
        this.nickname = nickname;
        this.pedidosList = pedidosList;
    }

    public String getNickname() {
        return nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public List<Pedidos> getPedidosList() {
        return pedidosList;
    }

    public void setPedidosList(List<Pedidos> pedidosList) {
        this.pedidosList = pedidosList;
    }

    @Override
    public String toString() {
        return "Nombre = '" + nickname + '\'' +
                ", Factura = " + pedidosList;
    }
}
