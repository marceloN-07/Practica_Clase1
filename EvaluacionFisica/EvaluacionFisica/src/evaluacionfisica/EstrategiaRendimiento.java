/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package evaluacionfisica;

/**
 *
 * @author owners
 */
public interface EstrategiaRendimiento {
 double calcular(double[] marcas);
    boolean esAlto(double valor);
    double aplicarMejora(double valor);
}
