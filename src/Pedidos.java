import java.util.ArrayList;
import java.util.List;

public class Pedidos {
    private List<LineaPedido> lineas;

    public Pedidos() {
        this.lineas = new ArrayList<>();
    }

    public void agregarLinea(Producto producto, int cantidad) {
        if (producto.getCantidadStock() >= cantidad) {
            lineas.add(new LineaPedido(producto, cantidad));
            producto.setCantidadStock(producto.getCantidadStock() - cantidad);
        } else {
            System.out.println("No hay suficiente stock de " + producto.getNombre());
        }
    }

    public double costoTotal() {
        double total = 0;
        for (LineaPedido lp : lineas) {
            total += lp.getCosto();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("Productos en el pedido:");
        for (LineaPedido lp : lineas) {
            System.out.println(lp.getCantidad() + " x " + lp.getProducto().getNombre() +
                    " = $" + lp.getCosto());
        }
        System.out.println("Costo total: $" + costoTotal());
    }


}

