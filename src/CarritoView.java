import java.util.*;

public class CarritoView {
    public void render (List<Producto> carrito, double totalSin, double totalCon) {
        System.out.println("----Carrito----");
        if (carrito.isEmpty()) {
            System.out.println("El carrito está vacio");
        } else {
            for (Producto producto : carrito) {
                System.out.printf("* %s | id=%s | $%.2f%n", producto.getNombre(), producto.getId(), producto.getPrecio());
            }
        }
        System.out.printf("Total sin descuento: $%.2f%n", totalSin);
        System.out.printf("Total con descuento: $%.2f%n", totalCon);
        System.out.println();
    }
}