package ecofide;

public class NodoDistribucion {
    private Distribucion dato;
    private NodoDistribucion siguiente;

    public NodoDistribucion(Distribucion dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Distribucion getDato() { return dato; }
    public NodoDistribucion getSiguiente() { return siguiente; }
    public void setSiguiente(NodoDistribucion sig) { this.siguiente = sig; }
}
