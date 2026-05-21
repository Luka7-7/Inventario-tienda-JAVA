public class Pantalon extends Producto {
    private int talla;
    private String tela;

    Pantalon() {
        super();
    }

    Pantalon(String nombre, double costoCompra, double precio, String color, String marca, int repeticiones,
            String tela, int talla) {
        super(nombre, costoCompra, precio, color, marca, repeticiones);
        this.talla = talla;
        this.tela = tela;
    }

    Pantalon(String nombre, int codigo, double costoCompra, double precio, String color, String marca, int repeticiones,
            String tela, int talla) {
        super(nombre, codigo, costoCompra, precio, color, marca, repeticiones);
        this.talla = talla;
        this.tela = tela;
    }

    Pantalon(int codigo) {
        super(codigo);
    }

    public int getTalla() {
        return this.talla;
    }

    public void setTalla(int talla) {
        this.talla = talla;
    }

    public String getTela() {
        return this.tela;
    }

    public void setTela(String tela) {
        this.tela = tela;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTalla: " + this.talla + "\nTela: " + this.tela;
    }
}
