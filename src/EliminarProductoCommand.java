
public class EliminarProductoCommand implements Command {
    private final Pedido pedido;
    private final Producto producto;

    public EliminarProductoCommand (Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        pedido.eliminar(producto);
    }
}