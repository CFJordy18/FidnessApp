/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author Jordy
 */

import java.util.ArrayList;
import java.util.List;

public class Usuario extends Persona {

    private String username;
    private String password;
    private List<Rutina> rutinas;

    public Usuario(int id, String nombre, String username, String password) {
        super(id, nombre);
        this.username = username;
        this.password = password;
        this.rutinas = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public void agregarRutina(Rutina rutina) {
        rutinas.add(rutina);
    }

    public void verRutinas() {
        for (Rutina r : rutinas) {
            System.out.println(r.getNombre());
        }
    }

    public void eliminarRutina(Rutina rutina) {
        rutinas.remove(rutina);
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("Usuario: " + nombre + " (" + username + ")");
    }   

}