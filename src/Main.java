import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    listadoProductos productos = new listadoProductos();
    Scanner entrada = new Scanner(System.in);
    int opcionUsuario;

    System.out.println("Bienvenido al sistema de compras de nuestra app");
    label:
    while(true){
        System.out.println("""
                Selecciona una opción para continuar:
                0. Terminar ejecución
                1. Agregar un producto
                2. Mostrar productos
                3. Buscar y editar un producto
                4. Eliminar producto
                5. Crear pedido
                6. Listar pedidos
                """);
        opcionUsuario = entrada.nextInt();

        switch (opcionUsuario){
            case 0 -> {
                System.out.println("Gracias por usar la app");
                break label;
            }
            case 1 -> productos.agregarProducto();
            case 2 -> productos.mostrarProductos();
            case 3 -> productos.buscarProductos();
            case 4 -> productos.eliminarProducto();
            case 5 -> productos.crearPedido();
            case 6 -> productos.mostrarPedidos();
        }
    }

    }

}
