
package com.mycompany.gestion_de_proyectos.dao;
import com.mycompany.gestion_de_proyectos.config.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import com.mycompany.gestion_de_proyectos.modelo.Empleado;

public class EmpleadoDAO {
    
    
  public boolean registrar(Empleado emp) throws SQLException {
        String sql = "INSERT INTO EMPLEADOS (NOMBRE, CORREO, CARGO) VALUES (?, ?, ?)";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());
            ps.setString(3, emp.getCargo());
            
            return ps.executeUpdate() == 1;
        }
    }
    
  public List<Empleado> listarTodos() throws SQLException {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT ID, NOMBRE, CORREO, CARGO FROM EMPLEADOS";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Empleado emp = new Empleado(
                    rs.getInt("ID"),
                    rs.getString("NOMBRE"),
                    rs.getString("CORREO"),
                    rs.getString("CARGO")
                );
                lista.add(emp);
            }
        }
        return lista;
    }  
  
  public Empleado buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID, NOMBRE, CORREO, CARGO FROM EMPLEADOS WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Empleado(
                        rs.getInt("ID"),
                        rs.getString("NOMBRE"),
                        rs.getString("CORREO"),
                        rs.getString("CARGO")
                    );
                }
            }
        }
        return null;
    }
  
  public boolean actualizar(Empleado emp) throws SQLException {
        String sql = "UPDATE EMPLEADOS SET NOMBRE = ?, CORREO = ?, CARGO = ? WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getCorreo());
            ps.setString(3, emp.getCargo());
            ps.setInt(4, emp.getId());
            
            return ps.executeUpdate() > 0;
        }
    }
  
  public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM EMPLEADOS WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            return ps.executeUpdate() > 0;
        }
    }
  
}
