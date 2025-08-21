package com.zeti.vista;

import com.zeti.modelo.Estudiante;
import com.zeti.modelo.EstudianteDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableCellRenderer;

import java.awt.*;
import java.awt.event.*;
import java.util.List;
import java.util.stream.Collectors;

public class ListadoEstudiantesFrame extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;
    private JTextField txtBuscar;
    private List<Estudiante> estudiantesOriginal;

    public ListadoEstudiantesFrame() {
        setTitle("Listado de Estudiantes");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Panel superior verde
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBackground(new Color(76, 175, 80));
        panelSuperior.setPreferredSize(new Dimension(getWidth(), 50));

        JLabel lblTitulo = new JLabel("  Listado de Estudiantes - Todos");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        panelSuperior.add(lblTitulo, BorderLayout.WEST);

        add(panelSuperior, BorderLayout.NORTH);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new BorderLayout());
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        txtBuscar = new JTextField();
        txtBuscar.setPreferredSize(new Dimension(200, 30));
        panelBusqueda.add(new JLabel("Buscar: "), BorderLayout.WEST);
        panelBusqueda.add(txtBuscar, BorderLayout.CENTER);
        add(panelBusqueda, BorderLayout.CENTER);

        // Modelo y tabla
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new String[]{
                "Apellidos y Nombres", "T.D", "Documento", "Jornada", "Ciclo", "Novedades", ""
        });

        tabla = new JTable(modelo) {
            public boolean isCellEditable(int row, int column) {
                return column == 6; // Solo la última columna (icono de editar)
            }
        };
     // Configuración adicional para la tabla (agregar al constructor)
     // Configuración adicional para la tabla (agregar al constructor)
        tabla.setAutoCreateRowSorter(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setIntercellSpacing(new Dimension(0, 0));
        tabla.setShowGrid(false);

        // Centrar contenido de todas las columnas excepto la primera
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 1; i < tabla.getColumnCount() - 1; i++) {
            tabla.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        // Hacer la primera columna más ancha
        tabla.getColumnModel().getColumn(0).setPreferredWidth(250);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        add(scroll, BorderLayout.SOUTH);

        // Cargar estudiantes
        cargarEstudiantes();

        // Filtrar mientras escribe
        txtBuscar.getDocument().addDocumentListener(new javax.swing.event.DocumentListener() {
            public void insertUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void removeUpdate(javax.swing.event.DocumentEvent e) { filtrar(); }
            public void changedUpdate(javax.swing.event.DocumentEvent e) {}
        });
        
        configurarListenersDobleClick();
    }

    private void configurarListenersDobleClick() {
        // Doble click en cualquier celda de la tabla
        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { // Doble click
                    int row = tabla.rowAtPoint(e.getPoint());
                    int col = tabla.columnAtPoint(e.getPoint());
                    
                    if (row >= 0 && col >= 0) {
                        // Si clickean en la columna de edición (última columna) o en cualquier otra
                        if (col == tabla.getColumnCount() - 1) {
                            // Click en el ícono de edición
                            editarEstudianteFila(row);
                        } else {
                            // Click en cualquier otra celda - también editar
                            editarEstudianteFila(row);
                        }
                    }
                }
            }
        });
        
        // También permitir doble click en el ícono específicamente
        tabla.getColumnModel().getColumn(6).setCellRenderer(new EditarRenderer());
    }

    private void editarEstudianteFila(int fila) {
        String documento = (String) tabla.getValueAt(fila, 2); // Columna 2 es el documento
        editarEstudiante(documento);
    }

	private void cargarEstudiantes() {
        modelo.setRowCount(0);
        estudiantesOriginal = EstudianteDAO.obtenerTodos();

        for (Estudiante est : estudiantesOriginal) {
            modelo.addRow(new Object[]{
                    est.getApellido1() + " " + est.getApellido2() + " " + est.getNombre1() + " " + est.getNombre2(),
                    est.getTipoDocumento(),
                    est.getNumeroDocumento(),
                    "", "", "", "✏️"
            });
        }
    }

    private void filtrar() {
        String texto = txtBuscar.getText().toLowerCase();
        if (texto.isEmpty()) {
            cargarEstudiantes();
            return;
        }

        List<Estudiante> filtrados = estudiantesOriginal.stream()
                .filter(e -> 
                    (e.getApellido1() + " " + e.getApellido2()).toLowerCase().contains(texto) ||
                    (e.getNombre1() + " " + e.getNombre2()).toLowerCase().contains(texto) ||
                    e.getNumeroDocumento().toLowerCase().contains(texto) ||
                    e.getTipoDocumento().toLowerCase().contains(texto))
                .collect(Collectors.toList());

        modelo.setRowCount(0);
        for (Estudiante est : filtrados) {
            modelo.addRow(new Object[]{
                    est.getApellido1() + " " + est.getApellido2() + " " + 
                    est.getNombre1() + " " + est.getNombre2(),
                    est.getTipoDocumento(),
                    est.getNumeroDocumento(),
                    "", // Jornada (podrías agregar este campo al modelo)
                    "", // Ciclo (podrías agregar este campo al modelo)
                    "", // Novedades (podrías agregar este campo al modelo)
                    "✏️"
            });
        }
    }

    // Renderizador para ícono
    class EditarRenderer extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            JButton btn = new JButton("✏️");
            btn.setFocusPainted(false);
            btn.setBorderPainted(false);
            return btn;
        }
    }

    // Editor para ícono
 // Renderizador para ícono - MEJORADO para doble click
    class EditarRenderer1 extends DefaultTableCellRenderer {
        public Component getTableCellRendererComponent(JTable table, Object value,
                                                       boolean isSelected, boolean hasFocus, int row, int column) {
            JLabel label = new JLabel("✏️");
            label.setHorizontalAlignment(JLabel.CENTER);
            label.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 16));
            return label;
        }
    }

    // Editor para ícono - ELIMINADO (usaremos doble click en lugar de click simple)
    // Ya no necesitamos la clase EditarEditor

    private void editarEstudiante(String numeroDocumento) {
        try {
            // Mostrar mensaje de carga
            setCursor(Cursor.getPredefinedCursor(Cursor.WAIT_CURSOR));
            
            Estudiante estudiante = EstudianteDAO.obtenerPorDocumento(numeroDocumento);
            
            if (estudiante != null) {
                // Crear y mostrar frame de edición
                CrearEstudianteFrame editarFrame = new CrearEstudianteFrame(estudiante);
                editarFrame.setVisible(true);
                
                // Centrar la ventana de edición
                editarFrame.setLocationRelativeTo(this);
                
                // Listener para cuando se cierre la ventana de edición
                editarFrame.addWindowListener(new WindowAdapter() {
                    @Override
                    public void windowClosed(WindowEvent e) {
                        // Restaurar cursor
                        setCursor(Cursor.getDefaultCursor());
                        
                        // Actualizar la tabla
                        SwingUtilities.invokeLater(() -> {
                            String filtroActual = txtBuscar.getText();
                            cargarEstudiantes();
                            
                            // Reaplicar filtro si existía
                            if (!filtroActual.isEmpty()) {
                                txtBuscar.setText(filtroActual);
                                filtrar();
                            }
                            
                            // Mostrar mensaje de confirmación
                            JOptionPane.showMessageDialog(
                                ListadoEstudiantesFrame.this, 
                                "Estudiante actualizado correctamente", 
                                "Éxito", 
                                JOptionPane.INFORMATION_MESSAGE
                            );
                        });
                    }
                    
                    @Override
                    public void windowDeactivated(WindowEvent e) {
                        // También actualizar cuando la ventana pierde el foco
                        setCursor(Cursor.getDefaultCursor());
                    }
                });
                
            } else {
                setCursor(Cursor.getDefaultCursor());
                JOptionPane.showMessageDialog(
                    this, 
                    "No se encontró el estudiante en la base de datos", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE
                );
            }
            
        } catch (Exception ex) {
            setCursor(Cursor.getDefaultCursor());
            JOptionPane.showMessageDialog(
                this, 
                "Error al cargar datos del estudiante: " + ex.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE
            );
            ex.printStackTrace();
        }
    }
    
}
