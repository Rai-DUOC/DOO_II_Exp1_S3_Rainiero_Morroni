package com.tienda.controller;

import com.tienda.command.*;
import com.tienda.decorator.*;
import com.tienda.model.*;
import java.util.List;

/**
 *
 * @author Rai
 */
// Clase controladora principal de la tienda.
public class AppController {

    private UserController userController;
    private ProductController productController;
    private OrderController orderController;

    public AppController(List<Productos> catalogo) {
        // Inicializa los componentes de la aplicacion.
        User user = new User("Cliente_Prueba_1");
        Order order = new Order(user);

        this.userController = new UserController(user); // Controlador de usuario
        this.productController = new ProductController(catalogo); // Controlador de productos
        this.orderController = new OrderController(order); // Controlador de pedidos
    }

    // Metodo para simular flujo de compra en la tienda.
    public void iniciarAplicacion() {
        System.out.println("--- Inicializando Tienda ---");

        userController.mensajeBienvenida();
        productController.mostrarCatalogo();

        // Logica para agregar productos al carro.
        System.out.println("\n--- Cliente agrega productos a su carrito de compras ---");
        Productos producto1 = productController.getCatalogo().get(0); // Camiseta
        Productos producto2 = productController.getCatalogo().get(1); // Jeans

        // Agregar productos a la orden.
        orderController.addProducto(producto1);
        orderController.addProducto(producto2);

        // Aplicacion de descuentos a traves de clase PertentageDiscountCommand (-10%).
        ICommand command10off = new PercentageDiscountCommand(orderController, 10);
        command10off.execute();

        // Uso de clase Singleton DiscountManager.
        DiscountManager.getInstance().registrarDescuento("Porcentaje");

        // Decoradores para aplicar descuento combinado (Dscto categoria + Dscto porcentaje)
        System.out.println("\n--- Aplicando descuentos combinados ---");
        IDiscountComponent calcPrecio = new PrecioBaseOrder();
        calcPrecio = new PorcentajeDescuento(calcPrecio, 10);
        calcPrecio = new CategoriaDescuento(calcPrecio, "Poleras", 20);

        //Calculo precio final.
        double precioFinal = calcPrecio.getPrice(orderController.getOrder().getProductos());
        orderController.setPrecioFinal(precioFinal);

        //Mensaje para emular la finalizacion del proceso de compra.
        System.out.println("\n ¡Orden de compra completada!");
        System.out.println("¡Gracias por tu compra!");
    }
}
