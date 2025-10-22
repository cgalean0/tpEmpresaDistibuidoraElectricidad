package com.basededatos;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class App
{
    public static void main( String[] args )
    {
        Connection db = conectar();
        Scanner scanner = new Scanner(System.in);
        boolean salir = false;
        while(!salir) {
            mostrarMenu();
            int option = scanner.nextInt();
            switch (option) {
                case 1:
                    insertarUsuario(db);
                    break;
                case 2:
                    elimarReclamo(db);
                    break;
                case 3:
                    listarReclamos(db);
                    break;
                case 4:
                    salir = true;
                    break;
                default:
                    break;
            }
        }
        try {
            if (db != null && !db.isClosed()) {
                db.close();
                System.out.println("Connection closed successfull!");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        scanner.close();
    }

    /**
     * Método el cual nos permite ver el listado de reclamos
     * de un usuario del servicio.
     */
    private static void listarReclamos(Connection db) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarReclamos'");
    }

    /**
     * Metodo que nos permite eliminar un reclamo.
     * precondition el reclamo debe existir en la base de datos.
     * post condicion el reclamo se elimina
     */
    private static void elimarReclamo(Connection db) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'elimarReclamo'");
    }

    /**
     * Metodo el cual nos permite insertar usuarios a la base de datos
     * Este usuario debe ser especificado por el usuario del programa
     * si es Persona o empresa.
     */
    private static void insertarUsuario(Connection db) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'insertarUsuario'");
    }

    /**
     * Método el cual crea la coneccion a la base de datos
     */
    public static Connection conectar() {
        Properties prop = new Properties();
        Connection conn = null;
        try (InputStream input = Files.newInputStream(Paths.get("config.properties"))) {
            prop.load(input);
            String url = prop.getProperty("db.url");
            String username = prop.getProperty("db.username");
            String password = prop.getProperty("db.password");
            conn = DriverManager.getConnection(url, username, password);

            System.out.println("Connection Successful! " + url);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return conn;
    }

    /**
     * Mostramos un menú de opciones para el usuario del programa.
     */
    public static void mostrarMenu() {
        System.out.println("== Sistema de Gestion KWatts :V ==");
        System.out.println("¿Que desea realizar?");
        System.out.println("1) - Insertar un usuario.");
        System.out.println("2) - Eliminar un reclamo.");
        System.out.println("3) - Listar reclamos de un usuario.");
        System.out.println("4) - Salir.");
    }
}
