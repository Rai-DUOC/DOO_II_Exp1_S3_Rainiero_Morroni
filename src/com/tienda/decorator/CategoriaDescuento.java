package com.tienda.decorator;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
public class CategoriaDescuento extends DiscountDecorator {

    private String categoria;
    private double porcentaje;

    public CategoriaDescuento(IDiscountComponent component, String categoria, double porcentaje) {
        super(component);
        this.categoria = categoria;
        this.porcentaje = porcentaje;
    }

    // Llama al metodo getPrice para obtener el precio del producto y luego le aplica el descuento segun su  categoria.
    @Override
    public double getPrice(List<Productos> productos) {
        double precioBase = super.getPrice(productos);
        double descuento = 0;
        for (Productos p : productos) {
            if (p.getCategoria().equals(this.categoria)) {
                descuento += p.getPrecio() * (this.porcentaje / 100);
            }
        }
        System.out.printf("Aplicando %.0f%% en categoria '%s': -$%.2f\n", this.porcentaje, this.categoria, descuento);
        return precioBase - descuento;
    }
}
