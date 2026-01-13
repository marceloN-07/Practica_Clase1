/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modempleado;

/**
 *
 * @author ASUS
 */
public class BonoSimple implements Bono {

    @Override
    public double aplicarBono(double monto) {
return monto * 1.10;
    }
    
}
