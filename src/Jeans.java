public class Jeans extends Pantalon{
    private String corte; 
    Jeans(){
        super();
    }
    Jeans(String nombre,double costoCompra, double precio, String color, String marca,int repeticiones, String tela, int talla, String corte){
        super(nombre,costoCompra, precio, color, marca,repeticiones, tela, talla);
        this.corte=corte;
    }
    Jeans(String nombre,int codigo, double costoCompra, double precio, String color, String marca, int repeticiones,String tela, int talla, String corte){
        super(nombre, codigo, costoCompra, precio, color, marca, repeticiones,tela, talla);
        this.corte=corte;
    }
    Jeans(int codigo){
        super(codigo);
    }
    public String getCorte() {
        return this.corte;
    }
    public void setCorte(String corte) {
        this.corte = corte;
    }
    @Override
    public String toString(){
        return super.toString() + "\nCorte: " + this.corte;
    }
}
