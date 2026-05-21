public class Tenis extends Zapato{
    private String deporte;
    Tenis(){
        super();
    }
    Tenis(String nombre, double costoCompra, double precio, String color, String marca,int repeticiones, double talla, String material, String deporte){
        super(nombre,costoCompra, precio, color, marca,repeticiones, talla, material);
        this.deporte=deporte;
    }
    Tenis(String nombre,int codigo, double costoCompra, double precio, String color, String marca, int repeticiones,double talla, String material, String deporte){
        super(nombre, codigo,costoCompra, precio, color, marca,repeticiones, talla, material);
        this.deporte=deporte;
    }
    Tenis(int codigo){
        super(codigo);
    }
    public String getDeporte() {
        return this.deporte;
    }
    public void setDeporte(String deporte) {
        this.deporte = deporte;
    }
    @Override
    public String toString(){
        return super.toString() + "\nDeporte: " + this.deporte;
    }
}
