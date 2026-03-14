/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

/**
 *
 * @author Jordy
 */

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

import Modelo.Usuario;
import Modelo.Rutina;
import Modelo.Ejercicio;
import Sistema.Sistema;
import Interfaz.LoginFrame;

public class Main {

    public static void main(String[] args) {

        Sistema sistema = new Sistema();

        Usuario usuario1 = new Usuario(1, "Jordy", "jordy123", "1234");

        Rutina rutina1 = new Rutina(1, "Rutina Piernas");

        Ejercicio ejercicio1 = new Ejercicio(
                1,
                "Sentadillas",
                "Piernas",
                "Ejercicio para fortalecer piernas",
                10
        );

        rutina1.agregarEjercicio(ejercicio1);

        usuario1.agregarRutina(rutina1);

        sistema.registrarUsuario(usuario1);

        rutina1.mostrarRutina();

        try {
            Usuario usuarioLogueado = sistema.autenticarUsuario("jordy123", "1234");
            System.out.println("Inicio de sesión exitoso: " + usuarioLogueado.getNombre());
        } catch (Exception e) {
            System.out.println("Error al iniciar sesión: " + e.getMessage());
        }

        LoginFrame login = new LoginFrame();
        login.setVisible(true);
    }
}