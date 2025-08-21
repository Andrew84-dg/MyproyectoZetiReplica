package com.zeti.vista;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import com.zeti.modelo.Estudiante;
import com.zeti.modelo.EstudianteDAO;

import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import java.util.Date;
import java.util.Calendar;


public class CrearEstudianteFrame extends JFrame {
	
	private boolean modoEdicion = false;
    private String documentoOriginal;

    private JPanel panelDatosGenerales;
    private JPanel panelDatosAcudiente;
    private JPanel panelReferencias;
    private JPanel panelDatosSalud;
 // JTextFields
    private JTextField txtApellido1;
    private JTextField txtApellido2;
    private JTextField txtNombre1;
    private JTextField txtNombre2;
    private JTextField txtFechaNacimiento;
    private JTextField txtNumeroDocumento;
    
    private JTextField txtPaisExpedicion;
    private JTextField txtDptoExpedicion;
    private JTextField txtMunicipioExpedicion;
    private JTextField txtNacionalidad;
    private JTextField txtDptoNacimiento;
    private JTextField txtMunicipioNacimiento;
    private JTextField txtDireccion;
    private JTextField txtDptoResidencia;
    private JTextField txtMunicipioResidencia;
    private JTextField txtBarrio;
    private JTextField txtCorreo;
    private JTextField txtCelular;
    private JTextField txtFijo;
    private JTextField txtAcudienteNombre;
    private JTextField txtAcudienteFechaNacimiento;
    private JTextField txtAcudienteDireccion;
    private JTextField txtAcudienteCorreo;
    private JTextField txtAcudienteCelular;
    private JTextField txtAcudienteFijo;
    private JTextField txtRef1Nombre;
    private JTextField txtRef1Telefono;
    private JTextField txtRef2Nombre;
    private JTextField txtRef2Telefono;
    private JTextField txtRef3Nombre;
    private JTextField txtRef3Telefono;

    // JComboBoxes
    private JComboBox<String> comboTipoDocumento;
    private JComboBox<String> comboEstrato;
    private JComboBox<String> comboGenero;
    private JComboBox<String> comboTipoSangre;
    private JComboBox<String> comboEps;
    private JComboBox<String> comboAcudienteParentesco;
    private JComboBox<String> comboAcudienteTipoDoc;
    private JComboBox<String> comboRef1Parentesco;
    private JComboBox<String> comboRef2Parentesco;
    private JComboBox<String> comboRef3Parentesco;
    private JButton btnGuardar;
    
    private void habilitarCampos(boolean habilitar) {
        txtApellido1.setEnabled(habilitar);
        txtApellido2.setEnabled(habilitar);
        txtNombre1.setEnabled(habilitar);
        txtNombre2.setEnabled(habilitar);
        txtFechaNacimiento.setEnabled(habilitar);
    }
    
    
    
