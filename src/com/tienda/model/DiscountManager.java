package com.tienda.model;

/**
 *
 * @author Rai
 */
// Clase para la gestion de descuentos.
public class DiscountManager {

    // === Singleton ===
    // Se crea la unica instancia de la clase al iniciar.
    private static final DiscountManager instance = new DiscountManager();

    // El constructor es privado para que nadie pueda crear instancias libremente
    private DiscountManager() {
        System.out.println("DiscountManager Iniciado");
    }

    // Metodo estatico unico para acceder a la instancia.
    public static DiscountManager getInstance() {
        return instance;
    }

    // Metodo para registrar el tipo de descuento aplicado.
    public void registrarDescuento(String tipo) {
        System.out.println("-> Descuento tipo " + tipo + " aplicado.");
    }
}
