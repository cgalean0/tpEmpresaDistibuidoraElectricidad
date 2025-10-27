package com.basededatos.dao;

import java.sql.Connection;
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
    public void elimarReclamo(Scanner scanner) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'elimarReclamo'");
    }

}
