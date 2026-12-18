package com.mycompany.avefresca.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/avefresca";
    private static final String USUARIO = "root";
    private static final String CLAVE = "";
    
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
    
    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                if(!conn.isClosed()) {
                    conn.close();
                }
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexion!");
            }
        }
    }
    
    
}
