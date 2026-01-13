/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package evaluacionfisica;

/**
 *
 * @author owners
 */public class CalculoRendimiento implements EstrategiaRendimiento {

    @Override
    public double calcular(double[] marcas) {
        double suma = 0;
        for (double m : marcas) {
            suma += m;
        }
        return suma / marcas.length; // promedio
    }

    @Override
    public boolean esAlto(double valor) {
        return valor >= 8.0; // ejemplo de umbral de rendimiento alto
    }

    @Override
    public double aplicarMejora(double valor) {
        return valor * 1.10; // mejora del 10%
    }
}
