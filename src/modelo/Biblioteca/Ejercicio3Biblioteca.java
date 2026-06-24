/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.Biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author edg05
 */
public class Ejercicio3Biblioteca {

    public static void main(String[] args) {
        // A. Crear una lista de Libros
        List<Libro> catalogo = new ArrayList<>();
        catalogo.add(new Libro("Java para Principiantes"));
        catalogo.add(new Libro("Cien años de soledad"));
        catalogo.add(new Libro("Don Quijote"));
        catalogo.add(new Libro("El Principito"));
        catalogo.add(new Libro("Patrones de Diseño"));
        catalogo.add(new Libro("Código Limpio"));
        catalogo.add(new Libro("El Hobbit"));
        catalogo.add(new Libro("Crónica de una muerte anunciada"));
        catalogo.add(new Libro("Fundación"));

        // B. Crear una lista de Personas
        List<Persona> listaPersonas = new ArrayList<>();
        listaPersonas.add(new Persona("alan Tulcanazo"));
        listaPersonas.add(new Persona("Maria Rodriguez"));
        listaPersonas.add(new Persona("Michael Fuerez"));

        int libroActual = 0;
        for (Persona p : listaPersonas) {
            for (int i = 0; i < 3; i++) {
                if (libroActual < catalogo.size()) {
                    p.agregarLibro(catalogo.get(libroActual));
                    libroActual++;
                }
            }
        }
        
        System.out.println("--- REPORTE DE LECTURA ---");
        for (Persona p : listaPersonas) {
            System.out.println("\nLector: " + p.getNombre());
            System.out.println("Libros leídos por cada persona:");
            for (Libro l : p.getLibrosLeidos()) {
                System.out.println(" - " + l.getTitulo());
            }
        }
    }
}
