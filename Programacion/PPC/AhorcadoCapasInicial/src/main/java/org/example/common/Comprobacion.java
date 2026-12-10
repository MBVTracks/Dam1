package org.example.common;
// Paquete Common. Se encarga de proporcionar servicios compartidos y de uso general a las otras capas. Se incluyen sevicios de autenticacion, manejo de excepciones...

public class Comprobacion {

    public static void categoriaOk(String categoria) throws CategoriaException {
        boolean esta = false;
        Categoria aux [] = Categoria.values();
        for(int i=0; i<aux.length && !esta;i++){
            if (aux[i].toString().equalsIgnoreCase(categoria)){
                //System.out.println(aux[i].toString()+" - ");
                esta=true;
            }
        }
        /*for(Categoria c: Categoria.values())
            System.out.println(c+"-");*/
        if (!esta)
            throw new CategoriaException(categoria);

    }
}



