package service;

import java.util.ArrayList;
import java.util.List;

import exception.ProductoInexistenteException;
import model.Producto;
import util.ValidadorProducto;

public class ProductoService {

    private List<Producto> productos = new ArrayList<>();

    private static int generadorId = 1;

    // Agrega un nuevo producto
    public Producto guardar(Producto prod) {
        ValidadorProducto.verificarNombre(prod.getNombre());
        ValidadorProducto.verificarPrecio(prod.getPrecio());
        ValidadorProducto.verificarStock(prod.getStock());
        ValidadorProducto.verificarCategoria(prod.getCategoria());

        prod.setId(generadorId);
        generadorId++;

        productos.add(prod);
        return prod;
    }

    // Devuelve una lista de productos
    public List<Producto> listarProductos() {
        return productos;
    }

    // obtener producto por id
    public Producto obtenerById(int id) {
        for (Producto prod : productos) {
            if (prod.getId() == id) {
                return prod;
            }
        }
        throw new ProductoInexistenteException("No se encontró un producto con id " + id);

    }

    public Producto updateProd(int id, Producto data){
      Producto prod =  obtenerById(id);
      
      //validacion de la nueva data antes de setearlos
      ValidadorProducto.verificarNombre(data.getNombre());
      ValidadorProducto.verificarPrecio(data.getPrecio());
      ValidadorProducto.verificarStock(data.getStock());
      ValidadorProducto.verificarCategoria(data.getCategoria());

      //Seteo de productos
        prod.setNombre(data.getNombre());
        prod.setPrecio(data.getPrecio());
        prod.setStock(data.getStock());
        prod.setCategoria(data.getCategoria());

        return prod;
    }

    //eliminar productos por id
    public void deleteProd(int id){
        Producto prod = obtenerById(id);
        productos.remove(prod);

    }

}
