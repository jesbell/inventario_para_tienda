package com;

import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {

    public static void main(String[] args) {
        TiendaElectronica miTienda = new TiendaElectronica();

        System.out.println(" INICIO DEL SISTEMA DE INVENTARIO ");


        // Agregar productos al inventario
        Televisor tvSmart = new Televisor("Smart TV", 850500, 5, "60 pulgadas", "4K");
        ComputadoraPortatil pcgamer = new ComputadoraPortatil("PC Gamer", 1800000, 2, "Gamer", 16, "HD");
        Televisor tvBasico = new Televisor("TV LG", 350000, 1, "52 pulgadas", "HD");
        ComputadoraPortatil AsusPC = new ComputadoraPortatil("Asus Vivobook", 600000, 0, "Asus", 8, "4K");

        miTienda.agregarProducto(tvSmart);
        miTienda.agregarProducto(pcgamer);
        miTienda.agregarProducto(tvBasico);
        miTienda.agregarProducto(AsusPC);    

        // Mostrar el inventario inicial
        miTienda.mostrarTodosLosProductos();

        // Realizando ventas
        System.out.println("===== EJECUTANDO VENTAS =====");    
        miTienda.realizarVenta("Smart TV");
        miTienda.realizarVenta("PC Gamer");
        miTienda.realizarVenta("TV LG");
        miTienda.realizarVenta("TV LG");
        miTienda.realizarVenta("Asus Vivobook");
        // venta producto inexistente
        miTienda.realizarVenta("PS5");

        // Muestra inventario actualizado
        miTienda.mostrarTodosLosProductos();
    
    }


    
}
