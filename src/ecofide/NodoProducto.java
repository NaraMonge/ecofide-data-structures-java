package ecofide;

public class NodoProducto {
    private ProductoReciclado dato;
    private NodoProducto siguiente;

    public NodoProducto(ProductoReciclado dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public ProductoReciclado getDato() { return dato; }
    public NodoProducto getSiguiente() { return siguiente; }
    public void setSiguiente(NodoProducto siguiente) { this.siguiente = siguiente; }
}
