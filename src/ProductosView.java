import java.util.*;

public class ProductosView {
    public void render(List<Producto> productos) {
        System.out.println("------ Productos Disponibles ------");
        for (Producto producto : productos) {
            System.out.printf("- %s | id=%s | cat=%s | $%.2f%n", producto.getNombre(), producto.getId(), producto.getCategoria(), producto.getPrecio());
        }
        System.out.println();
    }
}
