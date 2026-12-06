
package com.mycompany.gestion_de_proyectos.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static String url = "jdbc:mysql://localhost:3306/ProyectoEmpresarial";
    private static String usuario = "";
    private static String clave = "";
    
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(url, usuario, clave);
    }
}
