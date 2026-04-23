public class Perecedero extends Producto {
    private int diasACaducar;

    public Perecedero(int codigo, String descripcion, double precio, int dias) {
        super(codigo, descripcion, precio);
        this.diasACaducar = dias;
    }

    @Override
    public double calcularPrecioVenta() {
        double p = getPrecio();
        if (diasACaducar == 1) return p / 4;
        if (diasACaducar == 2) return p / 3;
        if (diasACaducar == 3) return p / 2;
        return p;
    }

    @Override
    public String toString() {
        return "Perecedero, " + getDatos() + ", " + diasACaducar;
    }
}