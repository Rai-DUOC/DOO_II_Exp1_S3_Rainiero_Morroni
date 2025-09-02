package com.tienda.model;

/**
 *
 * @author Rai
 */
// Representa al usuario o cliente de la tienda.
public class User {

    private String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}
