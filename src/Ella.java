public class Ella extends Camisa{
    private String estilo;
    Ella(){
        super();
    }
    Ella(String nombre,double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela, String estilo){
        super(nombre, costoCompra, precio, color, marca, repeticiones, talla, tela);
        this.estilo=estilo;
    }
    Ella(String nombre, int codigo, double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela, String estilo){
        super(nombre,costoCompra, precio, color, marca,repeticiones, talla, tela);
        this.estilo=estilo;
    }
    Ella(int codigo){
        super(codigo);
    }
    public String getEstilo() {
        return this.estilo;
    }
    public void setEstilo(String estilo) {
        this.estilo = estilo;
    }
    @Override
    public String toString(){
        return super.toString() + "\nEstilo: " + this.estilo;
    }
}
