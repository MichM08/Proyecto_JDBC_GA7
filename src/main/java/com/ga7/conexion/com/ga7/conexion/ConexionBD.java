package com.ga7.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    // Datos de tu base de datos en XAMPP
    private static final String URL = "jdbc:mysql://localhost:3306/ga7_db";
    private static final String USER = "root";
    private static final String PASSWORD = ""; // En XAMPP suele estar vacío

    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            // Cargamos el driver que agregaste en el Paso 6
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Conexión exitosa a MySQL.");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
        return conexion;
    }
}
