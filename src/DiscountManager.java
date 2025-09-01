
import java.util.*;

class DiscountManager {
    private static DiscountManager instance;
    private DiscountComponent estrategia;   // cadena de decorators
    private final List<String> descuentos;

    private DiscountManager() {
        this.estrategia = new PrecioBase(); // base sin descuento
        this.descuentos = new ArrayList<>();
    }

    public static synchronized DiscountManager getInstance() {
        if (instance == null) instance = new DiscountManager();
        return instance;
    }


    public void reset() {
        this.estrategia = new PrecioBase();
        this.descuentos.clear();
    }


    public void activarPorcentaje(double porcentaje) {
        this.estrategia = new PorcentajeDescuento(this.estrategia, porcentaje);
        this.descuentos.add(String.format("-%s%%", Math.round(porcentaje * 100)));
    }


    public void activarCategoria(String categoria, double porcentaje) {
        this.estrategia = new DescuentoPorCategoria(this.estrategia, categoria, porcentaje);
        this.descuentos.add(String.format("-%s%% en %s", Math.round(porcentaje * 100), categoria.toUpperCase()));
    }

    public double aplicarDescuento(Producto p) {
        return estrategia.aplicarDescuento(p);
    }

    public String descripcion() {
        if (descuentos.isEmpty()) return "Sin descuentos existentes";
        return String.join(" + ", descuentos);
    }
}
