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
public class Ejercicio4Oracion {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese una oración:");
        String oracion = sc.nextLine().toLowerCase();

        List<Character> listaCaracteres = new ArrayList<>();
        for (char c : oracion.toCharArray()) {
            listaCaracteres.add(c);
        }

        int vocales = 0, consonantes = 0, espacios = 0;

        for (Character c : listaCaracteres) {
            if (Character.isWhitespace(c)) {
                espacios++;
            } else if (c >= 'a' && c <= 'z') {
                if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                    vocales++;
                } else {
                    consonantes++;
                }
            }
        }

        System.out.println("Resultados:");
        System.out.println("Vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
        System.out.println("Espacios en blanco: " + espacios);
    }
}
