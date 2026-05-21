public class El extends Camisa{
    private String tipo;
    El(){
        super();
    }
    El(String nombre, double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela, String tipo){
        super(nombre,costoCompra, precio, color, marca, repeticiones, talla, tela);
        this.tipo=tipo;
    }
    El(String nombre,int codigo,double costoCompra, double precio, String color, String marca,int repeticiones, String talla, String tela, String tipo){
        super(nombre, codigo, costoCompra, precio, color, marca, repeticiones, talla, tela);
        this.tipo=tipo;
    }

    El(int codigo){
        super(codigo);
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    @Override
    public String toString(){
        return super.toString() + "\nTipo: " + this.tipo;
    }
}
