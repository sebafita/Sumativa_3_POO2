import java.util.*;

public class ControladorProductos {
    private final List<Producto> catalogo = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        catalogo.add(producto);
    }

    public List<Producto> listar() {
        return Collections.unmodifiableList(catalogo);
    }

    public List<Producto> buscarPorCategoria(String categoria) {
        List<Producto> a = new ArrayList<>();
        for (Producto producto : catalogo) {
            if (producto.getCategoria().equalsIgnoreCase(categoria)) a.add(producto);
        }
        return a;
    }

    public Producto getPorId(String id) {
        for (Producto producto : catalogo)
            if (producto.getId().equalsIgnoreCase(id))
                return producto;
        return null;
    }
}
