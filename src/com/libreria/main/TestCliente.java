package com.libreria.main;

import com.libreria.vistas.PanelClientes;

import javax.swing.JFrame;

public class TestCliente {

    public static void main(String[] args) {

        JFrame ventana = new JFrame("Clientes");

        ventana.setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        ventana.setSize(800, 600);

        ventana.add(new PanelClientes());

        ventana.setLocationRelativeTo(null);

        ventana.setVisible(true);
    }
}