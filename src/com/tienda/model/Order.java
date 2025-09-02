package com.tienda.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Rai
 */
// Contiene la lista de productos que un usuario añade a su carrito y calcula el precio total de la orden.
public class Order {

    private User user;
    private List<Productos> productos = new ArrayList<>();
    private double precioTotal = 0.0;

    public Order(User user) {
        this.user = user;
    }

    // Metodo para agregar producto al carrito de compras.
    public void addProducto(Productos producto) {
        this.productos.add(producto);
        System.out.println("Producto '" + producto.getNombre() + "' aniadido al carrito.");
    }

    // Metodo para calcular el precio base total de los productos en el carrito.
    public double calculateBaseTotal() {
        return productos.stream().mapToDouble(Productos::getPrecio).sum();
    }

    // Getters y Setters
    public List<Productos> getProductos() {
        return productos;
    }

    public double getPrecioTotal() {
        return precioTotal;
    }

    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }
}
