package ecofide;

import javax.swing.JOptionPane;

public class ListaDistribuciones {
    private NodoDistribucion cabeza;

    public void agregarAlFinal(Distribucion d) {
        NodoDistribucion nuevo = new NodoDistribucion(d);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            NodoDistribucion aux = cabeza;
            while (aux.getSiguiente() != null) {
                aux = aux.getSiguiente();
            }
            aux.setSiguiente(nuevo);
        }
    }

    public void mostrar(String titulo) {
        if (cabeza == null) {
            JOptionPane.showMessageDialog(null, "No hay distribuciones registradas.");
            return;
        }

        String s = "";
        NodoDistribucion aux = cabeza;
        int i = 1;

        while (aux != null) {
            s += i + ". " + aux.getDato() + "\n";
            aux = aux.getSiguiente();
            i++;
        }

        JOptionPane.showMessageDialog(null, titulo + ":\n\n" + s);
    }
}
