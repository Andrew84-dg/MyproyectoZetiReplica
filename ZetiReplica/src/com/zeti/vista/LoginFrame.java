package com.zeti.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.zeti.controlador.UsuarioDAO;
import com.zeti.modelo.Usuario;

public class LoginFrame extends JFrame {

    private JTextField usuarioField;
    private JPasswordField passField;

    public LoginFrame() {
        // Pantalla completa
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        //setUndecorated(true); // Oculta barra de título
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Fondo gris claro
        getContentPane().setBackground(new Color(240, 240, 240));
        setLayout(new GridBagLayout()); // Centrar panel

        // Panel central (formulario)
        JPanel loginPanel = new JPanel();
        loginPanel.setPreferredSize(new Dimension(400, 500));
        loginPanel.setBackground(Color.WHITE);
        loginPanel.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        loginPanel.setLayout(new BoxLayout(loginPanel, BoxLayout.Y_AXIS));

        // Espacio superior
        loginPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Título
        JLabel titulo = new JLabel("ZETI");
        titulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setForeground(new Color(30, 30, 30));
        loginPanel.add(titulo);

        // Espacio
        loginPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Documento de identidad
        JLabel usuarioLabel = new JLabel("Documento de Identidad");
        usuarioLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        usuarioLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        loginPanel.add(usuarioLabel);

        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        usuarioField = new JTextField(20);
        usuarioField.setMaximumSize(new Dimension(300, 30));
        loginPanel.add(usuarioField);

        // Espacio
        loginPanel.add(Box.createRigidArea(new Dimension(0, 30)));

        // Contraseña
        JLabel passLabel = new JLabel("Contraseña");
        passLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        loginPanel.add(passLabel);

        loginPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        passField = new JPasswordField(20);
        passField.setMaximumSize(new Dimension(300, 30));
        loginPanel.add(passField);

        // Espacio
        loginPanel.add(Box.createRigidArea(new Dimension(0, 40)));

        // Botón iniciar sesión
        JButton loginButton = new JButton("Iniciar Sesión");
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        loginButton.setBackground(new Color(33, 150, 243));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Arial", Font.BOLD, 14));
        loginButton.setPreferredSize(new Dimension(300, 40));
        loginButton.setMaximumSize(new Dimension(300, 40));

        loginButton.addActionListener(e -> verificarCredenciales());

        loginPanel.add(loginButton);

        // Agregar panel al centro
        add(loginPanel);
    }

    private void verificarCredenciales() {
        String usuario = usuarioField.getText();
        String clave = new String(passField.getPassword());

        Usuario u = UsuarioDAO.verificarLogin(usuario, clave);

        if (u != null) {
            dispose();
            new MenuPrincipal(u).setVisible(true);
        } else {
            JOptionPane.showMessageDialog(this, "Documento o contraseña incorrectos.");
        }
    }
}
