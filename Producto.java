public abstract class Producto {
    private int codigo;
    private String descripcion;
    private double precio;

    public Producto(int codigo, String descripcion, double precio) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    // Métodos públicos para que los hijos accedan a los datos privados
    public double getPrecio() {
        return precio;
    }

    public String getDatos() {
        return codigo + ", " + descripcion + ", " + precio;
    }

    public abstract double calcularPrecioVenta();
    public abstract String toString();
}