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
import javax.swing.JTextArea;
import javax.swing.JButton;
import javax.swing.JPanel;
import java.awt.BorderLayout;

public class EjerciciosFrame extends JFrame {

    private JTextArea txtEjercicios;
    private JButton btnVolver;

    public EjerciciosFrame() {

        setTitle("Lista de Ejercicios");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        txtEjercicios = new JTextArea();
        txtEjercicios.setText(
                "Sentadillas - Piernas\n"
                + "Flexiones - Pecho\n"
                + "Dominadas - Espalda\n"
                + "Abdominales - Core"
        );

        btnVolver = new JButton("Volver");

        btnVolver.addActionListener(e -> {
            MenuFrame menu = new MenuFrame();
            menu.setVisible(true);
            this.dispose();
        });

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(txtEjercicios, BorderLayout.CENTER);
        panel.add(btnVolver, BorderLayout.SOUTH);

        add(panel);
    }
}