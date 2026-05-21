public class Casual extends Zapato {
    private String categoria;

    Casual() {
        super();
    }

    Casual(String nombre, double costoCompra, double precio, String color, String marca, int repeticiones, double talla,
            String material, String categoria) {
        super(nombre, costoCompra, precio, color, marca, repeticiones, talla, material);
        this.categoria = categoria;
    }

    Casual(String nombre, int codigo, double costoCompra, double precio, String color, String marca, int repeticiones,
            double talla, String material, String categoria) {
        super(nombre, codigo, costoCompra, precio, color, marca, repeticiones, talla, material);
        this.categoria = categoria;
    }

    Casual(int codigo) {
        super(codigo);
    }

    public String getCategoria() {
        return this.categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return super.toString() + "\nCategoria: " + this.categoria;
    }
}
