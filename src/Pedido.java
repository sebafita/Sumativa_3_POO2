import java.util.*;

public class Pedido {
    private final Usuario usuario;
    private final List<Producto> carro = new ArrayList<>();

    public Pedido(Usuario usuario) {
        this.usuario = usuario;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public List<Producto> getCarro() {
        return Collections.unmodifiableList(carro);
    }
    void agregar(Producto producto) {
        carro.add(producto);
    }
    void eliminar(Producto producto) {
        carro.remove(producto);
    }
    public boolean contiene(Producto producto) {
        return carro.contains(producto);
    }
}