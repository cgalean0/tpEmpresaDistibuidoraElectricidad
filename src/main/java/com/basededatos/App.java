package com.basededatos;

import java.sql.Connection;
import java.util.Scanner;

import com.basededatos.dao.ReclamoDAO;
import com.basededatos.dao.UsuarioDAO;
import com.basededatos.config.GestorDB;

public class App {
  public static void main(String[] args) {
    GestorDB gestorDB = new GestorDB("config.properties");
    Scanner scanner = new Scanner(System.in);

    try (Connection db = gestorDB.getConecction()) {
          // Data access Object
        UsuarioDAO usuarioDAO = new UsuarioDAO(db);
        ReclamoDAO reclamoDAO = new ReclamoDAO(db);

        boolean salir = false;
        while (!salir) {
          mostrarMenu();
          int option = scanner.nextInt();
          switch (option) {
            case 1:
              usuarioDAO.insertarUsuario(scanner);
              break;
            case 2:
              reclamoDAO.elimarReclamo(scanner);
              break;
            case 3:
              reclamoDAO.listarReclamos(scanner);
              break;
            case 4:
              salir = true;
              break;
            default:
              break;
          }
        }
        scanner.close();
    } catch (Exception e) {
      System.out.println("ERROR FATAL: " + e.getMessage());
      e.printStackTrace();
    }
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
