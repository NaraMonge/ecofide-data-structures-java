package ecofide;

import javax.swing.JOptionPane;

public class ListaResiduos {
    private NodoResiduo cabeza;

    public void agregarAlFinal(Residuo r) {
        NodoResiduo nuevo = new NodoResiduo(r);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoResiduo aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void mostrar(String titulo) {
        if (cabeza == null) {
            JOptionPane.showMessageDialog(null, "No hay residuos registrados.");
            return;
        }

        String s = "";
        NodoResiduo aux = cabeza;
        int i = 1;

        while (aux != null) {
            s += i + ". " + aux.getDato() + "\n";
            aux = aux.getSiguiente();
            i++;
        }

        JOptionPane.showMessageDialog(null, titulo + ":\n\n" + s);
    }
}
