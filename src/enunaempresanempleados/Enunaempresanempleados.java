/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package enunaempresanempleados;

import java.util.Scanner;

/**
 *
 * @author usuario
 */
public class Enunaempresanempleados {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        int n; // cantidad de empleados
        int entre100y300 = 0;
        int masDe300 = 0;
        double totalSueldos = 0;

        System.out.print("Ingrese la cantidad de empleados: ");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print("Ingrese el sueldo del empleado " + i + ": ");
            double sueldo = sc.nextDouble();

            // Contadores según el rango
            if (sueldo >= 100 && sueldo <= 300) {
                entre100y300++;
            } else if (sueldo > 300) {
                masDe300++;
            }

            // Acumulador total
            totalSueldos += sueldo;
        }

        // Mostrar resultados
        System.out.println("\n--- RESULTADOS ---");
        System.out.println("Empleados que cobran entre Q100.00 y Q300.00: " + entre100y300);
        System.out.println("Empleados que cobran más de Q300.00: " + masDe300);
        System.out.println("Total que gasta la empresa en sueldos: Q" + totalSueldos);
    }
    
}
