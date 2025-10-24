package com.basededatos;

import java.sql.Statement;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class App {
  public static void main(String[] args) {
    Connection db = conectar();
    Scanner scanner = new Scanner(System.in);
    boolean salir = false;
    while (!salir) {
      mostrarMenu();
      int option = scanner.nextInt();
      switch (option) {
        case 1:
          insertarUsuario(db, scanner);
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
  private static void insertarUsuario(Connection db, Scanner scan) {
    String queryUser = null;
    String specificQuery = null;
    Long lastIdAdded = null;
    scan.nextLine();
    try {
      db.setAutoCommit(false);
      // Consumimos los datos desde la terminal.
      System.out.println("Ingrese la direccion del usuario.");
      String direction = scan.nextLine();
      System.out.println("Ingrese el telefono del usuario.");
      String phone = scan.nextLine();

      String sqlTemplateUser = "INSERT INTO Usuario (direccion, tel) VALUES (?, ?)";
      // Con el fin de no permitir SQL injection.
      PreparedStatement sentenceUser = db.prepareStatement(sqlTemplateUser, Statement.RETURN_GENERATED_KEYS);
      sentenceUser.setString(1, direction);
      sentenceUser.setString(2, phone);
      int filasAfectadas = sentenceUser.executeUpdate();
      if (filasAfectadas > 0) {
        try (ResultSet keyGenerates = sentenceUser.getGeneratedKeys()) {
          if (keyGenerates.next()) {
            lastIdAdded = keyGenerates.getLong(1);
          } else {
            // No se ejecuto el Insert de usuario.
            // debemos hacer rollback
            throw new SQLException();
          }
        }
        
      }
      filasAfectadas = 0;
      System.out.println("El usuario ingresado, es Una Persona(1) o una Empresa(2)");
      System.out.println("Seleccione 1 o 2 para continuar");
      int choice = scan.nextInt();
      scan.nextLine();
      switch (choice) {
        case 1: // Si es una persona ejecutamos la consulta para persona.
          System.out.println("Ingrese DNI:");
          String dniPerson = scan.nextLine();
          System.out.println("Ingrese Nombre y Apellido:");
          String namePerson = scan.nextLine();
          String sqlTemplatePerson = "INSERT INTO Persona (nro_usuario, dni, NombreYApellido) VALUES (?, ?, ?)";
          PreparedStatement sentencePerson = db.prepareStatement(sqlTemplatePerson);
          sentencePerson.setLong(1, lastIdAdded);
          sentencePerson.setString(2, dniPerson);
          sentencePerson.setString(3, namePerson);
          filasAfectadas = sentencePerson.executeUpdate();
          if (filasAfectadas <= 0)
            throw new SQLException();
          System.out.println("La persona Ingresada es un Empleado(1)?.");
          System.out.println("Seleccione (1) para sí, (0) finalizar.");
          int election = scan.nextInt();
          scan.nextLine();
          filasAfectadas = 0;
          switch (election) {
            case 1:
              System.out.println("Inserte el sueldo del Empleado.");
              int sueldo = scan.nextInt();
              scan.nextLine();
              String sqlTemplateEmployed = "INSERT INTO Empleado (nro_usuario, sueldo) VALUES (?, ?)";
              PreparedStatement sentenceEmployed = db.prepareStatement(sqlTemplateEmployed);
              sentenceEmployed.setLong(1, lastIdAdded);
              sentenceEmployed.setInt(2, sueldo);
              filasAfectadas = sentenceEmployed.executeUpdate();
              if (filasAfectadas <= 0)
                throw new SQLException();
              System.out.println("Empleado insertado Correctamente!!");
              break;
            case 0:
              System.out.println("Persona insertada Correctamente!!");
              break;
          }
          break;
        case 2:
          System.out.println("Ingrese la capacidad en WATTs:");
          int watts = scan.nextInt();
          scan.nextLine();
          System.out.println("Ingrese el CUIT de la empresa:");
          String cuit = scan.nextLine();
          String sqlTemplateCompany = "INSERT INTO Empresa (nro_usuario, capacidad, CUIT) VALUES (?, ?, ?)";
          PreparedStatement sentenceCompany = db.prepareStatement(sqlTemplateCompany);
          sentenceCompany.setLong(1, lastIdAdded);
          sentenceCompany.setInt(2, watts);
          sentenceCompany.setString(3, cuit);
          sentenceCompany.executeUpdate();
          break;
      }
      db.commit();
    } catch (SQLException e) {
      db.rollback();
      e.getMessage();
    } finally {

    }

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
