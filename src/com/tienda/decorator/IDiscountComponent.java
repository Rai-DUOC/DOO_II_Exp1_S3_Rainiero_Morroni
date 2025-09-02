package com.tienda.decorator;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
public interface IDiscountComponent {

    double getPrice(List<Productos> productos);
}
