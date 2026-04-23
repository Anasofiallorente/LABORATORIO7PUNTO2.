public class NoPerecedero extends Producto {
    private char tipo;

    public NoPerecedero(int codigo, String descripcion, double precio, char tipo) {
        super(codigo, descripcion, precio);
        this.tipo = validarTipo(tipo);
    }

    private char validarTipo(char t) {
        t = Character.toUpperCase(t);
        if (t == 'A' || t == 'B' || t == 'C') return t;
        return 'B';
    }

    @Override
    public double calcularPrecioVenta() {
        double p = getPrecio();
        if (tipo == 'A') return p * 1.03;
        if (tipo == 'B') return p * 1.02;
        return p * 1.015;
    }

    @Override
    public String toString() {
        return "No Perecedero, " + getDatos() + ", " + tipo;
    }
}