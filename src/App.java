
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class App {
    static ArrayList<Producto> lista = new ArrayList<>();
    static int cont = 0;

    public static void main(String[] args) throws Exception {
        int opc, chosen, option, codigo = 0;
        String mensaje = "Producto eliminado", aviso = "Producto no encontrado";
        Object[] Categorias = { "Zapatos", "Camisa", "Pantalon", "Inventario", "Inversion", "Salir" };
        Object[] Zapatos = { "Casual", "Tennis", "Salir" };
        Object[] Camisa = { "El", "Ella", "Salir" };
        Object[] Pantalon = { "Jeans", "Otros", "Salir" };
        Object[] Menu = { "Insertar", "Borrar", "Buscar", "Imprimir", "Editar", "Volver" };
        RecuperarInventario();
        do {
            opc = JOptionPane.showOptionDialog(null, "Categorias", "Tienda", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE, null, Categorias, Categorias[0]);
            switch (opc) {
                case 0:
                    do {
                        option = JOptionPane.showOptionDialog(null, "Zapatos", "Tienda", JOptionPane.DEFAULT_OPTION,
                                JOptionPane.INFORMATION_MESSAGE, null, Zapatos, Zapatos[0]);
                        switch (option) {
                            case 0:
                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarCasual();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Casual Product = new Casual(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }

                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Casual Producto = new Casual(codigo);
                                            if (ValidacionBusqueda(Producto)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(Producto)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            ImprimirCasual();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Casual producto = new Casual(codigo);
                                            if (ValidacionBusqueda(producto)) {
                                                Editar(producto);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;
                            case 1:

                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarTenis();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Tenis Product = new Tenis(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Tenis a = new Tenis(codigo);
                                            if (ValidacionBusqueda(a)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(a)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            Imprimirtennis();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Tenis aa = new Tenis(codigo);
                                            if (ValidacionBusqueda(aa)) {
                                                Editar(aa);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;

                            case 2:
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opcion no valida");
                                break;
                        }
                    } while (option != 2);
                    break;
                case 1:
                    do {
                        option = JOptionPane.showOptionDialog(null, "Camisa", "Tienda", JOptionPane.DEFAULT_OPTION,
                                JOptionPane.INFORMATION_MESSAGE, null, Camisa, Camisa[0]);
                        switch (option) {
                            case 0:
                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarEl();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            El Product = new El(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            El b = new El(codigo);
                                            if (ValidacionBusqueda(b)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(b)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            ImprimirEl();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            El be = new El(codigo);
                                            if (ValidacionBusqueda(be)) {
                                                Editar(be);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;
                            case 1:

                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarElla();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Ella Product = new Ella(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Ella c = new Ella(codigo);
                                            if (ValidacionBusqueda(c)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(c)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            ImprimirElla();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            }
                                            Ella lei = new Ella(codigo);
                                            if (ValidacionBusqueda(lei)) {
                                                Editar(lei);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;

                            case 2:
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opcion no valida");
                                break;
                        }
                    } while (option != 2);
                    break;

                case 2:
                    do {
                        option = JOptionPane.showOptionDialog(null, "Pantalon", "Tienda", JOptionPane.DEFAULT_OPTION,
                                JOptionPane.INFORMATION_MESSAGE, null, Pantalon, Pantalon[0]);
                        switch (option) {
                            case 0:
                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarJeans();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Jeans Product = new Jeans(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Jeans d = new Jeans(codigo);
                                            if (ValidacionBusqueda(d)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(d)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            ImprimirJeans();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Jeans levi = new Jeans(codigo);
                                            if (ValidacionBusqueda(levi)) {
                                                Editar(levi);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;
                            case 1:
                                do {
                                    chosen = JOptionPane.showOptionDialog(null, "Menú", "Tienda",
                                            JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE, null, Menu,
                                            Menu[0]);
                                    switch (chosen) {
                                        case 0:
                                            InsertarOtros();
                                            cont++;
                                            break;
                                        case 1:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a eliminar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Otros Product = new Otros(codigo);
                                            if (ValidacionBusqueda(Product)) {
                                                if (Eliminar(Busqueda(Product))) {
                                                    JOptionPane.showMessageDialog(null, mensaje);
                                                    cont--;
                                                }
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 2:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a buscar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Otros y = new Otros(codigo);
                                            if (ValidacionBusqueda(y)) {
                                                JOptionPane.showMessageDialog(null, lista.get(Busqueda(y)));
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }
                                            break;
                                        case 3:
                                            ImprimirOtros();
                                            break;
                                        case 4:
                                            try {
                                                codigo = Integer.valueOf(JOptionPane.showInputDialog(null,
                                                        "Introduzca el codigo del producto a modificar"));
                                            } catch (NumberFormatException error) {
                                                JOptionPane.showMessageDialog(null,
                                                        "Favor de introducir numeros, no letras\n"
                                                                + error.getMessage());
                                                break;
                                            }
                                            Otros out = new Otros(codigo);
                                            if (ValidacionBusqueda(out)) {
                                                Editar(out);
                                            } else {
                                                JOptionPane.showMessageDialog(null, aviso);
                                            }

                                            break;
                                        case 5:
                                            break;
                                        default:
                                            JOptionPane.showMessageDialog(null, "Opcion no valida");
                                            break;
                                    }
                                } while (chosen != 5);
                                break;

                            case 2:
                                break;

                            default:
                                JOptionPane.showMessageDialog(null, "Opcion no valida");
                                break;
                        }
                    } while (option != 2);
                    break;
                case 3:// Inventario
                    JOptionPane.showMessageDialog(null, Inventario());
                    break;
                case 4:// Inversion
                    JOptionPane.showMessageDialog(null, Inversion());
                    break;
                case 5:// salir
                    GuardadoDeInventario();
                    break;

            }
        } while (opc != 5);

    }
    public static StringBuilder Inventario(){
        StringBuilder sb = new StringBuilder("Inventario");
        for(int i=0; i<lista.size(); i++){
            sb.append(lista.get(i).toString()).append("\nHay ").append(lista.get(i).getRepeticiones()).append(" en existencia\n");
        }
        return sb;
    }
    public static Double Inversion(){
        Double inversion=0.0;
        for(int i=0; i<lista.size(); i++){
            inversion = inversion + lista.get(i).getCostoCompra()*lista.get(i).getRepeticiones();
        }
        return inversion;
    }
    public static void RecuperarInventario() {
        try (FileInputStream fis = new FileInputStream("inventario.txt");
                ObjectInputStream ois = new ObjectInputStream(fis)) {
            while (true) {
                try {
                    Object obj = ois.readObject();
                    if (obj instanceof Jeans) {
                        Jeans aux = (Jeans) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    } else if (obj instanceof Otros) {
                        Otros aux = (Otros) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    }else if (obj instanceof Casual) {
                        Casual aux = (Casual) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    }else if (obj instanceof Tenis) {
                        Tenis aux = (Tenis) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    }else if (obj instanceof El) {
                        El aux = (El) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    }else if (obj instanceof Ella) {
                        Ella aux = (Ella) obj;
                        Producto.AjustarCodigo(aux.getCodigo());
                        lista.add(aux);
                    }
                } catch (EOFException eof) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        try (FileWriter fw = new FileWriter("inventario.txt", false)) {
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void GuardadoDeInventario() {
        try (FileOutputStream fos = new FileOutputStream("inventario.txt");
                ObjectOutputStream os = new ObjectOutputStream(fos)) {
            for (int i = 0; i < lista.size(); i++) {
                os.writeObject(lista.get(i));
            }
            os.close();
            fos.close();
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    public static boolean ValidacionBusqueda(Producto obj) {
        int counter = 0;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).equals(obj)) {
            } else {
                counter++;
            }
        }
        if (counter == lista.size()) {
            return false;
        } else {
            return true;
        }
    }

    public static int Busqueda(Producto obj) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).equals(obj)) {
                return i;
            }

        }
        return 0;
    }

    public static boolean Eliminar(int index) {
        int rep;
        if (lista.get(index).getRepeticiones()>1) {
            rep=lista.get(index).getRepeticiones();
            lista.get(index).SetRepeticiones(rep-1);
        }else{
            lista.remove(index);
        }
        return true;
    }

    public static void ImprimirCasual() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof Casual) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
        }
    }

    public static void Imprimirtennis() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof Tenis) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
        }
    }

    public static void ImprimirEl() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof El) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
        }
    }

    public static void ImprimirElla() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof Ella) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
            {

            }
        }
    }

    public static void ImprimirJeans() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof Jeans) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
        }
    }

    public static void ImprimirOtros() {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i) instanceof Otros) {
                JOptionPane.showMessageDialog(null, lista.get(i));
            }
        }
    }

    public static void InsertarCasual() {
        Casual Zapato = new Casual();
        Zapato.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
        Zapato.setCategoria(
                JOptionPane.showInputDialog(null, "Introduzca la categoria"));
        Zapato.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
        Zapato.setMaterial(
                JOptionPane.showInputDialog(null, "Introduzca el material"));
        Zapato.setNombre(
                JOptionPane.showInputDialog(null, "Introduzca el nombre"));
        try {
            Zapato.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            Zapato.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            Zapato.setTalla(Double.valueOf(
                    JOptionPane.showInputDialog(null,
                            "Introduzca la talla (Ej. 26.5)")));
            Zapato.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        JOptionPane.showMessageDialog(null, Zapato.toString());
        lista.add(Zapato);
    }

    public static void InsertarTenis() {
        Tenis Zapato = new Tenis();
        Zapato.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
        Zapato.setDeporte(
                JOptionPane.showInputDialog(null, "Introduzca el deporte"));
        Zapato.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
        Zapato.setMaterial(
                JOptionPane.showInputDialog(null, "Introduzca el material"));
        Zapato.setNombre(
                JOptionPane.showInputDialog(null, "Introduzca el nombre"));
        try {
            Zapato.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            Zapato.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            Zapato.setTalla(Double.valueOf(
                    JOptionPane.showInputDialog(null,
                            "Introduzca la talla (Ej. 24.5)")));
            Zapato.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        JOptionPane.showMessageDialog(null, Zapato.toString());
        lista.add(Zapato);
    }

    public static void InsertarEl() {
        El camisa = new El();
        camisa.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
        camisa.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
        camisa.setNombre(JOptionPane.showInputDialog(null, "Introduzca el nombre"));
        try {
            camisa.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            camisa.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            camisa.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        camisa.setTalla(
                JOptionPane.showInputDialog(null, "Introduzca la talla(Ej. XXL)"));
        camisa.setTela(
                JOptionPane.showInputDialog(null, "Introduzca el tipo de tela"));
        camisa.setTipo(
                JOptionPane.showInputDialog(null, "Introduzca el tipo de camisa"));
        JOptionPane.showMessageDialog(null, camisa.toString());
        lista.add(camisa);
    }

    public static void InsertarElla() {
        Ella camisa = new Ella();
        camisa.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
        camisa.setEstilo(JOptionPane.showInputDialog(null, "Introduzca el estilo "));
        camisa.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
        camisa.setNombre(JOptionPane.showInputDialog(null,
                "Introduzca el nombre del producto:"));
        try {
            camisa.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            camisa.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            camisa.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        camisa.setTalla(
                JOptionPane.showInputDialog(null, "Introduzca la talla (Ej M)"));
        camisa.setTela(
                JOptionPane.showInputDialog(null, "Introduzca el tipo de tela"));
        JOptionPane.showMessageDialog(null, camisa.toString());
        lista.add(camisa);
    }

    public static void InsertarJeans() {
        Jeans pantalon = new Jeans();
        pantalon.setColor(
                JOptionPane.showInputDialog(null, "Introduzca el color"));
        pantalon.setCorte(
                JOptionPane.showInputDialog(null, "Introduzca el tipo de corte"));
        pantalon.setMarca(
                JOptionPane.showInputDialog(null, "Introduzca la marca"));
        pantalon.setNombre(JOptionPane.showInputDialog(null,
                "Introduzca el nombre del producto"));
        try {
            pantalon.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            pantalon.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            pantalon.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta ")));
            pantalon.setTalla(Integer.valueOf(
                    JOptionPane.showInputDialog(null,
                            "Introduzca la talla (Ej. 18) ")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        pantalon.setTela(
                JOptionPane.showInputDialog(null, "Introduzca el tipo de tela "));
        JOptionPane.showMessageDialog(null, pantalon.toString());
        lista.add(pantalon);
    }

    public static void InsertarOtros() {
        Otros pantalon = new Otros();
        pantalon.setColor(
                JOptionPane.showInputDialog(null, "Introduzca el tipo  de color"));
        pantalon.setEstilo(
                JOptionPane.showInputDialog(null, "Introduzca el estilo"));
        pantalon.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
        pantalon.setTela(JOptionPane.showInputDialog(null,
                "Introduzca el tipo de Tela "));
        pantalon.setNombre(JOptionPane.showInputDialog(null,
                "Introduzca el nombre del articulo "));
        try {
            pantalon.SetRepeticiones(
                    Integer.valueOf(JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
            pantalon.setCostoCompra(
                    Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
            pantalon.setPrecio(Double.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
            pantalon.setTalla(Integer.valueOf(
                    JOptionPane.showInputDialog(null, "Introduzca la talla(Ej. 16)")));
        } catch (NumberFormatException error) {
            JOptionPane.showMessageDialog(null, "Favor de introducir numeros, no letras\n" + error.getMessage());
            Producto.Reducir();
            return;
        }
        JOptionPane.showMessageDialog(null, pantalon.toString());
        lista.add(pantalon);
    }

    public static void Editar(Producto object) {
        int index = Busqueda(object);
        if (object.getCodigo() - 100 <= cont) {
            if (object instanceof Casual) {
                Casual Zapato = new Casual(object.getCodigo());
                Zapato.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
                Zapato.setCategoria(
                        JOptionPane.showInputDialog(null, "Introduzca la categoria"));
                Zapato.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
                Zapato.setMaterial(
                        JOptionPane.showInputDialog(null, "Introduzca el material"));
                Zapato.setNombre(
                        JOptionPane.showInputDialog(null, "Introduzca el nombre"));
                try {
                    Zapato.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    Zapato.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    Zapato.setTalla(Double.valueOf(
                            JOptionPane.showInputDialog(null,
                                    "Introduzca la talla (Ej. 26.5)")));
                    Zapato.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    return;
                }
                JOptionPane.showMessageDialog(null, Zapato.toString());
                lista.remove(index);
                lista.add(index, Zapato);
            }
            if (object instanceof Tenis) {
                Tenis Zapato = new Tenis(object.getCodigo());
                Zapato.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
                Zapato.setDeporte(
                        JOptionPane.showInputDialog(null, "Introduzca el deporte"));
                Zapato.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
                Zapato.setMaterial(
                        JOptionPane.showInputDialog(null, "Introduzca el material"));
                Zapato.setNombre(
                        JOptionPane.showInputDialog(null, "Introduzca el nombre"));
                try {
                    Zapato.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    Zapato.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    Zapato.setTalla(Double.valueOf(
                            JOptionPane.showInputDialog(null,
                                    "Introduzca la talla (Ej. 24.5)")));
                    Zapato.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio e venta")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    return;
                }
                JOptionPane.showMessageDialog(null, Zapato.toString());
                lista.remove(index);
                lista.add(index, Zapato);
            }
            if (object instanceof El) {
                El camisa = new El(object.getCodigo());
                camisa.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
                camisa.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
                camisa.setNombre(JOptionPane.showInputDialog(null, "Introduzca el nombre"));
                try {
                    camisa.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    camisa.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    camisa.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    return;
                }
                camisa.setTalla(
                        JOptionPane.showInputDialog(null, "Introduzca la talla(Ej. XXL)"));
                camisa.setTela(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo de tela"));
                camisa.setTipo(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo de camisa"));
                JOptionPane.showMessageDialog(null, camisa.toString());
                lista.remove(index);
                lista.add(index, camisa);
            }
            if (object instanceof Ella) {
                Ella camisa = new Ella(object.getCodigo());
                camisa.setColor(JOptionPane.showInputDialog(null, "Introduzca el color"));
                camisa.setEstilo(JOptionPane.showInputDialog(null, "Introduzca el estilo "));
                camisa.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
                camisa.setNombre(JOptionPane.showInputDialog(null,
                        "Introduzca el nombre del producto:"));
                try {
                    camisa.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    camisa.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    camisa.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    return;
                }
                camisa.setTalla(
                        JOptionPane.showInputDialog(null, "Introduzca la talla (Ej M)"));
                camisa.setTela(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo de tela"));
                JOptionPane.showMessageDialog(null, camisa.toString());
                lista.remove(index);
                lista.add(index, camisa);
            }
            if (object instanceof Jeans) {
                Jeans pantalon = new Jeans(object.getCodigo());
                pantalon.setColor(
                        JOptionPane.showInputDialog(null, "Introduzca el color"));
                pantalon.setCorte(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo de corte"));
                pantalon.setMarca(
                        JOptionPane.showInputDialog(null, "Introduzca la marca"));
                pantalon.setNombre(JOptionPane.showInputDialog(null,
                        "Introduzca el nombre del producto"));
                try {
                    pantalon.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    pantalon.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    pantalon.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
                    pantalon.setTalla(Integer.valueOf(
                            JOptionPane.showInputDialog(null,
                                    "Introduzca la talla (Ej. 18) ")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    return;
                }
                pantalon.setTela(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo de tela "));
                JOptionPane.showMessageDialog(null, pantalon.toString());
                lista.remove(index);
                lista.add(index, pantalon);
            }
            if (object instanceof Otros) {
                Otros pantalon = new Otros(object.getCodigo());
                pantalon.setColor(
                        JOptionPane.showInputDialog(null, "Introduzca el tipo  de color"));
                pantalon.setEstilo(
                        JOptionPane.showInputDialog(null, "Introduzca el estilo"));
                pantalon.setMarca(JOptionPane.showInputDialog(null, "Introduzca la marca"));
                pantalon.setTela(JOptionPane.showInputDialog(null,
                        "Introduzca el tipo de tela "));
                pantalon.setNombre(JOptionPane.showInputDialog(null,
                        "Introduzca el nombre del articulo "));
                try {
                    pantalon.SetRepeticiones(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca cuantos ejemplares del modelo hay")));
                    pantalon.setCostoCompra(
                            Double.parseDouble(JOptionPane.showInputDialog(null, "Introduzca el precio de compra")));
                    pantalon.setPrecio(Double.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca el precio de venta")));
                    pantalon.setTalla(Integer.valueOf(
                            JOptionPane.showInputDialog(null, "Introduzca la talla(Ej. 16)")));
                } catch (NumberFormatException error) {
                    JOptionPane.showMessageDialog(null,
                            "Favor de introducir numeros, no letras\n" + error.getMessage());
                    JOptionPane.showMessageDialog(null, "¿Maestro, en verdad era necesario llegar hasta aqui?");
                    return;
                }
                JOptionPane.showMessageDialog(null, pantalon.toString());
                lista.remove(index);
                lista.add(index, pantalon);
            }

        } else {
            JOptionPane.showMessageDialog(null, "Producto no encontrado");
        }
    }
}
