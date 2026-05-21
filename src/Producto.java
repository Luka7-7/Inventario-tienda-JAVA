import java.io.Serializable;
public class Producto implements Serializable {
    private String nombre, color, marca;
    private double precio, costoCompra;
    private int codigo;
    private static int serie=100;
    private int repeticiones;
    Producto(){
        this.codigo=serie++;
    }
    Producto(int codigo){
        this.codigo=codigo;
    }
    Producto(String nombre, double costoCompra, double precio, String color, String marca, int repeticiones){
        this.nombre=nombre;
        this.repeticiones=repeticiones;
        this.costoCompra=costoCompra;
        this.precio=precio;
        this.color=color;
        this.marca=marca; 
        this.codigo=serie++;
    }
    Producto(String nombre,int codigo, double costoCompra, double precio, String color, String marca, int repeticiones){
        this.nombre=nombre;
        this.costoCompra=costoCompra;
        this.repeticiones=repeticiones;
        this.precio=precio;
        this.color=color;
        this.marca=marca; 
        this.codigo=codigo;
    }
    public static void AjustarCodigo(int code){
        if (serie<=code) {
            serie=code+1;//con esto me aseguro que el codigo no se repita y siga desde donde se dejo
        }
    }
    public int getRepeticiones(){
        return this.repeticiones;
    }
    public void SetRepeticiones(int repeticiones){
        this.repeticiones=repeticiones;
    }
    public double getCostoCompra(){
        return this.costoCompra;
    }
    public void setCostoCompra(double costoCompra){
        this.costoCompra=costoCompra;
    }

    public static void Reducir(){
        serie--;
    }
    public String getNombre() {
        return this.nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getColor() {
        return this.color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public String getMarca() {
        return this.marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }
    public double getPrecio() {
        return this.precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public int getCodigo() {
        return this.codigo;
    }
    @Override
    public String toString(){
        return "El producto cuenta con los siguientes datos \nNombre: " + this.nombre +"\nPrecio: $" + this.precio +"\nColor: " + this.color + "\nMarca: " + this.marca + "\nCodigo: " + this.codigo;
    }
    @Override
    public boolean equals(Object obj){
        Producto aux;
        if(obj instanceof Producto){
            aux = (Producto) obj;
            return (this.codigo==aux.codigo);
        }
        return false;
    }
}
