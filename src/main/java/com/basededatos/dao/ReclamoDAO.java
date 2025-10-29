package com.basededatos.dao;

import java.sql.Statement;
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
        Statement sentence = null;
        try{

            sentence = this.db.createStatement();
            set = sentence.executeQuery("SELECT * FROM Reclamo");
            while(set.next()){
                int nroReclamo = set.getInt("nro_reclamo");
                Date fecha = set.getDate("fecha");
                Date fechaRes = set.getDate("fecha_resolucion");
                int nroUsuario = set.getInt("nro_usuario");
                int codMotivo = set.getInt("cod_motivo");

                System.out.println("----------------------------------------");
                System.out.println("RECLAMO N°: " + nroReclamo + 
                   " | Usuario: " + nroUsuario + 
                   " | Motivo: " + codMotivo);
                System.out.println("Fecha de Creación: " + fecha);
                System.out.println("Fecha de Resolución: " + (fechaRes != null ? fechaRes : "PENDIENTE"));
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
