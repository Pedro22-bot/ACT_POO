
public class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String id, String nombre, double precio, int cantidadStock, String fechaCaducidad) {
        super(id, nombre, precio, cantidadStock);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Producto alimenticio fresco de consumo e higiene controlada.");
    }

    @Override
    public String obtenerDetalles() {
        return String.format("ALIMENTO    -> ID: %s | Nombre: %s | Stock: %d | Precio: $%.2f | Vence: %s", 
                id, nombre, cantidadStock, precio, fechaCaducidad);
    }
}
