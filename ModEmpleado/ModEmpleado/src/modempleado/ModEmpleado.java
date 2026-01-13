/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modempleado;

/**
 *
 * @author ASUS
 */
import java.util.Scanner;

public class ModEmpleado {

    public static void main(String[] args) {

      Scanner sc = new Scanner(System.in);

        System.out.print("Nombre del empleado: ");
        String nombre = sc.nextLine();

        System.out.print("Cantidad de sueldos: ");
        int n = sc.nextInt();

        double[] sueldos = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Sueldo " + (i + 1) + ": ");
            sueldos[i] = sc.nextDouble();
        }

        Empleado emp = new Empleado(nombre, sueldos);

        CalculadoraNomina calculadora = new CalculoNomina();
        double promedio = calculadora.calcularPromedio(emp);

        System.out.print("¿Aplicar bono? (1 = Sí, 0 = No): ");
        int op = sc.nextInt();

        if (op == 1) {
            Bono bono = new BonoSimple();
            promedio = bono.aplicarBono(promedio);
        }

        boolean aceptable = promedio >= 400;

        Reporte reporte = new ReporteNomina();
        reporte.mostrar(emp, promedio, aceptable);

        sc.close();
    }
}

