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

    try (Connection db = gestorDB.getConnection()) {
          // Data access Object
        UsuarioDAO usuarioDAO = new UsuarioDAO(db);
        ReclamoDAO reclamoDAO = new ReclamoDAO(db);

        boolean salir = false;
        while (!salir) {
          limpiarPantalla();
          mostrarMenu();
          int option = scanner.nextInt();
          scanner.nextLine();
          switch (option) {
            case 1:
              boolean exitoUsuario = usuarioDAO.insertarUsuario(scanner);
                  if (!exitoUsuario) {
                      System.out.println("\nPresiona Enter para volver al menú...");
                      scanner.nextLine();
                  }
              break;
            case 2:
              boolean exitoReclamo = reclamoDAO.elimarReclamo(scanner);
                  if (!exitoReclamo) {
                      System.out.println("\nPresiona Enter para volver al menú...");
                      scanner.nextLine();
                  }
              break;
            case 3:
              boolean exitoListaReclamo = reclamoDAO.listarReclamos(scanner);
              if (exitoListaReclamo) {
                  System.out.println("Presiona Enter para volver al menú...");
                  scanner.nextLine();
              }
              break;
            case 4:
              salir = true;
              System.exit(0);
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
    System.out.println("\n" + //
            "\n" + //
            "╔╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╗\n" + //
            "╠╬╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╬╣\n" + //
            "╠╣                                                                             ╠╣\n" + //
            "╠╣                                                                             ╠╣\n" + //
            "╠╣   ________  _______   ________  _________  ___  ________  ________          ╠╣\n" + //
            "╠╣  |\\   ____\\|\\  ___ \\ |\\   ____\\|\\___   ___\\\\  \\|\\   __  \\|\\   ___  \\        ╠╣\n" + //
            "╠╣  \\ \\  \\___|\\ \\   __/|\\ \\  \\___|\\|___ \\  \\_\\ \\  \\ \\  \\|\\  \\ \\  \\\\ \\  \\       ╠╣\n" + //
            "╠╣   \\ \\  \\  __\\ \\  \\_|/_\\ \\_____  \\   \\ \\  \\ \\ \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\      ╠╣\n" + //
            "╠╣    \\ \\  \\|\\  \\ \\  \\_|\\ \\|____|\\  \\   \\ \\  \\ \\ \\  \\ \\  \\\\\\  \\ \\  \\\\ \\  \\     ╠╣\n" + //
            "╠╣     \\ \\_______\\ \\_______\\____\\_\\  \\   \\ \\__\\ \\ \\__\\ \\_______\\ \\__\\\\ \\__\\    ╠╣\n" + //
            "╠╣      \\|_______|\\|_______|\\_________\\   \\|__|  \\|__|\\|_______|\\|__| \\|__|    ╠╣\n" + //
            "╠╣                         \\|_________|                                        ╠╣\n" + //
            "╠╣                                                                             ╠╣\n" + //
            "╠╣                                                                             ╠╣\n" + //
            "╠╣   ___  __    ___       __   ________  _________  _________  ________        ╠╣\n" + //
            "╠╣  |\\  \\|\\  \\ |\\  \\     |\\  \\|\\   __  \\|\\___   ___\\\\___   ___\\\\   ____\\       ╠╣\n" + //
            "╠╣  \\ \\  \\/  /|\\ \\  \\    \\ \\  \\ \\  \\|\\  \\|___ \\  \\_\\|___ \\  \\_\\ \\  \\___|_      ╠╣\n" + //
            "╠╣   \\ \\   ___  \\ \\  \\  __\\ \\  \\ \\   __  \\   \\ \\  \\     \\ \\  \\ \\ \\_____  \\     ╠╣\n" + //
            "╠╣    \\ \\  \\\\ \\  \\ \\  \\|\\__\\_\\  \\ \\  \\ \\  \\   \\ \\  \\     \\ \\  \\ \\|____|\\  \\    ╠╣\n" + //
            "╠╣     \\ \\__\\\\ \\__\\ \\____________\\ \\__\\ \\__\\   \\ \\__\\     \\ \\__\\  ____\\_\\  \\   ╠╣\n" + //
            "╠╣      \\|__| \\|__|\\|____________|\\|__|\\|__|    \\|__|      \\|__| |\\_________\\  ╠╣\n" + //
            "╠╣                                                               \\|_________|  ╠╣\n" + //
            "╠╣                                                                             ╠╣\n" + //
            "╠╣                                                        @baseDeDatos2025     ╠╣\n" + //
            "╠╬╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╦╬╣\n" + //
            "╚╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╩╝\n" + //
            "\n" + //
            "");
    System.out.println("¿Que desea realizar?");
    System.out.println("1) - Insertar un usuario.");
    System.out.println("2) - Eliminar un reclamo.");
    System.out.println("3) - Listar reclamos de un usuario.");
    System.out.println("4) - Salir.");
  }

  private static void limpiarPantalla() {
    System.out.print("\033[H\033[2J");
    System.out.flush();
  }
}
