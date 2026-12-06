
package com.mycompany.gestion_de_proyectos.dao;

import com.mycompany.gestion_de_proyectos.config.Conexion;
import com.mycompany.gestion_de_proyectos.modelo.Proyecto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProyectoDAO {
    
    public boolean registrar(Proyecto proy) throws SQLException {
        String sql = "INSERT INTO PROYECTOS (NOMBRE, DESCRIPCION, ESTADO, FECHA_INICIO, FECHA_FIN) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, proy.getNombre());
            ps.setString(2, proy.getDescripcion());
            ps.setString(3, proy.getEstado());
            
            if (proy.getFechaInicio() != null) {
                ps.setDate(4, Date.valueOf(proy.getFechaInicio()));
            } else {
                ps.setNull(4, Types.DATE);
            }
            
            if (proy.getFechaFin() != null) {
                ps.setDate(5, Date.valueOf(proy.getFechaFin()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            
            return ps.executeUpdate() > 0;
        }
    }

    
    public List<Proyecto> listarTodos() throws SQLException {
        List<Proyecto> lista = new ArrayList<>();
        String sql = "SELECT ID, NOMBRE, DESCRIPCION, ESTADO, FECHA_INICIO, FECHA_FIN FROM PROYECTOS";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                lista.add(mapearProyecto(rs));
            }
        }
        return lista;
    }

    
    public Proyecto buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID, NOMBRE, DESCRIPCION, ESTADO, FECHA_INICIO, FECHA_FIN FROM PROYECTOS WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapearProyecto(rs);
                }
            }
        }
        return null;
    }

    
    public boolean actualizar(Proyecto proy) throws SQLException {
        String sql = "UPDATE PROYECTOS SET NOMBRE = ?, DESCRIPCION = ?, ESTADO = ?, FECHA_INICIO = ?, FECHA_FIN = ? WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, proy.getNombre());
            ps.setString(2, proy.getDescripcion());
            ps.setString(3, proy.getEstado());
            
            if (proy.getFechaInicio() != null) {
                ps.setDate(4, Date.valueOf(proy.getFechaInicio()));
            } else {
                ps.setNull(4, Types.DATE);
            }
            
            if (proy.getFechaFin() != null) {
                ps.setDate(5, Date.valueOf(proy.getFechaFin()));
            } else {
                ps.setNull(5, Types.DATE);
            }
            
            ps.setInt(6, proy.getId());
            
            return ps.executeUpdate() > 0;
        }
    }

   
    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM PROYECTOS WHERE ID = ?";
        
        try (Connection con = Conexion.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    
    private Proyecto mapearProyecto(ResultSet rs) throws SQLException {
        Date sqlInicio = rs.getDate("FECHA_INICIO");
        Date sqlFin = rs.getDate("FECHA_FIN");
        
        LocalDate inicio = (sqlInicio != null) ? sqlInicio.toLocalDate() : null;
        LocalDate fin = (sqlFin != null) ? sqlFin.toLocalDate() : null;
        
        return new Proyecto(
            rs.getInt("ID"),
            rs.getString("NOMBRE"),
            rs.getString("DESCRIPCION"),
            rs.getString("ESTADO"),
            inicio,
            fin
        );
    }
    
    
}
