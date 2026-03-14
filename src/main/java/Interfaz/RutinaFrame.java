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

public class RutinaFrame extends JFrame {

    private JTextArea txtRutinas;
    private JButton btnVolver;

    public RutinaFrame() {

        setTitle("Mis Rutinas");
        setSize(400,300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        txtRutinas = new JTextArea();

        txtRutinas.setText(
                "Rutina Piernas\n" +
                "- Sentadillas\n" +
                "- Prensa\n\n" +
                "Rutina Pecho\n" +
                "- Flexiones\n" +
                "- Press banca\n"
        );

        btnVolver = new JButton("Volver al menú");

        btnVolver.addActionListener(e -> {
            MenuFrame menu = new MenuFrame();
            menu.setVisible(true);
            this.dispose();
        });

        JPanel panel = new JPanel(new BorderLayout());

        panel.add(txtRutinas, BorderLayout.CENTER);
        panel.add(btnVolver, BorderLayout.SOUTH);

        add(panel);
    }
}