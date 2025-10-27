package com.basededatos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UsuarioDAO {

    private Connection db;
    public UsuarioDAO(Connection db) {
        this.db = db;
    }
    /**
   * Metodo el cual nos permite insertar usuarios a la base de datos
   * Este usuario debe ser especificado por el usuario del programa
   * si es Persona o empresa.
   */
  public boolean insertarUsuario(Scanner scan) {
    Long lastIdAdded = null;
    PreparedStatement sentenceUser = null;
    PreparedStatement sentenceEmployed = null;
    PreparedStatement sentenceCompany = null;
    PreparedStatement sentencePerson = null;
    try {
      this.db.setAutoCommit(false);
      // Consumimos los datos desde la terminal.
      System.out.println("Ingrese la direccion del usuario.");
      String direction = scan.nextLine();
      System.out.println("Ingrese el telefono del usuario.");
      String phone = scan.nextLine();

      String sqlTemplateUser = "INSERT INTO Usuario (direccion, tel) VALUES (?, ?)";
      // Con el fin de no permitir SQL injection.
      sentenceUser = this.db.prepareStatement(sqlTemplateUser, Statement.RETURN_GENERATED_KEYS);
      sentenceUser.setString(1, direction);
      sentenceUser.setString(2, phone);
      int filasAfectadas = sentenceUser.executeUpdate();
      if (filasAfectadas <= 0) {
        throw new SQLException("Fallo al insertar un Usuario");
      }
      try (ResultSet keyGenerates = sentenceUser.getGeneratedKeys()) {
        if (keyGenerates.next()) {
          lastIdAdded = keyGenerates.getLong(1);
        } else {
          // No se ejecuto el Insert de usuario.
          // debemos hacer rollback
          throw new SQLException();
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
          sentencePerson = this.db.prepareStatement(sqlTemplatePerson);
          sentencePerson.setLong(1, lastIdAdded);
          sentencePerson.setString(2, dniPerson);
          sentencePerson.setString(3, namePerson);
          filasAfectadas = sentencePerson.executeUpdate();
          if (filasAfectadas <= 0)
            throw new SQLException("Error al insertar una Persona. Cancelando transaccion!");
          System.out.println("La persona Ingresada es un Empleado?.");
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
              sentenceEmployed = this.db.prepareStatement(sqlTemplateEmployed);
              sentenceEmployed.setLong(1, lastIdAdded);
              sentenceEmployed.setInt(2, sueldo);
              filasAfectadas = sentenceEmployed.executeUpdate();
              if (filasAfectadas <= 0)
                throw new SQLException("Error al insertar un Empleado. Cancelando transaccion!");
              System.out.println("Empleado insertado Correctamente!!");
              break;
            case 0:
              System.out.println("Persona insertada Correctamente!!");
              break;
            default:
              System.out.println("Opción no válida. Cancelando transacción.");
              throw new SQLException("Opción de usuario (" + election + ") no válida.");
          }
          break;
        case 2:
          filasAfectadas = 0;
          System.out.println("Ingrese la capacidad en WATTs:");
          int watts = scan.nextInt();
          scan.nextLine();
          System.out.println("Ingrese el CUIT de la empresa:");
          String cuit = scan.nextLine();
          String sqlTemplateCompany = "INSERT INTO Empresa (nro_usuario, capacidad, CUIT) VALUES (?, ?, ?)";
          sentenceCompany = this.db.prepareStatement(sqlTemplateCompany);
          sentenceCompany.setLong(1, lastIdAdded);
          sentenceCompany.setInt(2, watts);
          sentenceCompany.setString(3, cuit);
          filasAfectadas = sentenceCompany.executeUpdate();
          if (filasAfectadas <= 0)
            throw new SQLException("Error al insertar una Empresa. Cancelando transaccion!");
          break;
        default:
          System.out.println("Opción no válida. Cancelando transacción.");
          throw new SQLException("Opción de usuario (" + choice + ") no válida.");
      }
      this.db.commit();
      return true;
    } catch (SQLException e) {
      // Imprime el error ORIGINAL que causó el fallo
      System.out.println("ERROR DE TRANSACCIÓN: " + e.getMessage());

      try {
          // Intenta deshacer los cambios
          System.out.println("Haciendo rollback...");
          this.db.rollback();
          System.out.println("Rollback completado.");
          System.out.println("No se modifico la Base de datos");
      } catch (SQLException e_rb) {
          // Si hasta el rollback falla, informa este error crítico
          System.out.println("ERROR CRÍTICO: Falló el rollback.");
          e_rb.printStackTrace();
      }
      return false;
    } finally {
      try {
        if (sentencePerson != null) sentencePerson.close();
        if (sentenceCompany != null) sentenceCompany.close();
        if (sentenceEmployed != null) sentenceEmployed.close();
        if (sentenceUser != null) sentenceUser.close();
      } catch (SQLException e_close) {
          System.out.println("Error al cerrar statements: " + e_close.getMessage());
      }
      try {
        this.db.setAutoCommit(true);
      } catch (SQLException e_commit) {
        System.out.println("Error al restaurar auto-commit: " + e_commit.getMessage());
      }
    }

  }
}
