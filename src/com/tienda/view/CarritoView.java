package com.tienda.view;

import com.tienda.model.Order;
import com.tienda.model.Productos;

/**
 *
 * @author Rai
 */
// Clase para ver el contenido y precio del carrito de compras.
public class CarritoView {

    // Metodo para mostrar los nombres productos del carrito, el precio de cada uno y el precio total del carrito.
    public static void mostrarCarrito(Order order) {
        System.out.println("\n--- Carrito de Compras ---");
        if (order.getProductos().isEmpty()) {
            System.out.println("El carrito esta vacio.");
        } else {
            for (Productos p : order.getProductos()) {
                System.out.printf("- %s: $%.2f\n", p.getNombre(), p.getPrecio());
            }
        }
        System.out.printf("Total a pagar: $%.2f\n", order.getPrecioTotal());
        System.out.println("---------------------------------");
    }
}
