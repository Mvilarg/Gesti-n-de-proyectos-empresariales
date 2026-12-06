package com.mycompany.gestion_de_proyectos.controlador;

import com.mycompany.gestion_de_proyectos.dao.ProyectoDAO;
import com.mycompany.gestion_de_proyectos.modelo.Proyecto;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProyectoControlador {

    private final ProyectoDAO proyectoDAO;

    public ProyectoControlador() {
        this.proyectoDAO = new ProyectoDAO();
    }

   
    public String registrarProyecto(String nombre, String descripcion, String estado, LocalDate fechaInicio, LocalDate fechaFin) {
        String errorValidacion = validarDatosProyecto(nombre, estado, fechaInicio, fechaFin);
        if (errorValidacion != null) {
            return errorValidacion;
        }

        String descLimpia = (descripcion == null || descripcion.trim().isEmpty()) ? null : descripcion.trim();
        Proyecto proy = new Proyecto(nombre.trim(), descLimpia, estado.trim().toUpperCase(), fechaInicio, fechaFin);

        try {
            boolean registrado = proyectoDAO.registrar(proy);
            return registrado ? "Proyecto registrado exitosamente." : "No se pudo registrar el proyecto.";
        } catch (SQLException e) {
            return "Error de base de datos al registrar proyecto: " + e.getMessage();
        }
    }

    
    public List<Proyecto> listarProyectos() {
        try {
            return proyectoDAO.listarTodos();
        } catch (SQLException e) {
            System.err.println("Error al listar proyectos: " + e.getMessage());
            return new ArrayList<>();
        }
    }


    public Proyecto buscarProyectoPorId(int id) {
        if (id <= 0) {
            return null;
        }
        try {
            return proyectoDAO.buscarPorId(id);
        } catch (SQLException e) {
            System.err.println("Error al buscar proyecto: " + e.getMessage());
            return null;
        }
    }

    
    public String actualizarProyecto(int id, String nombre, String descripcion, String estado, LocalDate fechaInicio, LocalDate fechaFin) {
        if (id <= 0) {
            return "Error: El ID del proyecto debe ser mayor a cero.";
        }
        String errorValidacion = validarDatosProyecto(nombre, estado, fechaInicio, fechaFin);
        if (errorValidacion != null) {
            return errorValidacion;
        }

        String descLimpia = (descripcion == null || descripcion.trim().isEmpty()) ? null : descripcion.trim();
        Proyecto proy = new Proyecto(id, nombre.trim(), descLimpia, estado.trim().toUpperCase(), fechaInicio, fechaFin);

        try {
            boolean actualizado = proyectoDAO.actualizar(proy);
            return actualizado ? "Proyecto actualizado correctamente." : "Error: No se encontró un proyecto con el ID " + id + ".";
        } catch (SQLException e) {
            return "Error de base de datos al actualizar proyecto: " + e.getMessage();
        }
    }

    
    public String eliminarProyecto(int id) {
        if (id <= 0) {
            return "Error: El ID del proyecto debe ser mayor a cero.";
        }

        try {
            boolean eliminado = proyectoDAO.eliminar(id);
            return eliminado ? "Proyecto eliminado correctamente." : "Error: No existe un proyecto con el ID " + id + ".";
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                return "Error: No se puede eliminar el proyecto porque tiene empleados asignados.";
            }
            return "Error de base de datos al eliminar proyecto: " + e.getMessage();
        }
    }

    
    private String validarDatosProyecto(String nombre, String estado, LocalDate fechaInicio, LocalDate fechaFin) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return "Error: El nombre del proyecto es obligatorio.";
        }
        if (estado == null) {
            return "Error: El estado del proyecto es obligatorio.";
        }
        String est = estado.trim().toUpperCase();
        if (!est.equals("PLANIFICADO") && !est.equals("EN_CURSO") && !est.equals("FINALIZADO")) {
            return "Error: El estado debe ser PLANIFICADO, EN_CURSO o FINALIZADO.";
        }
        if (fechaInicio != null && fechaFin != null && fechaFin.isBefore(fechaInicio)) {
            return "Error: La fecha de finalización no puede ser anterior a la fecha de inicio.";
        }
        return null;
    }
}
