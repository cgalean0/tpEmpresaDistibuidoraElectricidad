package com.basededatos.dao;

import java.sql.Statement;
import java.sql.Time;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
/**
 * Clase java la cual implementa el acceso a la base de datos
 * Mediante a la consulta a la lista de reclamos
 */
public class ReclamoDAO {
    private Connection db;
    public ReclamoDAO(Connection db) {
        this.db = db;
    }
    /**
     * Método el cual nos permite ver el listado de reclamos
     * de un usuario del servicio.
     */
    public boolean listarReclamos(Scanner scanner) {

        ResultSet set = null;
        PreparedStatement sentence = null;
        PreparedStatement checkUser = null;
        int usuario;
        try{

            System.out.println("Porfavor ingrese el numero del usuario del cual listar sus reclamos: ");
            usuario = scanner.nextInt();
            scanner.nextLine();
            String sqlCheck = "SELECT 1 FROM Usuario WHERE nro_usuario = ?";
            checkUser = this.db.prepareStatement(sqlCheck);
            checkUser.setInt(1, usuario);
            ResultSet userSet = checkUser.executeQuery();

            if (!userSet.next()) { 
            System.out.println("El número de usuario ingresado no existe.");
            return false;
            }

            userSet.close();
            checkUser.close();

            String sqlUsuario = ("SELECT r.nro_reclamo,r.fecha,r.hora,r.fecha_resolucion,r.nro_usuario,r.cod_motivo,COUNT(re.nro_rellamado) AS cant_rellamados\n" + //
                                "FROM Reclamo r\n" + //
                                "LEFT JOIN Rellamado re ON r.nro_reclamo = re.nro_reclamo WHERE r.nro_usuario = ? \n" + //
                                "GROUP BY r.nro_reclamo,r.fecha,r.hora,r.fecha_resolucion,r.nro_usuario,r.cod_motivo");

            sentence = this.db.prepareStatement(sqlUsuario);
            sentence.setInt(1, usuario);
            if(sentence.equals(null)){
                throw new SQLException("nro de usuario invalido");
            }
            set = sentence.executeQuery();

            while(set.next()){
                int nroReclamo = set.getInt("nro_reclamo");
                Date fecha = set.getDate("fecha");
                Date fechaRes = set.getDate("fecha_resolucion");
                int nroUsuario = set.getInt("nro_usuario");
                int codMotivo = set.getInt("cod_motivo");
                Time hora = set.getTime("hora");
                int cantRellamados = set.getInt("cant_rellamados");

                System.out.println("----------------------------------------");
                System.out.println("RECLAMO N°: " + nroReclamo + 
                   " | Usuario: " + nroUsuario + 
                   " | Motivo: " + codMotivo);
                System.out.println("Fecha de Creación: " + fecha);
                System.out.println("Hora en la que se realizo el reclamo: " + hora);
                System.out.println("Cantidad de rellamados que tuvo: " + cantRellamados);
                System.out.println("Fecha de Resolución: " + (fechaRes != null ? fechaRes : "PENDIENTE"));
                System.out.println("----------------------------------------");
            }
            return true;
        }catch(SQLException e){
            System.out.println("Ocurrio un error al listar los reclamos: " + e.getMessage());
            return false;
        } finally{
            try {
                if (sentence != null) {
                    sentence.close();
                }
                if(set != null){
                    set.close();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

    /**
     * Metodo que nos permite eliminar un reclamo.
     * precondition el reclamo debe existir en la base de datos.
     * post condicion el reclamo se elimina
     */
    public boolean elimarReclamo(Scanner scanner) {
        PreparedStatement sentenceReclam = null;
        Long idReclamo;
        try {
            System.out.println("Por favor ingrese el ID del reclamo a eliminar:");
            idReclamo = scanner.nextLong();

            String sqlReclamo = "DELETE FROM Reclamo WHERE nro_reclamo = ?";
            sentenceReclam = this.db.prepareStatement(sqlReclamo);
            sentenceReclam.setLong(1, idReclamo);
            int filasAfectadas = sentenceReclam.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Reclamo eliminado Correctamente.");
            } else {
                System.out.println("Error al eliminar el reclamo.");
                throw new SQLException("nro_reclamo no encontrado");
            }
            return true;
        } catch (SQLException e) {
            System.out.println("Ocurrio un error al eliminar un reclamo: " + e.getMessage());
            return false;
        } finally {
            try {
                if (sentenceReclam != null) {
                    sentenceReclam.close();
                }
            } catch (Exception e) {
                e.getMessage();
            }
        }
    }

}
