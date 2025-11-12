package com.clases;

public class Televisor extends ProductoElectrodomestico {
    private String tamanoPantalla;
    private String resolucion;

    public Televisor(String nombre, double precio, int cantidadDisponible, String tamanoPantalla, String resolucion) {
        super(nombre, precio, cantidadDisponible);
        this.tamanoPantalla = tamanoPantalla;
        this.resolucion = resolucion;
    }

    public String getTamanoPantalla() {
        return tamanoPantalla;
    }

    public String getResolucion() {
        return resolucion;
    }

    // Muestra información producto televisor
    public void mostrarInformacion() {
        super.mostrarInformacion(); // Reutiliza la información de la clase base
        System.out.println("Tamaño de Pantalla: " + tamanoPantalla);
        System.out.println("Resolución: " + resolucion);
        System.out.println();
    }  
    
}
