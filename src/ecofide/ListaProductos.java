package ecofide;

import javax.swing.JOptionPane;

public class ListaProductos {
    private NodoProducto cabeza;

    public void agregarAlFinal(ProductoReciclado p) {
        NodoProducto nuevo = new NodoProducto(p);
        if (cabeza == null) cabeza = nuevo;
        else {
            NodoProducto aux = cabeza;
            while (aux.getSiguiente() != null) aux = aux.getSiguiente();
            aux.setSiguiente(nuevo);
        }
    }

    public void mostrar(String titulo) {
        if (cabeza == null) {
            JOptionPane.showMessageDialog(null, "No hay productos reciclados.");
            return;
        }

        String s = "";
        NodoProducto aux = cabeza;
        int i = 1;

        while (aux != null) {
            s += i + ". " + aux.getDato() + "\n";
            aux = aux.getSiguiente();
            i++;
        }

        JOptionPane.showMessageDialog(null, titulo + ":\n\n" + s);
    }
}

