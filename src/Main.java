
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Producto> inventario = new ArrayList<>();

        inventario.add(new Electronico("E01", "Laptop ASUS", 1200.00, 15, 24));
        inventario.add(new Alimento("A01", "Leche Orgánica", 2.50, 100, "2026-08-15"));
        inventario.add(new Ropa("R01", "Chaqueta de Cuero", 85.00, 30, "L"));

        System.out.println("=== ESTADO INICIAL DEL INVENTARIO ===");
        for (Producto p : inventario) {
            System.out.println(p.obtenerDetalles());
            p.mostrarDescripcion();
            System.out.println("----------------------------------------------------------------");
        }

        System.out.println("\n=== EJECUTANDO OPERACIONES EN LOTE ===");
        for (Producto p : inventario) {
            p.aplicarDescuento(10.0);
            p.setCantidadStock(p.getCantidadStock() - 2);
        }

        System.out.println("\n=== ESTADO FINAL DEL INVENTARIO (POST-VENTA) ===");
        for (Producto p : inventario) {
            System.out.println(p.obtenerDetalles());
        }
    }
}

