package app;

import java.util.Scanner;
import service.ProductoService;
import ui.MenuProducto;
import util.Consola;
import exception.ProductoInexistenteException;
import exception.SinStockException;
import model.Producto;

public class App {
    public static void main(String[] args) {

        ProductoService service = new ProductoService();
        MenuProducto menu = new MenuProducto(service);
        Scanner scanner = new Scanner(System.in);

        cargarDatosDemo(service);

        int opcion;
        do {
            menu.mostrarOpciones();
            opcion = Consola.capturarInt(scanner, "Elija una opción: ");

        
            try {
                switch (opcion) {
                    case 1 -> menu.agregarProducto();
                    case 2 -> menu.mostrarListaProductos();
                    case 3 -> menu.buscarProducto();
                    case 4 -> menu.actualizarProducto();
                    case 5 -> menu.eliminarProducto();
                    case 6 -> System.out.println("¡Vuelva pronto!");
                    default -> System.out.println("Opción inválida. Elija un número del 1 al 6.");
                }
            } catch (ProductoInexistenteException | SinStockException e) {
                
                System.out.println(e.getMessage());
            } catch (IllegalArgumentException e) {
               
                System.out.println("Dato inválido: " + e.getMessage());
            }

            System.out.println(); 

        } while (opcion != 6);

        scanner.close();
    }

    private static void cargarDatosDemo(ProductoService service) {

    service.guardar(new Producto(
        "Teclado mecánico RGB",
        45000,
        12,
        "Periféricos"
    ));

    service.guardar(new Producto(
        "Mouse gamer inalámbrico",
        32000,
        18,
        "Periféricos"
    ));

    service.guardar(new Producto(
        "Monitor 24 pulgadas",
        185000,
        7,
        "Monitores"
    ));

    service.guardar(new Producto(
        "Disco SSD 1TB",
        97000,
        10,
        "Almacenamiento"
    ));

    service.guardar(new Producto(
        "Auriculares con micrófono",
        54000,
        20,
        "Audio"
    ));

    service.guardar(new Producto(
        "pendrive 160 GB",
        24000,
        20,
        "accesorios"
    ));

    System.out.println(" Se cargaron productos iniciales de prueba.\n");
}
}
