package com.tienda.command;

import com.tienda.controller.OrderController;
import com.tienda.decorator.*;

/**
 *
 * @author Rai
 */
// Clase para ejecutar la accion y aplicar el descuento de categoria de producto.
public class CategoryDiscountCommand implements ICommand {

    private OrderController controller;
    private String categoria;
    private double porcentaje;

    public CategoryDiscountCommand(OrderController controller, String categoria, double porcentaje) {
        this.controller = controller;
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    @Override
    public void execute() {
        System.out.printf("\nEjecutando comando: Aplicar Descuento en Categora '%s'.\n", this.categoria);
        IDiscountComponent calcPrecio = new PrecioBaseOrder();
        calcPrecio = new CategoriaDescuento(calcPrecio, categoria, porcentaje);

        double precioFinal = calcPrecio.getPrice(controller.getOrder().getProductos());
        controller.setPrecioFinal(precioFinal);
    }
}
