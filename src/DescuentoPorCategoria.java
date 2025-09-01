
public class DescuentoPorCategoria extends DiscountDecorator {
    private final String categoriaObjeto;
    private final double porcentaje;

    public DescuentoPorCategoria(DiscountComponent wrappee, String categoriaObjeto, double porcentaje) {
        super(wrappee);
        this.categoriaObjeto = categoriaObjeto;
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento (Producto producto) {
        double base = wrappee.aplicarDescuento(producto);
        if (producto.getCategoria().equalsIgnoreCase(categoriaObjeto)) {
            return base * (1.0 - porcentaje);
        }
        return base;
    }
}
