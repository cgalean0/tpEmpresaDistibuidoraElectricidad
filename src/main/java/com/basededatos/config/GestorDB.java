package com.basededatos.config;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class GestorDB {
    private String url;
    private String user;
    private String passw;

    public GestorDB(String configFile) {
        try (InputStream input = Files.newInputStream(Paths.get(configFile))) {
            Properties prop = new Properties();
            prop.load(input);
            this.url = prop.getProperty("db.url");
            this.user = prop.getProperty("db.user");
            this.passw = prop.getProperty("db.password");
        } catch (Exception e) {
            System.out.println("Error al obtener las configuraciones de la db: " + e.getMessage());
        }
    }

    public Connection getConnection() throws SQLException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("ERROR CRITICO: ¡No se encontró la clase del Driver de MySQL!");
            e.printStackTrace();
            throw new SQLException("Driver class not found", e);
        }
        Connection conn = DriverManager.getConnection(this.url, this.user, this.passw);
        System.out.println("Connection Successful!!");
        return conn;
    }
}
