/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Jordy
 */

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Rutina {

    private int id;
    private String nombre;
    private List<Ejercicio> ejercicios;
    private LocalDate fechaCreacion;

    public Rutina(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
        this.fechaCreacion = LocalDate.now();
        this.ejercicios = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejercicios.add(ejercicio);
    }

    public void eliminarEjercicio(Ejercicio ejercicio) {
        ejercicios.remove(ejercicio);
    }

    public void mostrarRutina() {

        System.out.println("Rutina: " + nombre);
        System.out.println("Fecha: " + fechaCreacion);

        for (Ejercicio e : ejercicios) {
            System.out.println("- " + e.getNombre());
        }
    }
}