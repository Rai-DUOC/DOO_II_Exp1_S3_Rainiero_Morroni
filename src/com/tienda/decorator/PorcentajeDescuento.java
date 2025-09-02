package com.tienda.decorator;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
public class PorcentajeDescuento extends DiscountDecorator {

    private double percentage;

    public PorcentajeDescuento(IDiscountComponent component, double porcentaje) {
        super(component);
        this.percentage = porcentaje;
    }

    // Llama a metodo getPrice para obtener el precio y luego le aplica el % de descuento correspondiente.
    @Override
    public double getPrice(List<Productos> productos) {
        double precioBase = super.getPrice(productos);
        double descuento = precioBase * (this.percentage / 100);
        System.out.printf("Aplicando descuento del %.0f%%: -$%.2f\n", this.percentage, descuento);
        return precioBase - descuento;
    }
}
