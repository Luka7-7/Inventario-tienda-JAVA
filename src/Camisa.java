public class Camisa extends Producto{
    private String talla, tela;
    Camisa(){
        super();
    }
    Camisa(int codigo){
        super(codigo);
    }
    Camisa(String nombre,double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela){
        super(nombre, costoCompra, precio, color, marca, repeticiones);
        this.talla=talla;
        this.tela=tela;
    }
    Camisa(String nombre, int codigo,double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela){
        super(nombre,codigo, costoCompra, precio, color, marca, repeticiones);
        this.talla=talla;
        this.tela=tela;
    }

    public String getTalla() {
        return this.talla;
    }
    public String getTela() {
        return this.tela;
    }
    public void setTalla(String talla) {
        this.talla = talla;
    }
    public void setTela(String tela) {
        this.tela = tela;
    }
    @Override
    public String toString(){
        return super.toString() + "\nTalla: " + this.talla + "\nTela: " + this.tela;
    }
}
