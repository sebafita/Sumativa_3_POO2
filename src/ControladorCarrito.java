
import java.util.List;

class ControladorCarrito {
    private final Pedido pedido;

    public ControladorCarrito(Pedido pedido) {
        this.pedido = pedido;
    }

    public void ejecutar(Command c) { c.ejecutar(); }

    public List<Producto> verCarrito() { return pedido.getCarro(); }

    public double totalSinDescuento() {
        double total = 0.0;
        for (Producto p : pedido.getCarro()) total += p.getPrecio();
        return total;
    }

    public double totalConDescuento() {
        double total = 0.0;
        DiscountManager dm = DiscountManager.getInstance();
        for (Producto p : pedido.getCarro()) total += dm.aplicarDescuento(p);
        return total;
    }
}
