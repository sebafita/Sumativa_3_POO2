
import java.util.Scanner;

public class Main {
    private static final Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {

        Usuario usuario = new Usuario("seba");
        Pedido pedido = new Pedido(usuario);


        ControladorProductos ctlProductos = new ControladorProductos();
        ControladorCarrito ctlCarrito = new ControladorCarrito(pedido);
        ControladorDescuento ctlDescuento = new ControladorDescuento();


        ctlProductos.agregarProducto(new Producto("P1", "Zapatos de Fútbol", "CALZADO", 49990));
        ctlProductos.agregarProducto(new Producto("P2", "Polera de Universidad de Chile", "POLERA", 59990));
        ctlProductos.agregarProducto(new Producto("P3", "Terno de gala", "TERNO", 100990));
        ctlProductos.agregarProducto(new Producto("P4", "Pantalón Calvin Klein", "PANTALONES", 29990));


        ProductosView productosView = new ProductosView();
        CarritoView carritoView = new CarritoView();
        DescuentosView descuentosView = new DescuentosView();

        boolean seguir = true;
        while (seguir) {
            System.out.println("---- MENÚ PEDIDOS ----");
            System.out.println("1. Listar productos");
            System.out.println("2. Agregar producto al carrito (por ID)");
            System.out.println("3. Eliminar producto del carrito (por ID)");
            System.out.println("4. Ver carrito y totales");
            System.out.println("5. Configurar descuentos");
            System.out.println("6. Ver descuentos activos");
            System.out.println("7. Salir");
            int op = leerEntero("Opción: ");

            switch (op) {
                case 1 -> productosView.render(ctlProductos.listar());

                case 2 -> {
                    String id = leerTexto("ID a AGREGAR: ");
                    Producto p = ctlProductos.getPorId(id);
                    if (p == null) System.out.println("⚠ ID no encontrado.");
                    else {
                        ctlCarrito.ejecutar(new AgregarProductoCommand(pedido, p));
                        System.out.println("✔ Agregado: " + p.getNombre());
                    }
                }

                case 3 -> {
                    String id = leerTexto("ID a ELIMINAR: ");
                    Producto p = ctlProductos.getPorId(id);
                    if (p == null || !pedido.contiene(p)) System.out.println("⚠ No está en el carrito o ID inválido.");
                    else {
                        ctlCarrito.ejecutar(new EliminarProductoCommand(pedido, p));
                        System.out.println("✔ Eliminado: " + p.getNombre());
                    }
                }

                case 4 -> {
                    double totalSin = ctlCarrito.totalSinDescuento();
                    double totalCon = ctlCarrito.totalConDescuento();
                    carritoView.render(ctlCarrito.verCarrito(), totalSin, totalCon);
                }

                case 5 -> configurarDescuentos(ctlDescuento);

                case 6 -> descuentosView.render(ctlDescuento.descripcion());

                case 7 -> {
                    seguir = false;
                    System.out.println("Adiós, gracias por su compra.");
                }

                default -> System.out.println("Opción inválida.");
            }
        }
    }

    // ===== Helpers =====
    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim();
            try { return Integer.parseInt(s); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número válido."); }
        }
    }
    private static double leerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = SC.nextLine().trim().replace(',', '.');
            try { return Double.parseDouble(s); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número (para aplicar el porcentaje)"); }
        }
    }
    private static String leerTexto(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    private static void configurarDescuentos(ControladorDescuento d) {
        boolean volver = false;
        while (!volver) {
            System.out.println("--- DESCUENTOS ---");
            System.out.println("1. Activar % general");
            System.out.println("2. Activar % por categoría");
            System.out.println("3. Reset (sin descuentos)");
            System.out.println("4. Ver activos");
            System.out.println("5. Volver");
            int op = leerEntero("Opción: ");

            switch (op) {
                case 1 -> {
                    double porc = leerDouble("Porcentaje general (ej. 0.10 = 10%): ");
                    if (porc < 0 || porc > 1) System.out.println("Debe estar entre 0 y 1.");
                    else { d.activarPorcentaje(porc); System.out.println("✔ Activado " + Math.round(porc * 100) + "% general."); }
                }
                case 2 -> {
                    String cat = leerTexto("Categoría objetivo (ej. CALZADO): ");
                    double porc = leerDouble("Porcentaje para la categoría (0..1): ");
                    if (porc < 0 || porc > 1) System.out.println("Debe estar entre 0 y 1.");
                    else { d.activarCategoria(cat, porc); System.out.println("Descuento Activado " + Math.round(porc * 100) + "% en " + cat.toUpperCase() + "."); }
                }
                case 3 -> { d.reset(); System.out.println("Descuentos reiniciados."); }
                case 4 -> System.out.println("Descuentos Activos: " + d.descripcion());
                case 5 -> volver = true;
                default -> System.out.println("Opción inválida.");
            }
        }
    }
}


