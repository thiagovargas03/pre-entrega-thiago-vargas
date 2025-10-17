import java.util.ArrayList;
import java.util.Scanner;

public class listadoProductos {
    private ArrayList<Producto> productosDB = new ArrayList<>();
    private ArrayList<Pedidos> pedidosDB = new ArrayList<>();


    public void setProductosDB(ArrayList<Producto> productosDB){
        this.productosDB = productosDB;
    }

    public ArrayList<Producto> getProductosDB(){
        return productosDB;
    }

    public void agregarProducto(){
        Scanner entrada = new Scanner(System.in);
        Producto p = new Producto();
        String nombre;
        double precio;
        int cantidadStock;


        while(true){
            System.out.println("Ingrese el nombre del producto: ");
            nombre = entrada.nextLine();
            if(nombre != null && !nombre.trim().isEmpty()){
                break;
            }
            System.out.println("Por favor, ingresa un nombre valido");
        }
        p.setNombre(nombre);

        while (true){
            System.out.println("Ingrese el precio del producto: ");
            precio = entrada.nextDouble();
            if(precio >= 0){
                break;
            }
            System.out.println("Por favor,ingrese un precio valido");
        }
        p.setPrecio(precio);

        while (true){
            System.out.println("Ingrese la cantidad del producto: ");
            cantidadStock = entrada.nextInt();
            if(cantidadStock >= 0){
                break;
            }
            System.out.println("Por favor,ingrese una cantidad valida");
        }
        p.setCantidadStock(cantidadStock);
        productosDB.add(p);
        System.out.println("Producto añadido exitosamente!");
    }

    public void mostrarProductos(){
        if(productosDB.isEmpty()){
            System.out.println("No hay productos cargados");
            return;
        }

        System.out.println("------PRODUCTOS------");
        for(Producto p : productosDB){
            System.out.println("ID: " + p.id);
            System.out.println("Nombre: " + p.getNombre());
            System.out.println("Precio: " + p.getPrecio());
            System.out.println("Cantidad: " + p.getCantidadStock());
            System.out.println("---------------------");
        }
    }

    private void mostrarProducto(Producto p) {
        System.out.println("------PRODUCTO------");
        System.out.println("ID: " + p.id);
        System.out.println("Nombre: " + p.getNombre());
        System.out.println("Precio: " + p.getPrecio());
        System.out.println("Cantidad: " + p.getCantidadStock());
        System.out.println("--------------------");
    }

    public void buscarProductos() {
        Scanner entrada = new Scanner(System.in);
        int opcion;
        if (productosDB.isEmpty()) {
            System.out.println("No hay productos para buscar");
            return;
        }

        label:
        while (true) {
            Producto encontrado = null;
            System.out.println("""
                    Selecciona una opción para continuar:
                    0. Salir del buscador
                    1. Buscar por nombre
                    2. Buscar por ID
                    """);
            opcion = entrada.nextInt();
            entrada.nextLine();
                switch (opcion) {
                    case 0:
                        System.out.println("-Saliendo del buscador-");
                        break label;
                    case 1:
                        System.out.println("Ingrese el nombre del producto: ");
                        String nombreProducto = entrada.nextLine().trim();
                        boolean encontradoNombre = false;
                        for (Producto p : productosDB) {
                            if (p.getNombre().equalsIgnoreCase(nombreProducto)) {
                                encontrado = p;
                                encontradoNombre = true;
                                break;
                            }
                        }
                        if (!encontradoNombre) {
                            System.out.println("No existe un producto con ese nombre");
                        }
                        break;
                    case 2:
                        System.out.println("Ingrese el id del producto: ");
                        int idProducto;
                        boolean encontradoId = false;
                        idProducto = entrada.nextInt();
                        for (Producto p : productosDB) {
                            if (p.id == idProducto) {
                                encontrado = p;
                                encontradoId = true;
                                break;
                            }
                        }
                        if (!encontradoId) {
                            System.out.println("No existe un producto con ese ID");
                        }
                }
                if(encontrado != null){
                    mostrarProducto(encontrado);
                    int opcionMod;
                    boolean modificar = true;
                    while (modificar) {
                        System.out.println("""
                             Selecciona una opción para continuar:
                             0. Salir del editor
                             1. Editar precio
                             2. Editar stock
                             """);
                        opcionMod = entrada.nextInt();
                        entrada.nextLine();
                        switch (opcionMod){
                            case 0:
                                modificar = false;
                                break;
                            case 1:
                                System.out.println("Ingrese el nuevo precio:");
                                double nuevoPrecio= entrada.nextDouble();
                                encontrado.setPrecio(nuevoPrecio);
                                System.out.println("Precio modificado correctamente");
                                break;
                            case 2:
                                System.out.println("Ingrese la nueva cantidad de stock:");
                                int nuevoStock = entrada.nextInt();
                                encontrado.setCantidadStock(nuevoStock);
                                System.out.println("Stock modificado correctamente");
                                break;
                        }
                    }
                }
            }
        }

    public Producto buscarProductoId(int id){
        Producto encontrado = null;
        for (Producto p : productosDB){
            if (p.id == id){
                return encontrado = p;
            }
        }return encontrado;
    }

    public void eliminarProducto(){
            Scanner entrada = new Scanner(System.in);
            int idEliminado;
            Producto productoEliminado = null;
            System.out.println("Por favor, ingrese el ID del producto que desea eliminar:");
            idEliminado = entrada.nextInt();
            for(Producto p : productosDB){
                if(p.id == idEliminado){
                    productoEliminado = p;
                }
            }
            if (productoEliminado != null){
                productosDB.remove(productoEliminado);
                System.out.println("Producto eliminado correctamente");
            }else{
                System.out.println("No existe un producto con ese ID");
            }
        }

    public void crearPedido() {
        Scanner sc = new Scanner(System.in);
        Pedidos pedido = new Pedidos();

        while (true) {
            System.out.println("Ingrese ID del producto a agregar (0 para finalizar):");
            int id = sc.nextInt();
            sc.nextLine();

            if (id == 0) break;

            Producto prod = buscarProductoId(id);
            if (prod == null) {
                System.out.println("Producto no encontrado.");
                continue;
            }

            System.out.println("Ingrese la cantidad deseada:");
            int cantidad = sc.nextInt();
            sc.nextLine();

            pedido.agregarLinea(prod, cantidad);
        }

        pedidosDB.add(pedido);
    }

    public void mostrarPedidos() {
        if (pedidosDB.isEmpty()) {
            System.out.println("No hay pedidos registrados.");
            return;
        }

        for (int i = 0; i < pedidosDB.size(); i++) {
            System.out.println("Pedido #" + (i + 1) + ":");
            pedidosDB.get(i).mostrarPedido();
            System.out.println("----------------------------");
        }
    }

}





