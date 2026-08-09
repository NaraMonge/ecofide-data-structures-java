package ecofide;

public class PilaResiduos {
    private NodoResiduo cima;

    public void apilar(Residuo r) {
        NodoResiduo nuevo = new NodoResiduo(r);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public Residuo desapilar() {
        if (cima == null) return null;
        Residuo r = cima.getDato();
        cima = cima.getSiguiente();
        return r;
    }

    public String mostrar() {
        if (cima == null) return "La pila está vacía.";

        String s = "PILA (LIFO):\n";
        NodoResiduo aux = cima;
        int i = 1;

        while (aux != null) {
            s += i + ". " + aux.getDato() + "\n";
            aux = aux.getSiguiente();
            i++;
        }

        return s;
    }
}
