package org.example.Common;

import java.util.Arrays;

public class DestinoException extends Exception{
    public DestinoException() {
        super("El destino debe ser alguno de los siguientes: " + Arrays.toString(Destinos.values()));
    }

    public DestinoException(String destino) {
        super("El destino " + destino + " no está permitido. Sólo son válidos: " + Arrays.toString(Destinos.values()));
    }
}
