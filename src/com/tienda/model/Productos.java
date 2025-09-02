package com.tienda.model;

/**
 *
 * @author Rai
 */
// Almacena los productos de la tienda (nombre, precio y categoria).
public class Productos {

    private String nombre;
    private double precio;
    private String categoria;

    public Productos(String nombre, double precio, String categoria) {
        this.nombre = nombre;
        this.precio = precio;
        this.categoria = categoria;
    }

    // Getters para acceder a los datos
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public String getCategoria() {
        return categoria;
    }
}
