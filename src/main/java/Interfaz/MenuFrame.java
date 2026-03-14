/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Interfaz;

/**
 *
 * @author Jordy
 */

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.GridLayout;

public class MenuFrame extends JFrame {

    private JButton btnEjercicios;
    private JButton btnRutinas;
    private JButton btnSalir;

    public MenuFrame() {

        setTitle("FIDNESS - Menú Principal");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        btnEjercicios = new JButton("Ver Ejercicios");
        btnRutinas = new JButton("Mis Rutinas");
        btnSalir = new JButton("Cerrar Sesión");

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,1,10,10));

        panel.add(btnEjercicios);
        panel.add(btnRutinas);
        panel.add(btnSalir);

        add(panel);

        btnEjercicios.addActionListener(e -> {
            EjerciciosFrame ejercicios = new EjerciciosFrame();
            ejercicios.setVisible(true);
            this.dispose();
        });

        btnRutinas.addActionListener(e -> {
            RutinaFrame rutina = new RutinaFrame();
            rutina.setVisible(true);
            this.dispose();
        });

        btnSalir.addActionListener(e -> {
            LoginFrame login = new LoginFrame();
            login.setVisible(true);
            this.dispose();
        });
    }
}