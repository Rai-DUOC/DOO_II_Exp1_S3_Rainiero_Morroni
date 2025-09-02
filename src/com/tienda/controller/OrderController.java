package com.tienda.controller;

import com.tienda.model.Order;
import com.tienda.model.Productos;
import com.tienda.view.CarritoView;

/**
 *
 * @author Rai
 */
// Clase para gestionar los pedidos en una orden.
public class OrderController {

    private Order order;

    public OrderController(Order order) {
        this.order = order;
        // Precio inicial sin descuentos.
        this.order.setPrecioTotal(this.order.calculateBaseTotal());
    }

    // Metodo para agregar un producto a la orden.
    public void addProducto(Productos producto) {
        this.order.addProducto(producto);
        // Recalcula y actualiza la vista
        this.order.setPrecioTotal(this.order.calculateBaseTotal());
        CarritoView.mostrarCarrito(this.order);
    }

    
    public void setPrecioFinal(double precioFinal) {
        this.order.setPrecioTotal(precioFinal);
        CarritoView.mostrarCarrito(this.order);
    }

    public Order getOrder() {
        return order;
    }
}
