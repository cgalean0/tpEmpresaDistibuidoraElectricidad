package com.basededatos.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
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
    public void listarReclamos(Scanner scanner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'listarReclamos'");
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
