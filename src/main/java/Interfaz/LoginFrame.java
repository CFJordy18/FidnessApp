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
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JOptionPane;
import java.awt.GridLayout;
import Interfaz.MenuFrame;

public class LoginFrame extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;
    private JButton btnSalir;

    public LoginFrame() {

        setTitle("FIDNESS - Login");
        setSize(350,200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3,2,10,10));

        panel.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panel.add(txtUsuario);

        panel.add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        btnIngresar = new JButton("Ingresar");
        btnSalir = new JButton("Salir");

        panel.add(btnIngresar);
        panel.add(btnSalir);

        add(panel);

        btnIngresar.addActionListener(e -> login());

        btnSalir.addActionListener(e -> System.exit(0));
    }

    private void login() {

        String usuario = txtUsuario.getText();
        String password = new String(txtPassword.getPassword());

        if(usuario.equals("jordy123") && password.equals("1234")){

            JOptionPane.showMessageDialog(this,"Login exitoso");

            MenuFrame menu = new MenuFrame();
            menu.setVisible(true);

            this.dispose();

        } else {

            JOptionPane.showMessageDialog(this,"Usuario o contraseña incorrectos");

        }
    }
}

