/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Jordy
 */

public class Ejercicio {

    private int id;
    private String nombre;
    private String tipo;
    private String descripcion;
    private int duracionMinutos;

    public Ejercicio(int id, String nombre, String tipo, String descripcion, int duracionMinutos) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.duracionMinutos = duracionMinutos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void mostrarInformacion() {
        System.out.println("Ejercicio: " + nombre);
        System.out.println("Tipo: " + tipo);
        System.out.println("Duración: " + duracionMinutos + " minutos");
        System.out.println("Descripción: " + descripcion);
    }
}