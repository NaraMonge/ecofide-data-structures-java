package ecofide;

import java.time.LocalDate;

public class ProductoReciclado {
    private static int contador = 100;
    private int id;
    private String descripcion;
    private String material;
    private String lote;
    private LocalDate fecha;

    public ProductoReciclado(String descripcion, String material, String lote, LocalDate fecha) {
        this.id = contador++;
        this.descripcion = descripcion;
        this.material = material;
        this.lote = lote;
        this.fecha = fecha;
    }

    public int getId() { return id; }

    @Override
    public String toString() {
        return "ID:" + id + " | " + descripcion + " | " + material +
               " | Lote:" + lote + " | Fecha:" + fecha;
    }
}
