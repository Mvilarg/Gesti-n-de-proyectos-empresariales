
package com.mycompany.gestion_de_proyectos.dao;
import com.mycompany.gestion_de_proyectos.config.Conexion;
import com.mycompany.gestion_de_proyectos.modelo.EmpleadoProyecto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsignacionDAO {
    
    public boolean asignar(EmpleadoProyecto ep) throws SQLException {
        String sql = "INSERT INTO EMPLEADO_PROYECTO (EMPLEADO_ID, PROYECTO_ID, ROL, FECHA_ASIGNACION, HORAS_SEMANALES) "
                   + "VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, ep.getEmpleadoId());
            ps.setInt(2, ep.getProyectoId());
            ps.setString(3, ep.getRol());
            ps.setDate(4, Date.valueOf(ep.getFechaAsignacion()));
            ps.setDouble(5, ep.getHorasSemanales());
            
            return ps.executeUpdate() > 0;
        }
    }

   
    public List<EmpleadoProyecto> consultarIntegrantesPorProyecto(int proyectoId) throws SQLException {
        List<EmpleadoProyecto> lista = new ArrayList<>();
        String sql = "SELECT ep.EMPLEADO_ID, ep.PROYECTO_ID, e.NOMBRE AS NOMBRE_EMPLEADO, e.CARGO, "
                   + "ep.ROL, ep.FECHA_ASIGNACION, ep.HORAS_SEMANALES "
                   + "FROM EMPLEADO_PROYECTO ep "
                   + "INNER JOIN EMPLEADOS e ON ep.EMPLEADO_ID = e.ID "
                   + "WHERE ep.PROYECTO_ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, proyectoId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    EmpleadoProyecto ep = new EmpleadoProyecto();
                    ep.setEmpleadoId(rs.getInt("EMPLEADO_ID"));
                    ep.setProyectoId(rs.getInt("PROYECTO_ID"));
                    // Combinamos nombre y cargo para cumplir RF-08 sin modificar el modelo
                    ep.setNombreEmpleado(rs.getString("NOMBRE_EMPLEADO") + " (" + rs.getString("CARGO") + ")");
                    ep.setRol(rs.getString("ROL"));
                    ep.setFechaAsignacion(rs.getDate("FECHA_ASIGNACION").toLocalDate());
                    ep.setHorasSemanales(rs.getDouble("HORAS_SEMANALES"));
                    
                    lista.add(ep);
                }
            }
        }
        return lista;
    }

  
    public List<EmpleadoProyecto> consultarProyectosPorEmpleado(int empleadoId) throws SQLException {
        List<EmpleadoProyecto> lista = new ArrayList<>();
        String sql = "SELECT ep.EMPLEADO_ID, ep.PROYECTO_ID, p.NOMBRE AS NOMBRE_PROYECTO, "
                   + "ep.ROL, ep.FECHA_ASIGNACION, ep.HORAS_SEMANALES "
                   + "FROM EMPLEADO_PROYECTO ep "
                   + "INNER JOIN PROYECTOS p ON ep.PROYECTO_ID = p.ID "
                   + "WHERE ep.EMPLEADO_ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, empleadoId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    EmpleadoProyecto ep = new EmpleadoProyecto();
                    ep.setEmpleadoId(rs.getInt("EMPLEADO_ID"));
                    ep.setProyectoId(rs.getInt("PROYECTO_ID"));
                    ep.setNombreProyecto(rs.getString("NOMBRE_PROYECTO"));
                    ep.setRol(rs.getString("ROL"));
                    ep.setFechaAsignacion(rs.getDate("FECHA_ASIGNACION").toLocalDate());
                    ep.setHorasSemanales(rs.getDouble("HORAS_SEMANALES"));
                    
                    lista.add(ep);
                }
            }
        }
        return lista;
    }


    public boolean modificarAsignacion(EmpleadoProyecto ep) throws SQLException {
        String sql = "UPDATE EMPLEADO_PROYECTO SET ROL = ?, HORAS_SEMANALES = ? "
                   + "WHERE EMPLEADO_ID = ? AND PROYECTO_ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, ep.getRol());
            ps.setDouble(2, ep.getHorasSemanales());
            ps.setInt(3, ep.getEmpleadoId());
            ps.setInt(4, ep.getProyectoId());
            
            return ps.executeUpdate() > 0;
        }
    }


    public boolean retirarEmpleado(int empleadoId, int proyectoId) throws SQLException {
        String sql = "DELETE FROM EMPLEADO_PROYECTO WHERE EMPLEADO_ID = ? AND PROYECTO_ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, empleadoId);
            ps.setInt(2, proyectoId);
            
            return ps.executeUpdate() > 0;
        }
    }
    
}
