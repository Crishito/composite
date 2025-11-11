import java.util.ArrayList;
import java.util.List;

// Componente base
interface ElementoPedido {
    double obtenerPrecio();   // retorna el precio total
    void mostrar(int nivel);  // muestra con indentación
}

// Hoja: Producto individual
class Producto implements ElementoPedido {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public double obtenerPrecio() {
        return precio;
    }

    @Override
    public void mostrar(int nivel) {
        System.out.println("  ".repeat(nivel) + "- Producto: " + nombre + " ($" + precio + ")");
    }
}

// Composite: Caja que puede contener varios elementos
class Caja implements ElementoPedido {
    private String nombre;
    private List<ElementoPedido> elementos = new ArrayList<>();

    public Caja(String nombre) {
        this.nombre = nombre;
    }

    public void agregar(ElementoPedido elemento) {
        elementos.add(elemento);
    }

    @Override
    public double obtenerPrecio() {
        double total = 0;
        for (ElementoPedido e : elementos) {
            total += e.obtenerPrecio(); // suma recursiva
        }
        return total;
    }

    @Override
    public void mostrar(int nivel) {
        System.out.println("  ".repeat(nivel) + "*Caja: " + nombre);
        for (ElementoPedido e : elementos) {
            e.mostrar(nivel + 1);
        }
    }
}

// Clase principal
public class Pedidos {
    public static void main(String[] args) {
        // Crear productos individuales
        Producto p1 = new Producto("Camiseta", 15.0);
        Producto p2 = new Producto("Pantalón", 30.0);
        Producto p3 = new Producto("Gorra", 10.0);
        Producto p4 = new Producto("Zapatos", 45.0);
        Producto p5 = new Producto("Cinturón", 8.0);
        Producto p6 = new Producto("Medicina", 42.0);

        // Crear cajas
        Caja cajaRopa = new Caja("Caja de Ropa");
        cajaRopa.agregar(p1);
        cajaRopa.agregar(p2);
        cajaRopa.agregar(p5);

        Caja cajaAccesorios = new Caja("Caja de Accesorios");
        cajaAccesorios.agregar(p3);
        cajaAccesorios.agregar(p4);

        // Caja principal que contiene otras cajas
        Caja cajaPrincipal = new Caja("Caja Principal del Pedido");
        cajaPrincipal.agregar(cajaRopa);
        cajaPrincipal.agregar(cajaAccesorios);
        cajaPrincipal.agregar(p6);

        // Mostrar contenido completo
        cajaPrincipal.mostrar(0);

        // Calcular el total del pedido
        System.out.println("\nTotal del pedido: $" + cajaPrincipal.obtenerPrecio());
    }
}
