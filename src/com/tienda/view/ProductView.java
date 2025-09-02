package com.tienda.view;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
// Clase para mostrar los productos del catalogo por consola al cliente.
public class ProductView {

    // Metodo para desplegar los productos de la tienda con su nombre, categoria y precio.
    public static void mostrarProductos(List<Productos> productos) {
        System.out.println("\n--- Catalogo de Productos ---");
        for (Productos producto : productos) {
            System.out.printf("%s (%s) - $%.2f\n", producto.getNombre(), producto.getCategoria(), producto.getPrecio());
        }
        System.out.println("------------------------------------");
    }
}
