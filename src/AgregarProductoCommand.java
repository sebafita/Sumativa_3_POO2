
public class AgregarProductoCommand implements Command {
    private final Pedido pedido;
    private final Producto producto;

    public AgregarProductoCommand(Pedido pedido, Producto producto) {
        this.pedido = pedido;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        pedido.agregar(producto);
    }
}