    private JPanel campoTextoConEtiqueta(String etiqueta, JTextField campo) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(campo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel campoComboConEtiqueta(String etiqueta, JComboBox<String> combo) {
        JPanel panel = new JPanel(new BorderLayout());
        JLabel lbl = new JLabel(etiqueta);
        lbl.setFont(new Font("Arial", Font.PLAIN, 12));
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(combo, BorderLayout.CENTER);
        return panel;
    }

    private JPanel filaDosCampos(JComponent campo1, JComponent campo2) {
        JPanel fila = new JPanel(new GridLayout(1, 2, 20, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campo1);
        fila.add(campo2);
        return fila;
    }

    private JPanel filaTresCampos(JComponent campo1, JComponent campo2, JComponent campo3) {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campo1);
        fila.add(campo2);
        fila.add(campo3);
        return fila;
    }


    private String convertirFecha(String fechaTexto) {
        try {
            SimpleDateFormat formatoEntrada = new SimpleDateFormat("dd/MM/yyyy");
            formatoEntrada.setLenient(false); // evita fechas inválidas como 32/01/2023
            SimpleDateFormat formatoSalida = new SimpleDateFormat("yyyy-MM-dd");
            Date fecha = formatoEntrada.parse(fechaTexto);
            return formatoSalida.format(fecha);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this,
                "La fecha ingresada no es válida. Usa el formato DD/MM/AAAA.",
                "Error de fecha",
                JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }


    
    private JPanel crearSeccionColapsableDatosGenerales() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 🔹 Barra superior
        JPanel barraDatos = new JPanel(new BorderLayout());
        barraDatos.setBackground(new Color(76, 175, 80));
        barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel lblDatos = new JLabel("  Datos Generales");
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        barraDatos.add(lblDatos, BorderLayout.WEST);

        JButton btnToggle = new JButton("▼");
        btnToggle.setFocusPainted(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setForeground(Color.WHITE);
        barraDatos.add(btnToggle, BorderLayout.EAST);

        container.add(barraDatos);
        
        

        // 🔹 Panel de contenido
        panelDatosGenerales = new JPanel();
        panelDatosGenerales.setLayout(new BoxLayout(panelDatosGenerales, BoxLayout.Y_AXIS));
        panelDatosGenerales.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelDatosGenerales.setVisible(false);

        // 🔹 Inicializar campos
        txtPaisExpedicion = new JTextField();
        txtDptoExpedicion = new JTextField();
        txtMunicipioExpedicion = new JTextField();
        txtNacionalidad = new JTextField();
        txtDptoNacimiento = new JTextField();
        txtMunicipioNacimiento = new JTextField();
        txtDireccion = new JTextField();
        txtDptoResidencia = new JTextField();
        txtMunicipioResidencia = new JTextField();
        txtBarrio = new JTextField();
        comboEstrato = new JComboBox<>(new String[]{"", "1", "2", "3", "4", "5", "6"});
        txtCorreo = new JTextField();
        txtCelular = new JTextField();
        txtFijo = new JTextField();
        comboGenero = new JComboBox<>(new String[]{"", "Masculino", "Femenino", "Otro"});
        comboTipoSangre = new JComboBox<>(new String[]{"", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});

        // 🔹 Agregar filas
        panelDatosGenerales.add(filaTresCampos(
            campoTextoConEtiqueta("País de Expedición", txtPaisExpedicion),
            campoTextoConEtiqueta("Departamento de Expedición", txtDptoExpedicion),
            campoTextoConEtiqueta("Municipio de Expedición", txtMunicipioExpedicion)
        ));

        panelDatosGenerales.add(filaTresCampos(
            campoTextoConEtiqueta("Nacionalidad", txtNacionalidad),
            campoTextoConEtiqueta("Departamento de Nacimiento", txtDptoNacimiento),
            campoTextoConEtiqueta("Municipio de Nacimiento", txtMunicipioNacimiento)
        ));

        panelDatosGenerales.add(filaTresCampos(
            campoTextoConEtiqueta("Dirección de Residencia", txtDireccion),
            campoTextoConEtiqueta("Departamento de Residencia", txtDptoResidencia),
            campoTextoConEtiqueta("Municipio de Residencia", txtMunicipioResidencia)
        ));

        panelDatosGenerales.add(filaDosCampos(
            campoTextoConEtiqueta("Barrio de Residencia", txtBarrio),
            campoComboConEtiqueta("Estrato", comboEstrato)
        ));

        panelDatosGenerales.add(filaTresCampos(
            campoTextoConEtiqueta("Correo Electrónico Personal", txtCorreo),
            campoTextoConEtiqueta("Teléfono Celular", txtCelular),
            campoTextoConEtiqueta("Teléfono Fijo", txtFijo)
        ));

        panelDatosGenerales.add(filaDosCampos(
            campoComboConEtiqueta("Género", comboGenero),
            campoComboConEtiqueta("Tipo Sanguíneo", comboTipoSangre)
        ));

        container.add(panelDatosGenerales);

        // 🔹 Acción de colapsar/expandir
        btnToggle.addActionListener(e -> {
            boolean visible = panelDatosGenerales.isVisible();
            panelDatosGenerales.setVisible(!visible);
            btnToggle.setText(visible ? "▼" : "▲");
            revalidate();
        });

        return container;
    }


    private JPanel crearSeccionColapsableDatosAcudiente() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 🔹 Barra superior
        JPanel barraDatos = new JPanel(new BorderLayout());
        barraDatos.setBackground(new Color(76, 175, 80));
        barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel lblDatos = new JLabel("  Datos del Acudiente");
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        barraDatos.add(lblDatos, BorderLayout.WEST);

        JButton btnToggle = new JButton("▼");
        btnToggle.setFocusPainted(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setForeground(Color.WHITE);
        barraDatos.add(btnToggle, BorderLayout.EAST);

        container.add(barraDatos);

        // 🔹 Panel de contenido
        panelDatosAcudiente = new JPanel();
        panelDatosAcudiente.setLayout(new BoxLayout(panelDatosAcudiente, BoxLayout.Y_AXIS));
        panelDatosAcudiente.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelDatosAcudiente.setVisible(false);

        // 🔹 Inicializar campos
        txtAcudienteNombre = new JTextField();
        comboAcudienteParentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Abuelo", "Abuela", "Tío", "Tía", "Hermano", "Hermana", "Otro"});
        txtAcudienteFechaNacimiento = new JTextField();
        comboAcudienteTipoDoc = new JComboBox<>(new String[]{"", "C.C", "T.I", "C.E", "PAS", "Otro"});
        txtAcudienteDireccion = new JTextField();
        txtAcudienteCorreo = new JTextField();
        txtAcudienteCelular = new JTextField();
        txtAcudienteFijo = new JTextField();

        // 🔹 Agregar filas usando métodos reutilizables
        panelDatosAcudiente.add(filaDosCampos(
            campoTextoConEtiqueta("Nombre y Apellidos", txtAcudienteNombre),
            campoComboConEtiqueta("Parentesco", comboAcudienteParentesco)
        ));

        panelDatosAcudiente.add(filaTresCampos(
            campoTextoConEtiqueta("Fecha de Nacimiento", txtAcudienteFechaNacimiento),
            campoComboConEtiqueta("Tipo de Documento", comboAcudienteTipoDoc),
            campoTextoConEtiqueta("Dirección", txtAcudienteDireccion)
        ));

        panelDatosAcudiente.add(filaTresCampos(
            campoTextoConEtiqueta("Correo Electrónico", txtAcudienteCorreo),
            campoTextoConEtiqueta("Teléfono Celular", txtAcudienteCelular),
            campoTextoConEtiqueta("Teléfono Fijo", txtAcudienteFijo)
        ));

        container.add(panelDatosAcudiente);

        // 🔹 Acción de colapsar/expandir
        btnToggle.addActionListener(e -> {
            boolean visible = panelDatosAcudiente.isVisible();
            panelDatosAcudiente.setVisible(!visible);
            btnToggle.setText(visible ? "▼" : "▲");
            revalidate();
        });

        return container;
    }


    private JPanel crearSeccionColapsableReferencias() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 🔹 Barra superior
        JPanel barraDatos = new JPanel(new BorderLayout());
        barraDatos.setBackground(new Color(76, 175, 80));
        barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel lblDatos = new JLabel("  Referencias Personales y Familiares");
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        barraDatos.add(lblDatos, BorderLayout.WEST);

        JButton btnToggle = new JButton("▼");
        btnToggle.setFocusPainted(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setForeground(Color.WHITE);
        barraDatos.add(btnToggle, BorderLayout.EAST);

        container.add(barraDatos);

        // 🔹 Panel de contenido
        panelReferencias = new JPanel();
        panelReferencias.setLayout(new BoxLayout(panelReferencias, BoxLayout.Y_AXIS));
        panelReferencias.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelReferencias.setVisible(false);

        // 🔹 Inicializar campos
        txtRef1Nombre = new JTextField();
        txtRef1Telefono = new JTextField();
        comboRef1Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        txtRef2Nombre = new JTextField();
        txtRef2Telefono = new JTextField();
        comboRef2Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        txtRef3Nombre = new JTextField();
        txtRef3Telefono = new JTextField();
        comboRef3Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        // 🔹 Agregar filas
        panelReferencias.add(filaTresCampos(
            campoTextoConEtiqueta("Nombre Ref. 1", txtRef1Nombre),
            campoTextoConEtiqueta("Teléfono Ref. 1", txtRef1Telefono),
            campoComboConEtiqueta("Parentesco Ref. 1", comboRef1Parentesco)
        ));

        panelReferencias.add(Box.createRigidArea(new Dimension(0, 10)));

        panelReferencias.add(filaTresCampos(
            campoTextoConEtiqueta("Nombre Ref. 2", txtRef2Nombre),
            campoTextoConEtiqueta("Teléfono Ref. 2", txtRef2Telefono),
            campoComboConEtiqueta("Parentesco Ref. 2", comboRef2Parentesco)
        ));

        panelReferencias.add(Box.createRigidArea(new Dimension(0, 10)));

        panelReferencias.add(filaTresCampos(
            campoTextoConEtiqueta("Nombre Ref. 3", txtRef3Nombre),
            campoTextoConEtiqueta("Teléfono Ref. 3", txtRef3Telefono),
            campoComboConEtiqueta("Parentesco Ref. 3", comboRef3Parentesco)
        ));

        container.add(panelReferencias);

        // 🔹 Acción de colapsar/expandir
        btnToggle.addActionListener(e -> {
            boolean visible = panelReferencias.isVisible();
            panelReferencias.setVisible(!visible);
            btnToggle.setText(visible ? "▼" : "▲");
            revalidate();
        });

        return container;
    }


    private JPanel crearSeccionColapsableDatosSalud() {
        JPanel container = new JPanel();
        container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        container.setAlignmentX(Component.LEFT_ALIGNMENT);

        // 🔹 Barra superior
        JPanel barraDatos = new JPanel(new BorderLayout());
        barraDatos.setBackground(new Color(76, 175, 80));
        barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        JLabel lblDatos = new JLabel("  Datos de Salud");
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        barraDatos.add(lblDatos, BorderLayout.WEST);

        JButton btnToggle = new JButton("▼");
        btnToggle.setFocusPainted(false);
        btnToggle.setContentAreaFilled(false);
        btnToggle.setBorderPainted(false);
        btnToggle.setForeground(Color.WHITE);
        barraDatos.add(btnToggle, BorderLayout.EAST);

        container.add(barraDatos);

        // 🔹 Panel de contenido
        panelDatosSalud = new JPanel();
        panelDatosSalud.setLayout(new BoxLayout(panelDatosSalud, BoxLayout.Y_AXIS));
        panelDatosSalud.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelDatosSalud.setVisible(false);

        // 🔹 Inicializar campos
        comboGenero = new JComboBox<>(new String[]{"", "Masculino", "Femenino", "Otro"});
        comboTipoSangre = new JComboBox<>(new String[]{"", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        comboEps = new JComboBox<>(new String[]{
            "", "Nueva EPS", "EPS Sura", "Sanitas", "Coosalud", "Salud Total", "Famisanar",
            "Compensar", "Cafesalud", "Medimás", "Aliansalud", "Emssanar", "Comfenalco",
            "Ecoopsos", "Mutual SER", "Capresoca", "Savia Salud", "SOS", "Comfandi", "Otra"
        });

        // 🔹 Agregar filas
        panelDatosSalud.add(filaTresCampos(
            campoComboConEtiqueta("Género", comboGenero),
            campoComboConEtiqueta("Tipo de Sangre", comboTipoSangre),
            campoComboConEtiqueta("EPS", comboEps)
        ));

        container.add(panelDatosSalud);

        // 🔹 Acción de colapsar/expandir
        btnToggle.addActionListener(e -> {
            boolean visible = panelDatosSalud.isVisible();
            panelDatosSalud.setVisible(!visible);
            btnToggle.setText(visible ? "▼" : "▲");
            revalidate();
        });

        return container;
    }



    public CrearEstudianteFrame() {
    	
    	btnGuardar = new JButton();
    	
        setTitle("Crear Estudiante");
        setSize(900, 900);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Encabezado superior
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(76, 175, 80));
        panelSuperior.setPreferredSize(new Dimension(getWidth(), 50));

        JLabel titulo = new JLabel("  Crear Estudiante");
        titulo.setFont(new Font("Arial", Font.BOLD, 16));
        titulo.setForeground(Color.WHITE);
        panelSuperior.add(titulo, BorderLayout.WEST);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setFocusPainted(false);
        btnGuardar.setBackground(Color.WHITE);
        btnGuardar.setForeground(new Color(76, 175, 80));
        panelSuperior.add(btnGuardar, BorderLayout.EAST);

        add(panelSuperior, BorderLayout.NORTH);

        // Contenido principal
        JPanel contenido = new JPanel();
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        
        // Sección Identificación
        contenido.add(filaApellidos());
        contenido.add(filaNombres());
        contenido.add(filaIdentificacion());
 
        // Sección Datos Generales (colapsable)
        contenido.add(Box.createRigidArea(new Dimension(0, 20)));
        contenido.add(crearSeccionColapsableDatosGenerales());

        // Sección Datos del Acudiente (colapsable)
        contenido.add(Box.createRigidArea(new Dimension(0, 20)));
        contenido.add(crearSeccionColapsableDatosAcudiente());



        // Sección Referencias Personales y Familiares (colapsable)
        contenido.add(Box.createRigidArea(new Dimension(0, 20)));
        contenido.add(crearSeccionColapsableReferencias());


        // Sección Datos Salud (colapsable)
        contenido.add(Box.createRigidArea(new Dimension(0, 20)));
        contenido.add(crearSeccionColapsableDatosSalud());


        // Scroll pane
        JScrollPane scroll = new JScrollPane(contenido);
        scroll.setBorder(null);
        add(scroll, BorderLayout.CENTER);

        btnGuardar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                guardarEstudiante();
            }

            private void guardarEstudiante() {
                Estudiante estudiante = new Estudiante();

                estudiante.setApellido1(txtApellido1.getText());
                estudiante.setApellido2(txtApellido2.getText());
                estudiante.setNombre1(txtNombre1.getText());
                estudiante.setNombre2(txtNombre2.getText());
                String fechaEstudiante = convertirFecha(txtFechaNacimiento.getText());
                if (fechaEstudiante == null) return;
                estudiante.setFechaNacimiento(fechaEstudiante);
                estudiante.setNumeroDocumento(txtNumeroDocumento.getText());
                estudiante.setPaisExpedicion(txtPaisExpedicion.getText());
                estudiante.setDptoExpedicion(txtDptoExpedicion.getText());
                estudiante.setMunicipioExpedicion(txtMunicipioExpedicion.getText());
                estudiante.setNacionalidad(txtNacionalidad.getText());
                estudiante.setDptoNacimiento(txtDptoNacimiento.getText());
                estudiante.setMunicipioNacimiento(txtMunicipioNacimiento.getText());
                estudiante.setDireccion(txtDireccion.getText());
                estudiante.setDptoResidencia(txtDptoResidencia.getText());
                estudiante.setMunicipioResidencia(txtMunicipioResidencia.getText());
                estudiante.setBarrio(txtBarrio.getText());
                estudiante.setCorreo(txtCorreo.getText());
                estudiante.setCelular(txtCelular.getText());
                estudiante.setFijo(txtFijo.getText());
                estudiante.setAcudienteNombre(txtAcudienteNombre.getText());
                String fechaAcudiente = convertirFecha(txtAcudienteFechaNacimiento.getText());
                if (fechaAcudiente == null) return;
                estudiante.setAcudienteFechaNacimiento(fechaAcudiente);
                estudiante.setAcudienteDireccion(txtAcudienteDireccion.getText());
                estudiante.setAcudienteCorreo(txtAcudienteCorreo.getText());
                estudiante.setAcudienteCelular(txtAcudienteCelular.getText());
                estudiante.setAcudienteFijo(txtAcudienteFijo.getText());
                estudiante.setRef1Nombre(txtRef1Nombre.getText());
                estudiante.setRef1Telefono(txtRef1Telefono.getText());
                estudiante.setRef2Nombre(txtRef2Nombre.getText());
                estudiante.setRef2Telefono(txtRef2Telefono.getText());
                estudiante.setRef3Nombre(txtRef3Nombre.getText());
                estudiante.setRef3Telefono(txtRef3Telefono.getText());

                estudiante.setTipoDocumento(comboTipoDocumento.getSelectedItem() != null ? comboTipoDocumento.getSelectedItem().toString() : "");
                estudiante.setEstrato(comboEstrato.getSelectedItem() != null ? comboEstrato.getSelectedItem().toString() : "");
                estudiante.setGenero(comboGenero.getSelectedItem() != null ? comboGenero.getSelectedItem().toString() : "");
                estudiante.setTipoSangre(comboTipoSangre.getSelectedItem() != null ? comboTipoSangre.getSelectedItem().toString() : "");
                estudiante.setEps(comboEps.getSelectedItem() != null ? comboEps.getSelectedItem().toString() : "");
                estudiante.setAcudienteParentesco(comboAcudienteParentesco.getSelectedItem() != null ? comboAcudienteParentesco.getSelectedItem().toString() : "");
                estudiante.setAcudienteTipoDoc(comboAcudienteTipoDoc.getSelectedItem() != null ? comboAcudienteTipoDoc.getSelectedItem().toString() : "");
                estudiante.setRef1Parentesco(comboRef1Parentesco.getSelectedItem() != null ? comboRef1Parentesco.getSelectedItem().toString() : "");
                estudiante.setRef2Parentesco(comboRef2Parentesco.getSelectedItem() != null ? comboRef2Parentesco.getSelectedItem().toString() : "");
                estudiante.setRef3Parentesco(comboRef3Parentesco.getSelectedItem() != null ? comboRef3Parentesco.getSelectedItem().toString() : "");

                boolean exito = EstudianteDAO.guardarEstudiante(estudiante);
                if (exito) {
                    JOptionPane.showMessageDialog(CrearEstudianteFrame.this, "Estudiante guardado exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(CrearEstudianteFrame.this, "Error al guardar el estudiante.");
                }

            }


        });
        habilitarCampos(false);

    }
    public CrearEstudianteFrame(Estudiante estudiante) {
        this(); // Llama al constructor por defecto primero
        
        txtNumeroDocumento.setEnabled(true); 
        this.modoEdicion = true;
        this.documentoOriginal = estudiante.getNumeroDocumento();
        
        // --- DATOS BÁSICOS ---
        txtApellido1.setText(estudiante.getApellido1());
        txtApellido2.setText(estudiante.getApellido2());
        txtNombre1.setText(estudiante.getNombre1());
        txtNombre2.setText(estudiante.getNombre2());
        txtFechaNacimiento.setText(estudiante.getFechaNacimiento());
        txtNumeroDocumento.setText(estudiante.getNumeroDocumento());
        
        // --- DOCUMENTACIÓN ---
        seleccionarEnCombo(comboTipoDocumento, estudiante.getTipoDocumento());
        txtPaisExpedicion.setText(estudiante.getPaisExpedicion());
        txtDptoExpedicion.setText(estudiante.getDptoExpedicion());
        txtMunicipioExpedicion.setText(estudiante.getMunicipioExpedicion());
        
        // --- DATOS DE SALUD ---
        seleccionarEnCombo(comboGenero, estudiante.getGenero());
        seleccionarEnCombo(comboTipoSangre, estudiante.getTipoSangre());
        seleccionarEnCombo(comboEps, estudiante.getEps());
        
        // --- DATOS DE CONTACTO ---
        txtDireccion.setText(estudiante.getDireccion());
        txtDptoResidencia.setText(estudiante.getDptoResidencia());
        txtMunicipioResidencia.setText(estudiante.getMunicipioResidencia());
        txtBarrio.setText(estudiante.getBarrio());
        txtCorreo.setText(estudiante.getCorreo());
        txtCelular.setText(estudiante.getCelular());
        txtFijo.setText(estudiante.getFijo());
        
        // --- ACUDIENTE ---
        txtAcudienteNombre.setText(estudiante.getAcudienteNombre());
        seleccionarEnCombo(comboAcudienteParentesco, estudiante.getAcudienteParentesco());
        txtAcudienteFechaNacimiento.setText(estudiante.getAcudienteFechaNacimiento());
        seleccionarEnCombo(comboAcudienteTipoDoc, estudiante.getAcudienteTipoDoc());
        txtAcudienteDireccion.setText(estudiante.getAcudienteDireccion());
        txtAcudienteCorreo.setText(estudiante.getAcudienteCorreo());
        txtAcudienteCelular.setText(estudiante.getAcudienteCelular());
        txtAcudienteFijo.setText(estudiante.getAcudienteFijo());
        
        // --- REFERENCIAS ---
        txtRef1Nombre.setText(estudiante.getRef1Nombre());
        txtRef1Telefono.setText(estudiante.getRef1Telefono());
        seleccionarEnCombo(comboRef1Parentesco, estudiante.getRef1Parentesco());
        
        txtRef2Nombre.setText(estudiante.getRef2Nombre());
        txtRef2Telefono.setText(estudiante.getRef2Telefono());
        seleccionarEnCombo(comboRef2Parentesco, estudiante.getRef2Parentesco());
        
        txtRef3Nombre.setText(estudiante.getRef3Nombre());
        txtRef3Telefono.setText(estudiante.getRef3Telefono());
        seleccionarEnCombo(comboRef3Parentesco, estudiante.getRef3Parentesco());
        
        // --- CONFIGURACIÓN DE EDICIÓN ---
        setTitle("Editar Estudiante - " + estudiante.getNumeroDocumento());
        btnGuardar.setText("Actualizar");
        txtNumeroDocumento.setEnabled(false); // Bloquea el campo de documento
        
        btnGuardar.setText("Actualizar");
        
     // En el constructor de CrearEstudianteFrame cuando es modo edición
        if (btnGuardar.getActionListeners().length > 0) {
            btnGuardar.removeActionListener(btnGuardar.getActionListeners()[0]);
        }
        btnGuardar.addActionListener(e -> actualizarEstudiante());
        btnGuardar.addActionListener(e -> actualizarEstudiante());
    }
    
    
    private void actualizarEstudiante() {
        // Validar datos antes de actualizar
        if (!validarDatos()) {
            return;
        }

        // Crear el objeto estudiante con los datos actualizados
        Estudiante estudiante = obtenerDatosFormulario();
        
        try {
            boolean exito = EstudianteDAO.actualizarEstudiante(estudiante);
            if (exito) {
                JOptionPane.showMessageDialog(this, 
                    "Estudiante actualizado exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, 
                    "No se pudo actualizar el estudiante", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, 
                "Error al actualizar: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private Estudiante obtenerDatosFormulario() {
        Estudiante estudiante = new Estudiante();
        
        // Datos básicos
        estudiante.setNumeroDocumento(txtNumeroDocumento.getText());
        estudiante.setApellido1(txtApellido1.getText());
        estudiante.setApellido2(txtApellido2.getText());
        estudiante.setNombre1(txtNombre1.getText());
        estudiante.setNombre2(txtNombre2.getText());
        estudiante.setFechaNacimiento(convertirFechaFormularioaBD(txtFechaNacimiento.getText()));
        estudiante.setTipoDocumento(comboTipoDocumento.getSelectedItem().toString());
        
        // Documentación
        estudiante.setPaisExpedicion(txtPaisExpedicion.getText());
        estudiante.setDptoExpedicion(txtDptoExpedicion.getText());
        estudiante.setMunicipioExpedicion(txtMunicipioExpedicion.getText());
        
        // Datos de salud
        estudiante.setGenero(comboGenero.getSelectedItem().toString());
        estudiante.setTipoSangre(comboTipoSangre.getSelectedItem().toString());
        estudiante.setEps(comboEps.getSelectedItem().toString());
        
        // Datos de contacto
        estudiante.setDireccion(txtDireccion.getText());
        estudiante.setDptoResidencia(txtDptoResidencia.getText());
        estudiante.setMunicipioResidencia(txtMunicipioResidencia.getText());
        estudiante.setBarrio(txtBarrio.getText());
        estudiante.setCorreo(txtCorreo.getText());
        estudiante.setCelular(txtCelular.getText());
        estudiante.setFijo(txtFijo.getText());
        
        // Acudiente
        estudiante.setAcudienteNombre(txtAcudienteNombre.getText());
        estudiante.setAcudienteParentesco(comboAcudienteParentesco.getSelectedItem().toString());
        estudiante.setAcudienteFechaNacimiento(convertirFechaFormularioaBD(txtAcudienteFechaNacimiento.getText()));
        estudiante.setAcudienteTipoDoc(comboAcudienteTipoDoc.getSelectedItem().toString());
        estudiante.setAcudienteDireccion(txtAcudienteDireccion.getText());
        estudiante.setAcudienteCorreo(txtAcudienteCorreo.getText());
        estudiante.setAcudienteCelular(txtAcudienteCelular.getText());
        estudiante.setAcudienteFijo(txtAcudienteFijo.getText());
        
        // Referencias
        estudiante.setRef1Nombre(txtRef1Nombre.getText());
        estudiante.setRef1Telefono(txtRef1Telefono.getText());
        estudiante.setRef1Parentesco(comboRef1Parentesco.getSelectedItem().toString());
        
        estudiante.setRef2Nombre(txtRef2Nombre.getText());
        estudiante.setRef2Telefono(txtRef2Telefono.getText());
        estudiante.setRef2Parentesco(comboRef2Parentesco.getSelectedItem().toString());
        
        estudiante.setRef3Nombre(txtRef3Nombre.getText());
        estudiante.setRef3Telefono(txtRef3Telefono.getText());
        estudiante.setRef3Parentesco(comboRef3Parentesco.getSelectedItem().toString());
        
        estudiante.setAcudienteFechaNacimiento(convertirFechaFormularioaBD(txtAcudienteFechaNacimiento.getText()));
        
        return estudiante;
    }

    private boolean validarDatos() {
        // Validación básica - puedes expandir según necesites
        if (txtNombre1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El primer nombre es obligatorio", 
                "Validación", 
                JOptionPane.WARNING_MESSAGE);
            txtNombre1.requestFocus();
            return false;
        }
        
        if (txtApellido1.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El primer apellido es obligatorio", 
                "Validación", 
                JOptionPane.WARNING_MESSAGE);
            txtApellido1.requestFocus();
            return false;
        }
        
        if (txtNumeroDocumento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "El número de documento es obligatorio", 
                "Validación", 
                JOptionPane.WARNING_MESSAGE);
            txtNumeroDocumento.requestFocus();
            return false;
        }
        
        // --- VALIDACIÓN DE FECHAS (PASO 5) ---
        
        // Validar formato de fecha de nacimiento (no puede estar vacía)
        if (txtFechaNacimiento.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "La fecha de nacimiento es obligatoria", 
                "Validación", 
                JOptionPane.WARNING_MESSAGE);
            txtFechaNacimiento.requestFocus();
            return false;
        }
        
        if (!validarFormatoFecha(txtFechaNacimiento.getText())) {
            JOptionPane.showMessageDialog(this, 
                "Formato de fecha de nacimiento inválido. Use DD/MM/AAAA", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            txtFechaNacimiento.requestFocus();
            return false;
        }
        
        // Validar formato de fecha del acudiente (si no está vacía)
        if (!txtAcudienteFechaNacimiento.getText().trim().isEmpty() && 
            !validarFormatoFecha(txtAcudienteFechaNacimiento.getText())) {
            JOptionPane.showMessageDialog(this, 
                "Formato de fecha del acudiente inválido. Use DD/MM/AAAA", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            txtAcudienteFechaNacimiento.requestFocus();
            return false;
        }
        
        // Validar que la fecha de nacimiento sea lógica (no futura)
        if (!validarFechaLogica(txtFechaNacimiento.getText())) {
            JOptionPane.showMessageDialog(this, 
                "La fecha de nacimiento no puede ser futura", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            txtFechaNacimiento.requestFocus();
            return false;
        }
        
        // --- FIN VALIDACIÓN DE FECHAS ---
        
        if (!modoEdicion) { // Solo validar duplicados si es nuevo estudiante
            if (EstudianteDAO.existeEstudiante(txtNumeroDocumento.getText())) {
                JOptionPane.showMessageDialog(this, 
                    "El número de documento ya está registrado", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
                txtNumeroDocumento.requestFocus();
                return false;
            }
        }
        
        return true;
    }
    
    



	/**
 * Valida que una cadena tenga el formato correcto de fecha DD/MM/YYYY
 */
private boolean validarFormatoFecha(String fecha) {
    if (fecha == null || fecha.trim().isEmpty()) {
        return true; // Fecha vacía es válida (para campos opcionales)
    }
    
    try {
        // Usar SimpleDateFormat con validación estricta
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false); // Esto hace que la validación sea estricta
        
        // Intentar parsear la fecha
        sdf.parse(fecha.trim());
        return true;
    } catch (Exception e) {
        return false;
    }
}

/**
 * Valida que la fecha sea lógica (no futura y dentro de rangos razonables)
 */
private boolean validarFechaLogica(String fecha) {
    if (fecha == null || fecha.trim().isEmpty()) {
        return true;
    }
    
    try {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        sdf.setLenient(false);
        Date fechaIngresada = sdf.parse(fecha.trim());
        Date fechaActual = new Date();
        
        // La fecha no puede ser futura
        if (fechaIngresada.after(fechaActual)) {
            return false;
        }
        
        // Validar que no sea demasiado antigua (ej: más de 100 años)
        Calendar cal = Calendar.getInstance();
        cal.setTime(fechaActual);
        cal.add(Calendar.YEAR, -100); // Restar 100 años
        Date fechaMinima = cal.getTime();
        
        if (fechaIngresada.before(fechaMinima)) {
            return false;
        }
        
        return true;
    } catch (Exception e) {
        return false;
    }
}

/**
 * Valida edad mínima (ej: mínimo 3 años para estudiantes)
 */
private boolean validarEdadMinima(String fechaNacimiento, int edadMinima) {
    try {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Date fechaNac = sdf.parse(fechaNacimiento.trim());
        Date fechaActual = new Date();
        
        Calendar calNac = Calendar.getInstance();
        calNac.setTime(fechaNac);
        Calendar calActual = Calendar.getInstance();
        calActual.setTime(fechaActual);
        
        int edad = calActual.get(Calendar.YEAR) - calNac.get(Calendar.YEAR);
        
        // Ajustar si aún no ha pasado el cumpleaños este año
        if (calActual.get(Calendar.DAY_OF_YEAR) < calNac.get(Calendar.DAY_OF_YEAR)) {
            edad--;
        }
        
        return edad >= edadMinima;
    } catch (Exception e) {
        return false;
    }
}



	private void seleccionarEnCombo(JComboBox<String> combo, String valor) {
        if (valor == null || valor.isEmpty()) {
            combo.setSelectedIndex(0); // Selecciona el primer item (vacío)
            return;
        }
        
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).equalsIgnoreCase(valor)) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        
        // Si no encuentra el valor, selecciona el primero
        combo.setSelectedIndex(0);
    }

	private String convertirFechaBDaFormulario(String fechaBD) {
	    try {
	        SimpleDateFormat formatoBD = new SimpleDateFormat("yyyy-MM-dd");
	        SimpleDateFormat formatoForm = new SimpleDateFormat("dd/MM/yyyy");
	        return formatoForm.format(formatoBD.parse(fechaBD));
	    } catch (Exception e) {
	        return fechaBD; // Si hay error, devuelve la fecha original
	    }
	}

	private String convertirFechaBDaFormulario1(String fechaBD) {
	    if (fechaBD == null || fechaBD.trim().isEmpty()) {
	        return "";
	    }
	    
	    try {
	        // La BD devuelve YYYY-MM-DD, el formulario espera DD/MM/YYYY
	        SimpleDateFormat formatoBD = new SimpleDateFormat("yyyy-MM-dd");
	        SimpleDateFormat formatoForm = new SimpleDateFormat("dd/MM/yyyy");
	        
	        Date fecha = formatoBD.parse(fechaBD.trim());
	        return formatoForm.format(fecha);
	    } catch (Exception e) {
	        System.err.println("Error convirtiendo fecha BD a formulario: " + fechaBD);
	        return fechaBD; // Devuelve la fecha original si hay error
	    }
	}

	private String convertirFechaFormularioaBD(String fechaForm) {
	    if (fechaForm == null || fechaForm.trim().isEmpty()) {
	        return null; // o cadena vacía según lo que espere tu BD
	    }
	    
	    try {
	        // El formulario tiene DD/MM/YYYY, la BD espera YYYY-MM-DD
	        SimpleDateFormat formatoForm = new SimpleDateFormat("dd/MM/yyyy");
	        SimpleDateFormat formatoBD = new SimpleDateFormat("yyyy-MM-dd");
	        
	        Date fecha = formatoForm.parse(fechaForm.trim());
	        return formatoBD.format(fecha);
	    } catch (Exception e) {
	        System.err.println("Error convirtiendo fecha formulario a BD: " + fechaForm);
	        return fechaForm; // Devuelve la fecha original si hay error
	    }
	}
	
	// Método para sección título
    private JPanel seccionTitulo(String texto) {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JLabel label = new JLabel(texto);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(label);
        panel.setAlignmentX(Component.LEFT_ALIGNMENT);
        return panel;
    }

    // Fila con 2 campos de texto
    private JPanel filaDosCampos(String label1, String label2) {
        JPanel fila = new JPanel(new GridLayout(1, 2, 20, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campoTexto(label1));
        fila.add(campoTexto(label2));
        return fila;
    }

    // Fila con 3 campos, donde el segundo puede ser combo
    private JPanel filaTresCampos(String label1, String label2, String label3, String[] op1, String[] op2) {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campoTexto(label1));
        fila.add(campoCombo(label2, op2));
        fila.add(campoTexto(label3));
        return fila;
    }

    private JPanel filaTresCampos(String label1, String label2, String label3) {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campoTexto(label1));
        fila.add(campoTexto(label2));
        fila.add(campoTexto(label3));
        return fila;
    }

