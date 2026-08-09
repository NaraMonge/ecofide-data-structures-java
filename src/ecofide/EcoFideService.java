package ecofide;

import java.time.LocalDate;
import javax.swing.JOptionPane;

public class EcoFideService {

    private ListaResiduos listaResiduos = new ListaResiduos();
    private PilaResiduos pila = new PilaResiduos();
    private ColaResiduos cola = new ColaResiduos();
    private ListaProductos productos = new ListaProductos();
    private ListaDistribuciones distribuciones = new ListaDistribuciones();

    public void registrarResiduo(String nombre, String tipo, double cantidad) {
        if (nombre == null || nombre.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un nombre.");
            return;
        }
        if (tipo == null || tipo.equals("")) {
            JOptionPane.showMessageDialog(null, "Debe ingresar un tipo.");
            return;
        }
        if (cantidad <= 0) {
            JOptionPane.showMessageDialog(null, "Cantidad inválida.");
            return;
        }

        Residuo r = new Residuo(nombre, tipo, cantidad);
        listaResiduos.agregarAlFinal(r);
        pila.apilar(r);

        JOptionPane.showMessageDialog(null, "Residuo registrado:\n" + r);
    }

    public void mostrarResiduos() { listaResiduos.mostrar("Residuos registrados"); }
    public void mostrarPila() { JOptionPane.showMessageDialog(null, pila.mostrar()); }
    public void mostrarCola() { JOptionPane.showMessageDialog(null, cola.mostrar()); }

    public void moverDePilaACola() {
        Residuo r = pila.desapilar();
        if (r == null) JOptionPane.showMessageDialog(null, "Pila vacía.");
        else {
            cola.encolar(r);
            JOptionPane.showMessageDialog(null, "Movido a cola:\n" + r);
        }
    }

    public void procesarResiduo(String desc, String mat, String lote, LocalDate fecha) {
        Residuo r = cola.desencolar();
        if (r == null) {
            JOptionPane.showMessageDialog(null, "Cola vacía.");
            return;
        }
        if (desc.equals("") || mat.equals("") || lote.equals("")) {
            JOptionPane.showMessageDialog(null, "Complete todos los campos.");
            return;
        }

        ProductoReciclado p = new ProductoReciclado(desc, mat, lote, fecha);
        productos.agregarAlFinal(p);

        JOptionPane.showMessageDialog(null, "Producto creado:\n" + p);
    }

    public void mostrarProductos() { productos.mostrar("Productos reciclados"); }

    public void registrarDistribucion(int prodId, String destino, LocalDate fecha) {
        if (destino.equals("")) {
            JOptionPane.showMessageDialog(null, "Ingrese destino.");
            return;
        }

        Distribucion d = new Distribucion(prodId, destino, fecha);
        distribuciones.agregarAlFinal(d);

        JOptionPane.showMessageDialog(null, "Distribución registrada:\n" + d);
    }

    public void mostrarDistribuciones() { distribuciones.mostrar("Distribuciones registradas"); }
}
