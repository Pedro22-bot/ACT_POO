
public class Electronico extends Producto {
    private int garantiaMeses;

    public Electronico(String id, String nombre, double precio, int cantidadStock, int garantiaMeses) {
        super(id, nombre, precio, cantidadStock);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public void mostrarDescripcion() {
        System.out.println("Dispositivo Electrónico de alta tecnología con soporte técnico incluido.");
    }

    @Override
    public String obtenerDetalles() {
        return String.format("ELECTRONICO -> ID: %s | Nombre: %s | Stock: %d | Precio: $%.2f | Garantía: %d meses", 
                id, nombre, cantidadStock, precio, garantiaMeses);
    }
}

