/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionfisica;

/**
 *
 * @author owners
 */
public class Deportista {
 

    private String nombre;
    private double[] marcas;

    public Deportista(String nombre, double[] marcas) {
        this.nombre = nombre;
        this.marcas = marcas;
    }

    public String getNombre() {
        return nombre;
    }

    public double[] getMarcas() {
        return marcas;
    }
}
