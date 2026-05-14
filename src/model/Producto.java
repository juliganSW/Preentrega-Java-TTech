package model;

public class Producto {
    //atributos
    private int id;
    private String nombre;
    private double precio;
    private String categoria;
    private int stock;

    //Constructor 
    public Producto (String nombre, double precio, int stock, String categoria){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }
    
    //Constructor vacío
    public Producto(){}

    //getters y setters
    public int getId(){
        return id;
    }
    public void setId(int id){
        this.id = id;
    }
    
    public double getPrecio(){
        return precio;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }

    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre= nombre;
    }

    public String getCategoria(){
        return categoria;
    }
    public void setCategoria(String categoria ){
        this.categoria = categoria;
    }

    public int getStock(){
        return stock;
    }
    public void setStock(int stock){
        this.stock = stock;
    }
 
//Acordate de modificar el método toString
 @Override
 public String toString(){
      return "ID: " + id +
                " | " + nombre +
                " | $" + precio +
                " | Stock: " + stock +
                " | Categoría: " + categoria;
 }

}
