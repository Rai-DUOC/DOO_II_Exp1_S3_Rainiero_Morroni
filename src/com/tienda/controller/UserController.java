package com.tienda.controller;

import com.tienda.model.User;

/**
 *
 * @author Rai
 */
//Clase para gestionar interacciones basicas con el usuario.
public class UserController {

    private User user;

    public UserController(User user) {
        this.user = user;
    }

    // Metodo para desplegar mensaje de bienvenida al usuario.
    public void mensajeBienvenida() {
        System.out.println("Bienvenido, " + user.getUsername() + "!");
    }
}
