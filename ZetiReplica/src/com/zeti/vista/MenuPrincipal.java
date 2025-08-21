package com.zeti.vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import com.zeti.modelo.Usuario;

public class MenuPrincipal extends JFrame {

    private Usuario usuario;

    public MenuPrincipal(Usuario usuario) {
        this.usuario = usuario;

        // Pantalla completa
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 245, 245));
        setLayout(new BorderLayout());

        // Barra superior
        JPanel encabezado = new JPanel(new BorderLayout());
        encabezado.setPreferredSize(new Dimension(getWidth(), 50));
        encabezado.setBackground(new Color(33, 150, 243));

        JLabel titulo = new JLabel("  ZETI - Senderos de Paz");
        titulo.setFont(new Font("Arial", Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        encabezado.add(titulo, BorderLayout.WEST);

        JPanel panelDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        panelDerecho.setOpaque(false);

        JLabel anioLabel = new JLabel("2025");
        anioLabel.setForeground(Color.WHITE);
        anioLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        panelDerecho.add(anioLabel);

        JButton usuarioBtn = new JButton("👤");
        usuarioBtn.setToolTipText("Opciones de Usuario");
        usuarioBtn.setFocusable(false);
        usuarioBtn.setBackground(new Color(33, 150, 243));
        usuarioBtn.setForeground(Color.WHITE);
        usuarioBtn.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Menú de usuario
        JPopupMenu usuarioMenu = new JPopupMenu();
        JMenuItem cambiarClave = new JMenuItem("Cambiar Contraseña");
        JMenuItem cerrarSesion = new JMenuItem("Cerrar Sesión");
        usuarioMenu.add(cambiarClave);
        usuarioMenu.add(cerrarSesion);

        usuarioBtn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                usuarioMenu.show(usuarioBtn, 0, usuarioBtn.getHeight());
            }
        });

        cambiarClave.addActionListener(e -> {
            JOptionPane.showMessageDialog(null, "Función para cambiar contraseña (aún no implementada)");
        });

        cerrarSesion.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        panelDerecho.add(usuarioBtn);
        encabezado.add(panelDerecho, BorderLayout.EAST);
        add(encabezado, BorderLayout.NORTH);

        // Barra lateral izquierda
        JPanel barraIzquierda = new JPanel();
        barraIzquierda.setLayout(new BoxLayout(barraIzquierda, BoxLayout.Y_AXIS));
        barraIzquierda.setPreferredSize(new Dimension(60, getHeight()));
        barraIzquierda.setBackground(new Color(60, 63, 65));
        barraIzquierda.setBorder(BorderFactory.createEmptyBorder(20, 5, 20, 5));

        // Botones del menú lateral
        JButton btn1 = crearBotonMenu("1", "Estudiantes", new String[]{"Crear Estudiante", "Estudiantes"});
        JButton btn2 = crearBotonMenu("2", "Notas", new String[]{"Cargar Notas"});
        JButton btn3 = crearBotonMenu("3", "Reportes", new String[]{"Generar Boletines"});

        JButton btnSalir = new JButton("⏻");
        btnSalir.setToolTipText("Salir");
        btnSalir.setFocusable(false);
        btnSalir.setMaximumSize(new Dimension(50, 50));
        btnSalir.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnSalir.setBackground(new Color(60, 63, 65));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setBorderPainted(false);
        btnSalir.addActionListener(e -> System.exit(0));

        barraIzquierda.add(btn1);
        barraIzquierda.add(Box.createRigidArea(new Dimension(0, 15)));
        barraIzquierda.add(btn2);
        barraIzquierda.add(Box.createRigidArea(new Dimension(0, 15)));
        barraIzquierda.add(btn3);
        barraIzquierda.add(Box.createVerticalGlue());
        barraIzquierda.add(btnSalir);

        add(barraIzquierda, BorderLayout.WEST);

        // Panel central con mensaje de bienvenida
        JPanel panelCentral = new JPanel(new BorderLayout());
        panelCentral.setBackground(Color.WHITE);

        JLabel label = new JLabel("   Bienvenido, " + usuario.getNombre() + " (" + usuario.getRol() + ")");
        label.setFont(new Font("Arial", Font.PLAIN, 14));
        label.setForeground(new Color(50, 50, 50));

        JPanel contenedorLabel = new JPanel(new BorderLayout());
        contenedorLabel.setOpaque(false);
        contenedorLabel.setPreferredSize(new Dimension(getWidth(), 40));
        contenedorLabel.add(label, BorderLayout.WEST);

        panelCentral.add(contenedorLabel, BorderLayout.NORTH);
        add(panelCentral, BorderLayout.CENTER);
    }

    private JButton crearBotonMenu(String texto, String tooltip, String[] opciones) {
        JButton boton = new JButton(texto);
        boton.setToolTipText(tooltip);
        boton.setFocusable(false);
        boton.setMaximumSize(new Dimension(50, 50));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        boton.setBackground(new Color(60, 63, 65));
        boton.setForeground(Color.WHITE);
        boton.setBorderPainted(false);

        JPopupMenu popup = new JPopupMenu();
        for (String opcion : opciones) {
            JMenuItem item = new JMenuItem(opcion);

            // Acción personalizada
            item.addActionListener(e -> {
                switch (opcion) {
                    case "Crear Estudiante":
                        new CrearEstudianteFrame().setVisible(true);
                        break;
                    case "Estudiantes":
                        new ListadoEstudiantesFrame().setVisible(true);
                        break;
                    default:
                        JOptionPane.showMessageDialog(this, "Elegiste: " + opcion);
                }
            });

            popup.add(item);
        }

        boton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                popup.show(boton, boton.getWidth(), 0);
            }
        });

        return boton;
    }
}
