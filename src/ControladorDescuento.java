
public class ControladorDescuento {
    private final DiscountManager dm = DiscountManager.getInstance();
    public void reset() {
        dm.reset();
    }

    public void activarPorcentaje(double porcentaje) {
    dm.activarPorcentaje(porcentaje);
    }
    public void activarCategoria(String categoria, double porcentaje) {
        dm.activarCategoria(categoria, porcentaje);
    }

    public String descripcion() {
        return dm.descripcion();
    }
}
