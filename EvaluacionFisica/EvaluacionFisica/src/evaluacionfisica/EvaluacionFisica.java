/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package evaluacionfisica;

import java.util.Scanner;

/**
 *
 * @author owners
 */
public class EvaluacionFisica {

    /**
     * @param args the command line arguments
     */
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Ingrese el nombre del deportista: ");
    String nombre = sc.nextLine();

    System.out.print("Ingrese la cantidad de marcas: ");
    int n = sc.nextInt();

    double[] marcas = new double[n];
    for (int i = 0; i < n; i++) {
        System.out.print("Ingrese la marca " + (i + 1) + ": ");
        marcas[i] = sc.nextDouble();
    }

    Deportista dep = new Deportista(nombre, marcas);

    // Dependencia a la abstracción
    EstrategiaRendimiento estrategia = new CalculoRendimiento();

    double resultado = estrategia.calcular(dep.getMarcas());
    boolean alto = estrategia.esAlto(resultado);

    System.out.print("¿Desea aplicar mejora? (1=Sí / 0=No): ");
    int op = sc.nextInt();

    if (op == 1) {
        resultado = estrategia.aplicarMejora(resultado);
    }

    ReporteRendimiento.mostrar(dep, resultado, alto);
    sc.close();
}
}

