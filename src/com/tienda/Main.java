package com.tienda;

import com.tienda.controller.AppController;
import com.tienda.model.Productos;
import java.util.Arrays;
import java.util.List;

/**
 *
 * @author Rai
 */
public class Main {

    public static void main(String[] args) {
        // Configurar los datos iniciales (catalogo de productos).
        List<Productos> catalogo = Arrays.asList(new Productos("Camiseta Basica", 15000, "Poleras"),
                new Productos("Jeans Clasicos", 25000, "Pantalones"),
                new Productos("Zapatillas Urbanas", 50000, "Calzado"));

        // Crear el controlador principal con los datos.
        AppController app = new AppController(catalogo);

        // Ejecutar aplicacion.
        app.iniciarAplicacion();
    }
}
