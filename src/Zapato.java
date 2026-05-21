public class Zapato extends Producto{
    private String material;
    private double talla;
    Zapato(){
        super();
    }
    Zapato(String nombre,double costoCompra, double precio, String color, String marca,int repeticiones, double talla, String material){
        super(nombre, costoCompra, precio, color, marca, repeticiones);
        this.talla=talla;
        this.material=material;
    }
    Zapato(String nombre,int codigo,double costoCompra, double precio, String color, String marca,int repeticiones, double talla, String material){
        super(nombre, codigo, costoCompra, precio, color, marca, repeticiones);
        this.talla=talla;
        this.material=material;
    }
    Zapato(int codigo){
        super(codigo);
    }
    public String getMaterial() {
        return this.material;
    }
    public void setMaterial(String material) {
        this.material = material;
    }
    public double getTalla() {
        return this.talla;
    }
    public void setTalla(double talla) {
        this.talla = talla;
    }
    @Override
    public String toString(){
        return super.toString()+"\nMaterial: " + this.material + "'\nTalla: " + this.talla;
    }
}
