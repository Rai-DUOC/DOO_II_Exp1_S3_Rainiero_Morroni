package com.tienda.decorator;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
// Clase para calcular el precio total.
public class PrecioBaseOrder implements IDiscountComponent {

    @Override
    public double getPrice(List<Productos> productos) {
        return productos.stream().mapToDouble(Productos::getPrecio).sum();
    }
}
