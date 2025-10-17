public class Producto {
    private static int contadorId=1;
    public int id;
    private String nombre;
    private double precio;
    private int cantidadStock;

    public Producto(){
        this.id = contadorId++;
    }



    public String getNombre(){
        return nombre;
    }

    public void setNombre(String nombre){
        this.nombre = nombre;
    }



    public double getPrecio(){
        return precio;
    }

    public void setPrecio(double precio){
        this.precio = precio;
    }



    public int getCantidadStock(){
        return cantidadStock;
    }

    public void setCantidadStock(int cantidadStock){
        this.cantidadStock = cantidadStock;
    }
}
