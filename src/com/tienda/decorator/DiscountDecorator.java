package com.tienda.decorator;

import com.tienda.model.Productos;
import java.util.List;

/**
 *
 * @author Rai
 */
public abstract class DiscountDecorator implements IDiscountComponent {

    protected IDiscountComponent dsctoComponent;

    public DiscountDecorator(IDiscountComponent component) {
        this.dsctoComponent = component;
    }

    @Override
    public double getPrice(List<Productos> productos) {
        return dsctoComponent.getPrice(productos);
    }
}
