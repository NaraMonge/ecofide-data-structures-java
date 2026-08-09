package ecofide;

public class NodoResiduo {
    private Residuo dato;
    private NodoResiduo siguiente;

    public NodoResiduo(Residuo dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public Residuo getDato() { return dato; }
    public NodoResiduo getSiguiente() { return siguiente; }
    public void setSiguiente(NodoResiduo siguiente) { this.siguiente = siguiente; }
}
