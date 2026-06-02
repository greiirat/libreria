package com.libreria.vistas;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PanelClientes extends JPanel {

    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtDni;
    private JTextField txtEmail;

    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tablaClientes;

    public PanelClientes() {

        setLayout(new BorderLayout());

        // PANEL FORMULARIO
        JPanel panelFormulario = new JPanel(new GridLayout(5, 2, 5, 5));

        panelFormulario.add(new JLabel("Nombre"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Apellido"));
        txtApellido = new JTextField();
        panelFormulario.add(txtApellido);

        panelFormulario.add(new JLabel("DNI"));
        txtDni = new JTextField();
        panelFormulario.add(txtDni);

        panelFormulario.add(new JLabel("Email"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        add(panelFormulario, BorderLayout.NORTH);

        // TABLA
        String[] columnas = {
                "ID",
                "Nombre",
                "Apellido",
                "DNI",
                "Email"
        };

        DefaultTableModel modelo =
                new DefaultTableModel(columnas, 0);

        tablaClientes = new JTable(modelo);

        JScrollPane scroll =
                new JScrollPane(tablaClientes);

        add(scroll, BorderLayout.CENTER);

        // BOTONES
        JPanel panelBotones = new JPanel();

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnGuardar);
        panelBotones.add(btnModificar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.SOUTH);
    }
}