/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author edg05
 */
public class Ejercicio1Primos {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Integer> primos = new ArrayList<>(Arrays.asList(2, 3, 5, 7, 11, 13, 17, 19, 23, 29, 31, 37, 41, 43, 47, 53, 59, 61, 67, 71, 73, 79, 83, 89, 97));

        System.out.print("Ingrese un número para verificar si es primo (del 1 al 100): ");
        int numero = sc.nextInt();

        if (primos.contains(numero)) {
            System.out.println("El número " + numero + " se encuentra en la lista de números primos.");
        } else {
            System.out.println("El número " + numero + " no es primo (o no está en nuestra lista).");
        }
    }
}
