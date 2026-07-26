
public class Ropa extends Producto {
    private String talla;

    public Ropa(String id, String nombre, double precio, int cantidadStock, String talla) {
        super(id, nombre, precio, cantidadStock);
        this.talla = talla;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Prenda de vestir textil con materiales seleccionados de temporada.");
    }

    @Override
    public String obtenerDetalles() {
        return String.format("ROPA        -> ID: %s | Nombre: %s | Stock: %d | Precio: $%.2f | Talla: %s", 
                id, nombre, cantidadStock, precio, talla);
    }
}

