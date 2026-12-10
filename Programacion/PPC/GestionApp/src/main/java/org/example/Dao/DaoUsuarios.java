package org.example.Dao;

import org.example.Domain.Usuario;
import java.util.List;
import java.util.Map;

public interface DaoUsuarios {
    List<Pedidos> aniadirPedidosUsuario(String nickName);
    void getUsuarios(Map<Integer, Usuario> usuarioMap);

    Usuarios verUsuarios();
}
