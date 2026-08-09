package ecofide;

import java.time.LocalDate;
import javax.swing.JOptionPane;

public class Principal {
    public static void main(String[] args) {

        EcoFideService servicio = new EcoFideService();
        int opcion;

        do {
            String menu = """
                    SISTEMA ECOFIDE :D
                    
                    1. Registrar residuo
                    2. Ver residuos
                    3. Ver pila
                    4. Mover residuo a cola
                    5. Ver cola
                    6. Crear producto
                    7. Ver productos
                    8. Registrar distribución
                    9. Ver distribuciones
                    0. Salir
                    """;

            String input = JOptionPane.showInputDialog(menu);
            if (input == null) break;

            try { opcion = Integer.parseInt(input); }
            catch (Exception e) { JOptionPane.showMessageDialog(null, "Número inválido."); continue; }

            switch (opcion) {
                case 1 -> {
                    String n = JOptionPane.showInputDialog("Nombre:");
                    String t = JOptionPane.showInputDialog("Tipo:");
                    double c = Double.parseDouble(JOptionPane.showInputDialog("Cantidad (kg):"));
                    servicio.registrarResiduo(n, t, c);
                }
                case 2 -> servicio.mostrarResiduos();
                case 3 -> servicio.mostrarPila();
                case 4 -> servicio.moverDePilaACola();
                case 5 -> servicio.mostrarCola();
                case 6 -> {
                    String d = JOptionPane.showInputDialog("Descripción:");
                    String m = JOptionPane.showInputDialog("Material base:");
                    String l = JOptionPane.showInputDialog("Lote:");
                    LocalDate f = LocalDate.parse(JOptionPane.showInputDialog("Fecha (YYYY-MM-DD):"));
                    servicio.procesarResiduo(d, m, l, f);
                }
                case 7 -> servicio.mostrarProductos();
                case 8 -> {
                    int id = Integer.parseInt(JOptionPane.showInputDialog("ID del producto:"));
                    String dest = JOptionPane.showInputDialog("Destino:");
                    LocalDate f = LocalDate.parse(JOptionPane.showInputDialog("Fecha (YYYY-MM-DD):"));
                    servicio.registrarDistribucion(id, dest, f);
                }
                case 9 -> servicio.mostrarDistribuciones();
                case 0 -> JOptionPane.showMessageDialog(null, "Hasta luego️");
                default -> JOptionPane.showMessageDialog(null, "Opción inválida");
            }

        } while (true);
    }
}
