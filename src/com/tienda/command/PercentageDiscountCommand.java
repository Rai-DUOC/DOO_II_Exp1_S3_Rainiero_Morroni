package com.tienda.command;

import com.tienda.controller.OrderController;
import com.tienda.decorator.*;

/**
 *
 * @author Rai
 */
// Clase para ejecutar la accion y aplicar el descuento de %.
public class PercentageDiscountCommand implements ICommand {

    private OrderController controller;
    private double porcentaje;

    public PercentageDiscountCommand(OrderController controller, double porcentaje) {
        this.controller = controller;
        this.porcentaje = porcentaje;
    }

    @Override
    public void execute() {
        System.out.println("\nEjecutando comando: Aplicar Descuento por Porcentaje.");
        IDiscountComponent calcPrecio = new PrecioBaseOrder();
        calcPrecio = new PorcentajeDescuento(calcPrecio, porcentaje);

        double precioFinal = calcPrecio.getPrice(controller.getOrder().getProductos());
        controller.setPrecioFinal(precioFinal);
    }
}
