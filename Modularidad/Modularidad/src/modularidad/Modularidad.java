/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modularidad;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class Modularidad {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
Scanner sc = new Scanner (System.in);

        System.out.println("Ingrese el nombre del estudiante: ");
       String nombre = sc.nextLine();
        System.out.println("Inrgese la cantidad de notas a registrar");
        int n = sc.nextInt();
        
        double[]notas= new double[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese la nota "+ (i+1) +" : ");
            notas [i]= sc.nextDouble();
        }
        Estudiante estudiante = new Estudiante(nombre,notas);
      CalculoAcademico ca= new CalculoAcademico();
    
      double promedio = ca.calculoPromedio(notas);
      
        System.out.println("Desea aplicar el punto extra?(1= Si, 0=No)");
        int op= sc.nextInt();
        if(op == 1){
            boolean aprueba = ca.aprueba(promedio);
promedio= ca.puntoExtra(promedio);
Reporte.mostrar(estudiante, promedio, aprueba);
        }else{
boolean aprueba = ca.aprueba(promedio);
Reporte.mostrar(estudiante, promedio, aprueba);
        }
        sc.close();
    }
    
}
