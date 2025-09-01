

class PorcentajeDescuento extends DiscountDecorator {
    private final double porcentaje; // 0.10 = 10%

    public PorcentajeDescuento(DiscountComponent wrappee, double porcentaje) {
        super(wrappee);
        this.porcentaje = porcentaje;
    }

    @Override
    public double aplicarDescuento(Producto producto) {
        double base = wrappee.aplicarDescuento(producto);
        return base * (1.0 - porcentaje);
    }
}
