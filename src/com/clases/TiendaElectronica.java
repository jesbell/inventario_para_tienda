package com.clases;

import java.util.ArrayList;
import java.util.List;

public class TiendaElectronica {

    private List<ProductoElectrodomestico> listaDeProductos;

    public TiendaElectronica() {
        this.listaDeProductos = new ArrayList<>();
    }

    // Agrega producto
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
        System.out.println("Producto '" + producto.getNombre() + "' agregado a inventario.");
    }

    // Muestra todos los productos
    public void mostrarTodosLosProductos() {

        System.out.println("==== INVENTARIO COMPLETO DE LA TIENDA ====");
    
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
        }
    }

    // Buscar producto por su nombre
    public ProductoElectrodomestico buscarProducto(String nombre) {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            if (producto.getNombre().equalsIgnoreCase(nombre)) {
                return producto;
            }
        }
        return null;
    }

    // Realiza una venta
    public void realizarVenta(String nombreProducto) {
        ProductoElectrodomestico producto = buscarProducto(nombreProducto);

        if (producto != null) {
            if (producto.getCantidadDisponible() > 0) {
                producto.setCantidadDisponible(producto.getCantidadDisponible() - 1);
                System.out.println("Venta realizada de 1 unidad de '" + nombreProducto + "'.");
                System.out.println("Cantidad Actualizada disponible: " + producto.getCantidadDisponible());
            } else {
                System.out.println("Producto agotado: '" + nombreProducto + "'.");
            }
        } else {
            System.out.println("Producto no encontrado: '" + nombreProducto + "'.");
        }
        System.out.println();
    }
    
}
