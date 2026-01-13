/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modempleado;

/**
 *
 * @author ASUS
 */
public class CalculoNomina implements CalculadoraNomina {
//Se dividieron las responsabilidades y se hizo diferentes interfaces y cada una de ellas tendra su clase hija
    @Override
    public double calcularPromedio(Empleado empleado) {
  double suma = 0;
        for (double s : empleado.sueldos) {
            suma += s;
        }
        return suma / empleado.sueldos.length;    }

}
