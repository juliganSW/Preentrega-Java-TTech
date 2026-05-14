package util;

import exception.SinStockException;

public class ValidadorProducto {

    public static void verificarNombre(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException(
                "El nombre es campo obligatorio"
            );
        }
    }

    public static void verificarPrecio (double precio){
        if(precio < 0 ){
            throw new IllegalArgumentException(
                "El precio no puede ser negativo"
            );
        }
    }

    public static void verificarStock (int stock){
        if(stock < 0 ){
            throw new SinStockException("stock no puede ser negativo");
        }
    }

    public static void verificarCategoria(String categoria){
        if(categoria == null || categoria.trim().isEmpty()){
            throw new IllegalArgumentException("La categoría es campo obligatorio");

        }
    }

    

}
