/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication16;

import java.util.Scanner;

/**
 *
 * @author PERSONAL
 */
public class JavaApplication16 {

    static double calcular01(double valorHora, int cantidadHoras) {
        double total = valorHora * cantidadHoras; 
        return total;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.print("Ingresa el nombre del trabajador: ");
        String nombre = sc.nextLine();

        System.out.print("Ingresa el pago por hora: ");
        double pago = sc.nextDouble();

        System.out.print("Ingresa las horas trabajadas: ");
        int horas = sc.nextInt();

        // 5. Llamada al método calcular01 desde el main
        double resultado = calcular01(pago, horas);

        System.out.println("hora");
        System.out.println("Trabajador: " + nombre);
        System.out.println("Sueldo total: " + resultado);
    }
}