    private JPanel filaDosCamposCombo(String label1, String label2, String[] opciones2) {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campoTexto(label1));
        fila.add(campoCombo(label2, opciones2));
        return fila;
    }

    private JPanel filaDosCamposCombo(String label1, String label2, String[] opciones1, String[] opciones2) {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        fila.add(campoCombo(label1, opciones1));
        fila.add(campoCombo(label2, opciones2));
        return fila;
    }

    // Campo texto simple
    private JPanel campoTexto(String label) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel lbl = new JLabel(label);
        JTextField txt = new JTextField();
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(txt, BorderLayout.CENTER);
        return panel;
    }

    // Campo combo simple
    private JPanel campoCombo(String label, String[] opciones) {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        JLabel lbl = new JLabel(label);
        JComboBox<String> combo = new JComboBox<>(opciones);
        panel.add(lbl, BorderLayout.NORTH);
        panel.add(combo, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel filaApellidos() {
        txtApellido1 = new JTextField();
        txtApellido2 = new JTextField();

        JPanel panel1 = campoTextoConEtiqueta("Apellido 1", txtApellido1);
        JPanel panel2 = campoTextoConEtiqueta("Apellido 2", txtApellido2);

        return filaDosCampos(panel1, panel2); // Usa tu método reutilizable
    }

    private JPanel filaNombres() {
        txtNombre1 = new JTextField();
        txtNombre2 = new JTextField();

        JPanel panel1 = campoTextoConEtiqueta("Nombre 1", txtNombre1);
        JPanel panel2 = campoTextoConEtiqueta("Nombre 2", txtNombre2);

        return filaDosCampos(panel1, panel2);
    }

    private JPanel filaIdentificacion() {
        txtFechaNacimiento = new JTextField();
        comboTipoDocumento = new JComboBox<>(new String[]{"", "R.C", "T.I", "C.C", "C.E", "NES", "PEP", "PAS", "PPT", "Otro"});
        txtNumeroDocumento = new JTextField();

        JPanel panel1 = campoTextoConEtiqueta("Fecha de Nacimiento", txtFechaNacimiento);
        JPanel panel2 = campoComboConEtiqueta("Tipo de Documento", comboTipoDocumento);
        JPanel panel3 = campoTextoConEtiqueta("Número de Documento", txtNumeroDocumento);
        
        txtNumeroDocumento.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                validarDocumento();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                validarDocumento();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                validarDocumento();
            }
        });

        return filaTresCampos(panel1, panel2, panel3);
    }

    private void validarDocumento() {
        String numeroDoc = txtNumeroDocumento.getText().trim();
        
        // Validación básica: campo vacío
        if (numeroDoc.isEmpty()) {
            habilitarCampos(false);
            txtNumeroDocumento.setBackground(Color.WHITE); // Fondo normal
            return;
        }

        // Verificación en la base de datos (usa SwingWorker para no bloquear la interfaz)
        SwingWorker<Boolean, Void> worker = new SwingWorker<Boolean, Void>() {
            @Override
            protected Boolean doInBackground() throws Exception {
                return EstudianteDAO.existeEstudiante(numeroDoc); // Método que debes implementar en EstudianteDAO
            }

            @Override
            protected void done() {
                try {
                    boolean existe = get(); // Obtiene el resultado de doInBackground()
                    
                    if (existe) {
                        // Documento ya registrado
                        txtNumeroDocumento.setBackground(new Color(255, 200, 200)); // Rojo claro
                        JOptionPane.showMessageDialog(
                            CrearEstudianteFrame.this,
                            "❌ El número de documento ya está registrado.",
                            "Documento duplicado",
                            JOptionPane.WARNING_MESSAGE
                        );
                        habilitarCampos(false);
                    } else {
                        // Documento válido
                        txtNumeroDocumento.setBackground(new Color(200, 255, 200)); // Verde claro
                        habilitarCampos(true);
                    }
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(
                        CrearEstudianteFrame.this,
                        "Error al validar el documento: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE
                    );
                }
            }
        };
        worker.execute();
    }

	private JPanel filaLugarExpedicion() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 10, 10));
        txtPaisExpedicion = new JTextField();
        txtDptoExpedicion = new JTextField();
        txtMunicipioExpedicion = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("País de Expedición"), BorderLayout.NORTH);
        panel1.add(txtPaisExpedicion, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Departamento de Expedición"), BorderLayout.NORTH);
        panel2.add(txtDptoExpedicion, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Municipio de Expedición"), BorderLayout.NORTH);
        panel3.add(txtMunicipioExpedicion, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaLugarNacimiento() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        txtDptoNacimiento = new JTextField();
        txtMunicipioNacimiento = new JTextField();
        txtNacionalidad = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Departamento de Nacimiento"), BorderLayout.NORTH);
        panel1.add(txtDptoNacimiento, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Municipio de Nacimiento"), BorderLayout.NORTH);
        panel2.add(txtMunicipioNacimiento, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Nacionalidad"), BorderLayout.NORTH);
        panel3.add(txtNacionalidad, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaResidencia() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        txtDptoResidencia = new JTextField();
        txtMunicipioResidencia = new JTextField();
        txtBarrio = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Departamento de Residencia"), BorderLayout.NORTH);
        panel1.add(txtDptoResidencia, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Municipio de Residencia"), BorderLayout.NORTH);
        panel2.add(txtMunicipioResidencia, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Barrio"), BorderLayout.NORTH);
        panel3.add(txtBarrio, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaDireccionCorreo() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        txtDireccion = new JTextField();
        txtCorreo = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Dirección"), BorderLayout.NORTH);
        panel1.add(txtDireccion, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Correo Electrónico"), BorderLayout.NORTH);
        panel2.add(txtCorreo, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaTelefonos() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        txtCelular = new JTextField();
        txtFijo = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Celular"), BorderLayout.NORTH);
        panel1.add(txtCelular, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Teléfono Fijo"), BorderLayout.NORTH);
        panel2.add(txtFijo, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaAcudienteNombreFecha() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        txtAcudienteNombre = new JTextField();
        txtAcudienteFechaNacimiento = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Nombre del Acudiente"), BorderLayout.NORTH);
        panel1.add(txtAcudienteNombre, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Fecha de Nacimiento"), BorderLayout.NORTH);
        panel2.add(txtAcudienteFechaNacimiento, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaAcudienteDireccionCorreo() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        txtAcudienteDireccion = new JTextField();
        txtAcudienteCorreo = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Dirección"), BorderLayout.NORTH);
        panel1.add(txtAcudienteDireccion, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Correo Electrónico"), BorderLayout.NORTH);
        panel2.add(txtAcudienteCorreo, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaAcudienteTelefonos() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        txtAcudienteCelular = new JTextField();
        txtAcudienteFijo = new JTextField();

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Celular"), BorderLayout.NORTH);
        panel1.add(txtAcudienteCelular, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Teléfono Fijo"), BorderLayout.NORTH);
        panel2.add(txtAcudienteFijo, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaAcudienteParentescoTipoDoc() {
        JPanel fila = new JPanel(new GridLayout(1, 2, 15, 10));
        comboAcudienteParentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Tío", "Tia", "Abuelo", "Abuela", "Otro"});
        comboAcudienteTipoDoc = new JComboBox<>(new String[]{"", "C.C", "T.I", "C.E", "PAS", "Otro"});

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Parentesco"), BorderLayout.NORTH);
        panel1.add(comboAcudienteParentesco, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Tipo de Documento"), BorderLayout.NORTH);
        panel2.add(comboAcudienteTipoDoc, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);

        return fila;
    }

    private JPanel filaReferencia1() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        txtRef1Nombre = new JTextField();
        txtRef1Telefono = new JTextField();
        comboRef1Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Nombre Ref. 1"), BorderLayout.NORTH);
        panel1.add(txtRef1Nombre, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Teléfono Ref. 1"), BorderLayout.NORTH);
        panel2.add(txtRef1Telefono, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Parentesco Ref. 1"), BorderLayout.NORTH);
        panel3.add(comboRef1Parentesco, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaReferencia2() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        txtRef2Nombre = new JTextField();
        txtRef2Telefono = new JTextField();
        comboRef2Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Nombre Ref. 2"), BorderLayout.NORTH);
        panel1.add(txtRef2Nombre, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Teléfono Ref. 2"), BorderLayout.NORTH);
        panel2.add(txtRef2Telefono, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Parentesco Ref. 2"), BorderLayout.NORTH);
        panel3.add(comboRef2Parentesco, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaReferencia3() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        txtRef3Nombre = new JTextField();
        txtRef3Telefono = new JTextField();
        comboRef3Parentesco = new JComboBox<>(new String[]{"", "Padre", "Madre", "Hermano", "Tío", "Amigo", "Otro"});

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Nombre Ref. 3"), BorderLayout.NORTH);
        panel1.add(txtRef3Nombre, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Teléfono Ref. 3"), BorderLayout.NORTH);
        panel2.add(txtRef3Telefono, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("Parentesco Ref. 3"), BorderLayout.NORTH);
        panel3.add(comboRef3Parentesco, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }

    private JPanel filaDatosSalud() {
        JPanel fila = new JPanel(new GridLayout(1, 3, 15, 10));
        comboGenero = new JComboBox<>(new String[]{"", "Masculino", "Femenino", "Otro"});
        comboTipoSangre = new JComboBox<>(new String[]{"", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"});
        comboEps = new JComboBox<>(new String[]{"", "Sura", "Sanitas", "Nueva EPS", "Compensar", "Coomeva", "Otro"});

        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.add(new JLabel("Género"), BorderLayout.NORTH);
        panel1.add(comboGenero, BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.add(new JLabel("Tipo de Sangre"), BorderLayout.NORTH);
        panel2.add(comboTipoSangre, BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.add(new JLabel("EPS"), BorderLayout.NORTH);
        panel3.add(comboEps, BorderLayout.CENTER);

        fila.add(panel1);
        fila.add(panel2);
        fila.add(panel3);

        return fila;
    }
    

    private void controlarHabilitacionCampos(boolean habilitar) {
        txtApellido1.setEnabled(habilitar);
        txtApellido2.setEnabled(habilitar);
        txtNombre1.setEnabled(habilitar);
        txtNombre2.setEnabled(habilitar);
        txtFechaNacimiento.setEnabled(habilitar);
        
        // Actualiza todas las llamadas anteriores:
        // habilitarCampos(false) -> controlarHabilitacionCampos(false)
    }

    // Sección colapsable Datos Generales
  //  private JPanel crearSeccionColapsableDatosGenerales() {
       // JPanel container = new JPanel();
       // container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
       // container.setAlignmentX(Component.LEFT_ALIGNMENT);

       // JPanel barraDatos = new JPanel(new BorderLayout());
        //barraDatos.setBackground(new Color(76, 175, 80));
       //barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

       // JLabel lblDatos = new JLabel("  Datos Generales");
       // lblDatos.setForeground(Color.WHITE);
       // lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        //barraDatos.add(lblDatos, BorderLayout.WEST);

        //JButton btnToggle = new JButton("▼");
       // btnToggle.setFocusPainted(false);
       // btnToggle.setContentAreaFilled(false);
        //btnToggle.setBorderPainted(false);
       // btnToggle.setForeground(Color.WHITE);
       // barraDatos.add(btnToggle, BorderLayout.EAST);

       // container.add(barraDatos);

       // panelDatosGenerales = new JPanel();
       // panelDatosGenerales.setLayout(new BoxLayout(panelDatosGenerales, BoxLayout.Y_AXIS));
       // panelDatosGenerales.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       // panelDatosGenerales.setVisible(false);

       //panelDatosGenerales.add(filaTresCampos("País de Expedición", "Departamento de Expedición", "Municipio de Expedición"));
       // panelDatosGenerales.add(filaTresCampos("Nacionalidad", "Departamento de Nacimiento", "Municipio de Nacimiento"));
       // panelDatosGenerales.add(filaTresCampos("Dirección de Residencia", "Departamento de Residencia", "Municipio de Residencia"));
      //  panelDatosGenerales.add(filaDosCamposCombo("Barrio de Residencia", "Estrato", new String[]{"", "1", "2", "3", "4", "5", "6"}));
        //panelDatosGenerales.add(filaTresCampos("Correo Electrónico Personal", "Teléfono Celular", "Teléfono Fijo"));
        //panelDatosGenerales.add(filaDosCamposCombo("Género", "Tipo Sanguíneo", new String[]{"", "Masculino", "Femenino"},
               // new String[]{"", "A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"}));

       //container.add(panelDatosGenerales);

       // btnToggle.addActionListener(e -> {
           // boolean visible = panelDatosGenerales.isVisible();
            //panelDatosGenerales.setVisible(!visible);
            //btnToggle.setText(visible ? "▼" : "▲");
           // revalidate();
       // });

        //return container;
    //}

    // Sección colapsable Datos del Acudiente
   // private JPanel crearSeccionColapsableDatosAcudiente() {
     //   JPanel container = new JPanel();
       // container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        //container.setAlignmentX(Component.LEFT_ALIGNMENT);

        //JPanel barraDatos = new JPanel(new BorderLayout());
        //barraDatos.setBackground(new Color(76, 175, 80));
        //barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        //JLabel lblDatos = new JLabel("  Datos del Acudiente");
        //lblDatos.setForeground(Color.WHITE);
        //lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        //barraDatos.add(lblDatos, BorderLayout.WEST);

        //JButton btnToggle = new JButton("▼");
        //btnToggle.setFocusPainted(false);
        //btnToggle.setContentAreaFilled(false);
        //btnToggle.setBorderPainted(false);
        //btnToggle.setForeground(Color.WHITE);
        //barraDatos.add(btnToggle, BorderLayout.EAST);

        //container.add(barraDatos);

       // panelDatosAcudiente = new JPanel();
      //  panelDatosAcudiente.setLayout(new BoxLayout(panelDatosAcudiente, BoxLayout.Y_AXIS));
       // panelDatosAcudiente.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       // panelDatosAcudiente.setVisible(false);

        //panelDatosAcudiente.add(filaDosCampos("Nombre y Apellidos", "Parentesco",
                //new String[]{"","Padre", "Madre", "Abuelo", "Abuela", "Tío", "Tía", "Hermano", "Hermana", "Otros"}));
        //panelDatosAcudiente.add(filaTresCampos("Fecha de Nacimiento", "Tipo de Documento", "Dirección",
               // new String[]{}, new String[]{"", "R.C", "T.I", "C.C", "C.E", "NES", "PEP", "PAS", "PPT", "Otro"}));
       // panelDatosAcudiente.add(filaTresCampos("Correo Electrónico", "Teléfono Celular", "Teléfono Fijo"));

        //container.add(panelDatosAcudiente);
//
       // btnToggle.addActionListener(e -> {
           // boolean visible = panelDatosAcudiente.isVisible();
           // panelDatosAcudiente.setVisible(!visible);
            //btnToggle.setText(visible ? "▼" : "▲");
           // revalidate();
       // })//;

        //return container;
  //  }

    // fila dos campos: texto + combo para parentesco en acudiente
   // private JPanel filaDosCampos(String label1, String label2, String[] opciones2) {
       // JPanel fila = new JPanel(new GridLayout(1, 2, 20, 10));
       // fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
       // fila.setAlignmentX(Component.LEFT_ALIGNMENT);
       // fila.add(campoTexto(label1));
        //fila.add(campoCombo(label2, opciones2));
        //return fila;
   // }

    // Sección colapsable Referencias Personales y Familiares
   // private JPanel crearSeccionColapsableReferencias() {
     //   JPanel container = new JPanel();
       // container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
       // container.setAlignmentX(Component.LEFT_ALIGNMENT);

       // JPanel barraDatos = new JPanel(new BorderLayout());
        //barraDatos.setBackground(new Color(76, 175, 80));
        //barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

       // JLabel lblDatos = new JLabel("  Referencias Personales y Familiares");
        //lblDatos.setForeground(Color.WHITE);
        //lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        //barraDatos.add(lblDatos, BorderLayout.WEST);

        //JButton btnToggle = new JButton("▼");
        //btnToggle.setFocusPainted(false);
        //btnToggle.setContentAreaFilled(false);
        //btnToggle.setBorderPainted(false);
        //btnToggle.setForeground(Color.WHITE);
        //barraDatos.add(btnToggle, BorderLayout.EAST);

        //container.add(barraDatos);

        //panelReferencias = new JPanel();
       // panelReferencias.setLayout(new BoxLayout(panelReferencias, BoxLayout.Y_AXIS));
       // panelReferencias.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
       //panelReferencias.setVisible(false);

        //for (int i = 0; i < 3; i++) {
            //panelReferencias.add(filaTresCampos("Nombres y Apellidos", "Parentesco", "Teléfono",
                  //  new String[]{}, new String[]{"","Padre", "Madre", "Abuelo", "Abuela", "Tío", "Tía", "Hermano", "Hermana", "Otros"}));
            //panelReferencias.add(Box.createRigidArea(new Dimension(0, 10)));
        //}

        //container.add(panelReferencias);

       // btnToggle.addActionListener(e -> {
        //    boolean visible = panelReferencias.isVisible();
           // panelReferencias.setVisible(!visible);
          //  btnToggle.setText(visible ? "▼" : "▲");
           // revalidate();
        //});
//
        //return container;
   // }

    // Sección colapsable Datos Salud
   // private JPanel crearSeccionColapsableDatosSalud() {
        //JPanel container = new JPanel();
        //container.setLayout(new BoxLayout(container, BoxLayout.Y_AXIS));
        //container.setAlignmentX(Component.LEFT_ALIGNMENT);

        //JPanel barraDatos = new JPanel(new BorderLayout());
        //barraDatos.setBackground(new Color(76, 175, 80));
        //barraDatos.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));

        //JLabel lblDatos = new JLabel("  Datos Salud");
        //lblDatos.setForeground(Color.WHITE);
        //lblDatos.setFont(new Font("Arial", Font.BOLD, 13));
        //barraDatos.add(lblDatos, BorderLayout.WEST);

        //JButton btnToggle = new JButton("▼");
        //btnToggle.setFocusPainted(false);
       // btnToggle.setContentAreaFilled(false);
       // btnToggle.setBorderPainted(false);
        //btnToggle.setForeground(Color.WHITE);
        //barraDatos.add(btnToggle, BorderLayout.EAST);

       // container.add(barraDatos);

       // panelDatosSalud = new JPanel();
       // panelDatosSalud.setLayout(new BoxLayout(panelDatosSalud, BoxLayout.Y_AXIS));
       // panelDatosSalud.setVisible(false);

        //String[] epsColombia = {
           // "", "Nueva EPS", "EPS Sura", "Sanitas", "Coosalud", "Salud Total", "Famisanar",
           // "Compensar", "Cafesalud", "Medimás", "Aliansalud", "Emssanar", "Comfenalco",
           // "Ecoopsos", "Mutual SER", "Capresoca", "Savia Salud", "SOS", "Comfandi", "Otra"
        //};

        //panelDatosSalud.add(filaComboUnico("EPS", epsColombia));

        //container.add(panelDatosSalud);

        //btnToggle.addActionListener(e -> {
           // boolean visible = panelDatosSalud.isVisible();
            //panelDatosSalud.setVisible(!visible);
           // btnToggle.setText(visible ? "▼" : "▲");
           // revalidate();
        //});

        //return container;
    //}

    //private JPanel filaComboUnico(String label, String[] opciones) {
        //JPanel fila = new JPanel(new GridLayout(1, 1, 15, 10));
       // fila.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        //fila.setAlignmentX(Component.LEFT_ALIGNMENT);
        //fila.add(campoCombo(label, opciones));
       // return fila;
    //}
}

