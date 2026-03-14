/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema;

/**
 *
 * @author Jordy
 */

import java.util.ArrayList;
import java.util.List;
import Modelo.Usuario;
import Modelo.Ejercicio;

public class Sistema {

    private List<Usuario> usuarios;
    private List<Ejercicio> ejerciciosDisponibles;

    public Sistema() {
        usuarios = new ArrayList<>();
        ejerciciosDisponibles = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarEjercicio(Ejercicio ejercicio) {
        ejerciciosDisponibles.add(ejercicio);
    }

    public void listarEjercicios() {
        for (Ejercicio e : ejerciciosDisponibles) {
            System.out.println(e.getNombre());
        }
    }
    
    public Usuario autenticarUsuario(String username, String password) throws Exception {

        for (Usuario u : usuarios) {
            if (u.getUsername().equals(username) && u.getPassword().equals(password)) {
                return u;
            }
        }

    throw new Exception("Usuario o contraseña incorrectos");
    }
    
}