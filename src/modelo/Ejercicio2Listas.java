/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author edg05
 */
public class Ejercicio2Listas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Double> lista1 = new ArrayList<>();
        List<Double> lista2 = new ArrayList<>();

        System.out.print("¿Cuántos números tendrá cada lista?: ");
        int n = sc.nextInt();

        System.out.println("Cargando Lista 1:");
        for (int i = 0; i < n; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            lista1.add(sc.nextDouble());
        }

        System.out.println("Cargando Lista 2:");
        for (int i = 0; i < n; i++) {
            System.out.print("Valor " + (i + 1) + ": ");
            lista2.add(sc.nextDouble());
        }

        System.out.println("\nResultados de la multiplicación cruzada:");
        for (int i = 0; i < n; i++) {
            double resultado = lista1.get(i) * lista2.get(n - 1 - i);
            System.out.println(lista1.get(i) + " * " + lista2.get(n - 1 - i) + " = " + resultado);
        }
    }
}
