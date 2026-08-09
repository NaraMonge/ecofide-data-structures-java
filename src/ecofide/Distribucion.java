package ecofide;

import java.time.LocalDate;

public class Distribucion {
    private static int contador = 1000;
    private int id;
    private int productoId;
    private String destino;
    private LocalDate fecha;

    public Distribucion(int productoId, String destino, LocalDate fecha) {
        this.id = contador++;
        this.productoId = productoId;
        this.destino = destino;
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "ID:" + id + " | Producto:" + productoId + " | " +
               "Destino:" + destino + " | Fecha:" + fecha;
    }
}
