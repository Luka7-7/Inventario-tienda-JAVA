public class Otros extends Pantalon{
    private String estilo;
    Otros(){
        super();
    }
    Otros(String nombre, double costoCompra, double precio, String color, String marca, int repeticiones, String tela, int talla, String estilo){
        super(nombre, costoCompra, precio, color, marca,repeticiones,  tela, talla);
        this.estilo=estilo;
    }
    Otros(String nombre,int codigo,double costoCompra, double precio, String color, String marca,int repeticiones, String tela, int talla, String estilo){
        super(nombre, codigo, costoCompra, precio, color, marca,repeticiones, tela, talla);
        this.estilo=estilo;
    }
    Otros(int codigo){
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
