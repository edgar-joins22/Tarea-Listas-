/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package modelo;

import javax.swing.JOptionPane;

/**
 *
 * @author edg05
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        // ===== Lista de # del 1 al 10 =====
        System.out.println("Lista de # Pares del 0 al 1000 ");

        int[] listN = new int[10];
        for (int i = 0; i < 10; i++) {
            listN[i] = i + 1;
            System.out.println(listN[i]);
        }

        // ===== Lista de # Pares del 0 al 1000 =====
        System.out.println("Lista de # Pares del 0 al 1000 ");

        int[] pares = new int[501];
        for (int i = 0; i < 501; i++) {
            pares[i] = i * 2;
            System.out.println(pares[i]);
        }
        
        //       ===== Realizar el nombramiento de 3 listas para su multiplicacion =====
        //          Lista 1 = 10 Números enteros
        //          Lista 2 = 10 Números enteros
        //          Lista 3 = La multiplicación de las dos listas entre si
        //         Declarar las 3 listas

        int[] lista1 = new int[10];
        int[] lista2 = new int[10];
        int[] lista3 = new int[10];

        // ===== INGRESAR PRIMERA LISTA (separados por guión bajo) =====
        JOptionPane.showMessageDialog(null, "=== INGRESE 10 NÚMEROS PARA LA LISTA 1 ===");
        String entrada1 = JOptionPane.showInputDialog("Ingrese los 10 números separados por guión bajo (_):");
        String[] numeros1 = entrada1.split("_");

        for (int i = 0; i < 10; i++) {
            lista1[i] = Integer.parseInt(numeros1[i].trim());
        }

        // ===== INGRESAR SEGUNDA LISTA (separados por guión bajo) =====
        JOptionPane.showMessageDialog(null, "=== INGRESE 10 NÚMEROS PARA LA LISTA 2 ===");
        String entrada2 = JOptionPane.showInputDialog("Ingrese los 10 números separados por guión bajo (_):)");
        String[] numeros2 = entrada2.split("_");

        for (int i = 0; i < 10; i++) {
            lista2[i] = Integer.parseInt(numeros2[i].trim());
        }

        // ===== MULTIPLICAR LAS LISTAS =====
        for (int i = 0; i < 10; i++) {
            lista3[i] = lista1[i] * lista2[i];
        }

        // ===== MOSTRAR RESULTADOS =====
        String resultado = "=== RESULTADOS ===\n\n";
        resultado += "Lista 1: ";
        for (int i = 0; i < 10; i++) {
            resultado += lista1[i];
            if (i < 9) {
                resultado += " _ ";
            }
        }

        resultado += "\nLista 2: ";
        for (int i = 0; i < 10; i++) {
            resultado += lista2[i];
            if (i < 9) {
                resultado += " _ ";
            }
        }

        resultado += "\n\nLista 3 (Multiplicación): ";
        for (int i = 0; i < 10; i++) {
            resultado += lista3[i];
            if (i < 9) {
                resultado += " _ ";
            }
        }

        JOptionPane.showMessageDialog(null, resultado);
    }
}
