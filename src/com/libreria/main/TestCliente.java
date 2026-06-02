package com.libreria.main;

import com.libreria.dao.ClienteDAO;
import com.libreria.modelo.Cliente;

public class TestCliente {

    public static void main(String[] args) {

        Cliente cliente = new Cliente();

        cliente.setNombre("Maximiliano");
        cliente.setApellido("Arillo");
        cliente.setDni("12345679");
        cliente.setEmail("maxiarillo@gmail.com");

        ClienteDAO dao = new ClienteDAO();

        try {

            dao.insertar(cliente);

            System.out.println("Cliente insertado correctamente");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}