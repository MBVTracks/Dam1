package org.example.Common;
// Paquete Common. Se encarga de proporcionar servicios compartidos y de uso general a las otras capas. Se incluyen sevicios de autenticacion, manejo de excepciones...
public class Comprobacion {
    public static void categoriaOk(String categoria) throws CategoriaException {
        boolean existe = false;
        Categoria aux [] = Categoria.values();
        for(int i=0; i<aux.length && !existe;i++){
            if (aux[i].toString().equalsIgnoreCase(categoria)){
                //System.out.println(aux[i].toString()+" - ");
                existe = true;
            }
        }
        /*for(Categoria c: Categoria.values())
            System.out.println(c+"-");*/
        if (!existe)
            throw new CategoriaException(categoria);

    }

    public static String destinoOk(String destino) throws DestinoException {
        boolean existe = false;
        Destinos aux [] = Destinos.values();
        for (int i = 0; i < aux.length && !existe ; i++) {
            if (aux[i].toString().equalsIgnoreCase(destino)){
                existe = true;
            }
        }
        if (!existe){
            throw new DestinoException(destino);
        }
        return destino;
    }
}
