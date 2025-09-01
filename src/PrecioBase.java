
public class PrecioBase implements DiscountComponent {
    @Override
    public double aplicarDescuento(Producto producto) {
        return producto.getPrecio();
    }
}