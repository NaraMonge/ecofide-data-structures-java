package ecofide;

public class Residuo {
    private static int contador = 1;
    private int id;
    private String nombre;
    private String tipo;
    private double cantidad;

    public Residuo(String nombre, String tipo, double cantidad) {
        this.id = contador++;
        this.nombre = nombre;
        this.tipo = tipo;
        this.cantidad = cantidad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getTipo() { return tipo; }
    public double getCantidad() { return cantidad; }

    @Override
    public String toString() {
        return "ID:" + id + " | " + nombre + " (" + tipo + ") - " + cantidad + " kg";
    }
}
