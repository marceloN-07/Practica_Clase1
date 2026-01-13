/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modempleado;

/**
 *
 * @author ASUS
 */
public class ReporteNomina implements Reporte {

    @Override
    public void mostrar(Empleado empleado, double promedio, boolean aceptable) {
    System.out.println("Empleado: " + empleado.nombre);
        System.out.println("Promedio: " + promedio);
        System.out.println("Estado: " + (aceptable ? "Aceptable" : "No aceptable"));
    }

    
}

