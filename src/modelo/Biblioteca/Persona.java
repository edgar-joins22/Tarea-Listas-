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

public class Persona {

    private String nombre;
    private List<Libro> librosLeidos; 

    public Persona(String nombre) {
        this.nombre = nombre;
        this.librosLeidos = new ArrayList<>();
    }

    public void agregarLibro(Libro libro) {
        this.librosLeidos.add(libro);
    }

    public String getNombre() {
        return nombre;
    }

    public List<Libro> getLibrosLeidos() {
        return librosLeidos;
    }
}
