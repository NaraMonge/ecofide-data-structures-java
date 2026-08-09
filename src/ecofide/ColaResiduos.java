package ecofide;

public class ColaResiduos {
    private NodoResiduo frente, fondo;

    public void encolar(Residuo r) {
        NodoResiduo nuevo = new NodoResiduo(r);
        if (fondo == null) {
            frente = fondo = nuevo;
        } else {
            fondo.setSiguiente(nuevo);
            fondo = nuevo;
        }
    }

    public Residuo desencolar() {
        if (frente == null) return null;
        Residuo r = frente.getDato();
        frente = frente.getSiguiente();
        if (frente == null) fondo = null;
        return r;
    }

    public String mostrar() {
        if (frente == null) return "La cola está vacía.";

        String s = "COLA (FIFO):\n";
        NodoResiduo aux = frente;
        int i = 1;

        while (aux != null) {
            s += i + ". " + aux.getDato() + "\n";
            aux = aux.getSiguiente();
            i++;
        }
        return s;
    }
}

