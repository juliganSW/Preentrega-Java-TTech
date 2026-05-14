package ui;

import java.util.List;
import java.util.Scanner;

import model.Producto;
import service.ProductoService;
import util.Consola;

public class MenuProducto {
     Scanner scanner = new Scanner(System.in);
     ProductoService service ;
//MenuProducto menu = new MenuProducto(service);

   public MenuProducto(ProductoService service) {
    this.service = service;
}

    // Menú de opciones
    public void mostrarOpciones() {
        System.out.println("======= Menú Productos =======");
        System.out.println("1. Nuevo producto");
        System.out.println("2. Ver productos");
        System.out.println("3. Buscar producto");
        System.out.println("4. Actualizar producto");
        System.out.println("5. Eliminar producto");
        System.out.println("6. Salir");
        System.out.println("==============================================");

    }

    // Acciones del CRUD

    public void agregarProducto() {
        System.out.println("--- Producto ---");
        String nombre = Consola.capturarCadena(scanner, "Nombre: ");
        double precio = Consola.capturarDouble(scanner, "Precio: ");
        int stock = Consola.capturarInt(scanner, "Stock: ");
        String categoria = Consola.capturarCadena(scanner, "Categoría: ");

        // Se construye el producto y se manda a servicio.
        // El servicio se encarga de validar y de asignar el id.
        Producto prod = new Producto(nombre, precio, stock, categoria);
        Producto guardado = service.guardar(prod);

        System.out.println(" Producto agregado con id " + guardado.getId());
    }

    public void mostrarListaProductos() {
        // Se pide a service la lista de productos yse guarda en 'lista'
        List<Producto> lista = service.listarProductos();

        if (lista.isEmpty()) {
            System.out.println("No hay productos registrados.");
            return;
        }

        System.out.println("--- Lista Productos ---");
        for (Producto prod : lista) {
            // para cada producto en la lista , imprimir el producto
            // Se puede imprimir al objeto por el método toString
            System.out.println(prod);
        }
    }

    public void buscarProducto() {
        int id = Consola.capturarInt(scanner, "Ingrese el id del producto: ");
        // Si no existe, obtenerPorId lanza excepción y se atrapa en el catch

        Producto prod = service.obtenerById(id);
        System.out.println("Producto encotrado: " + prod);

    }

    public void actualizarProducto() {
        int id = Consola.capturarInt(scanner, "Ingrese el id del producto: ");
        Producto prodActual = service.obtenerById(id);
        System.out.println("Producto actual: " + prodActual);

        System.out.println("-- Ingrese la actualización de datos --");
        String nombre = Consola.capturarCadena(scanner, "Nombre: ");
        double precio = Consola.capturarDouble(scanner, "Precio: ");
        int stock = Consola.capturarInt(scanner, "Stock: ");
        String categoria = Consola.capturarCadena(scanner, "Categoría: ");

        Producto nuevaData = new Producto(nombre, precio, stock, categoria);
        Producto prodActualizado = service.updateProd(id, nuevaData);
        System.out.println("Producto actualizado: " + prodActualizado);
    }

     public void eliminarProducto() {
        int id = Consola.capturarInt(scanner, "Ingrese el id del producto a eliminar: ");
        service.deleteProd(id);
        System.out.println("Producto eliminado exitosamente.");
    }
}
