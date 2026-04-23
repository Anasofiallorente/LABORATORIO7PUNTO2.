import java.util.ArrayList;

public class Empresa {
    public static void main(String[] args) {
        // El ArrayList debe ser de la clase Padre (Producto)
        ArrayList<Producto> lista = new ArrayList<>();

        // Agregando instancias
        lista.add(new Perecedero(101, "Leche", 4000.0, 1));
        lista.add(new Perecedero(102, "Yogurt", 3000.0, 2));
        lista.add(new Perecedero(103, "Queso", 8000.0, 5));

        lista.add(new NoPerecedero(201, "Arroz", 5000.0, 'A'));
        lista.add(new NoPerecedero(202, "Sal", 1500.0, 'Z'));
        lista.add(new NoPerecedero(203, "Aceite", 12000.0, 'C'));

        System.out.println("--- INVENTARIO DE PRODUCTOS ---");
        for (Producto p : lista) {
            // Aquí se aplica el polimorfismo
            System.out.println(p.toString() + ", Precio Venta: " + p.calcularPrecioVenta());
        }
    }
}