package com.tienda.controller;

import com.tienda.model.Productos;
import com.tienda.view.ProductView;
import java.util.List;

/**
 *
 * @author Rai
 */
// Clase para gestionar el catalogo de productos.
public class ProductController {

    private List<Productos> catalogo;

    public ProductController(List<Productos> catalogo) {
        this.catalogo = catalogo;
    }

    // Metodo para mostrar el catalogo de productos.
    public void mostrarCatalogo() {
        ProductView.mostrarProductos(catalogo);
    }

    // Metodo devuelve la lista de productos del catalogo. Permite que otros controladores accedan a los productos.
    public List<Productos> getCatalogo() {
        return this.catalogo;
    }
}
