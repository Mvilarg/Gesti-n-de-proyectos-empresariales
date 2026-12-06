
package com.mycompany.gestion_de_proyectos.controlador;

import com.mycompany.gestion_de_proyectos.dao.AsignacionDAO;
import com.mycompany.gestion_de_proyectos.dao.EmpleadoDAO;
import com.mycompany.gestion_de_proyectos.dao.ProyectoDAO;
import com.mycompany.gestion_de_proyectos.modelo.EmpleadoProyecto;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AsignacionControlador {
    private final AsignacionDAO asignacionDAO;
    private final EmpleadoDAO empleadoDAO;
    private final ProyectoDAO proyectoDAO;

    public AsignacionControlador() {
        this.asignacionDAO = new AsignacionDAO();
        this.empleadoDAO = new EmpleadoDAO();
        this.proyectoDAO = new ProyectoDAO();
    }

    
    public String asignarEmpleadoAProyecto(int empleadoId, int proyectoId, String rol, LocalDate fechaAsignacion, double horasSemanales) {
        if (empleadoId <= 0 || proyectoId <= 0) {
            return "Error: Los IDs de empleado y proyecto deben ser mayores a cero.";
        }
        if (rol == null || rol.trim().isEmpty()) {
            return "Error: El rol del empleado en el proyecto es obligatorio.";
        }
        if (fechaAsignacion == null) {
            return "Error: La fecha de asignación es obligatoria.";
        }
        if (horasSemanales <= 0 || horasSemanales > 40) {
            return "Error: Las horas semanales deben ser mayores a 0 y no superar las 40 horas.";
        }

        try {
     
            if (empleadoDAO.buscarPorId(empleadoId) == null) {
                return "Error: No existe ningún empleado con el ID " + empleadoId + ".";
            }
            if (proyectoDAO.buscarPorId(proyectoId) == null) {
                return "Error: No existe ningún proyecto con el ID " + proyectoId + ".";
            }

            EmpleadoProyecto ep = new EmpleadoProyecto(empleadoId, proyectoId, rol.trim(), fechaAsignacion, horasSemanales);
            boolean asignado = asignacionDAO.asignar(ep);
            return asignado ? "Empleado asignado al proyecto exitosamente." : "No se pudo realizar la asignación.";

        } catch (SQLException e) {
            // Regla 8: Clave primaria compuesta duplicada
            if (e.getErrorCode() == 1062) {
                return "Error: Este empleado ya se encuentra asignado a dicho proyecto.";
            }
            return "Error de base de datos al asignar empleado: " + e.getMessage();
        }
    }


    public List<EmpleadoProyecto> consultarIntegrantesProyecto(int proyectoId) {
        if (proyectoId <= 0) {
            return new ArrayList<>();
        }
        try {
            return asignacionDAO.consultarIntegrantesPorProyecto(proyectoId);
        } catch (SQLException e) {
            System.err.println("Error al consultar integrantes del proyecto: " + e.getMessage());
            return new ArrayList<>();
        }
    }


    public List<EmpleadoProyecto> consultarProyectosEmpleado(int empleadoId) {
        if (empleadoId <= 0) {
            return new ArrayList<>();
        }
        try {
            return asignacionDAO.consultarProyectosPorEmpleado(empleadoId);
        } catch (SQLException e) {
            System.err.println("Error al consultar proyectos del empleado: " + e.getMessage());
            return new ArrayList<>();
        }
    }

    
    public String modificarAsignacion(int empleadoId, int proyectoId, String nuevoRol, double nuevasHoras) {
        if (empleadoId <= 0 || proyectoId <= 0) {
            return "Error: Los IDs de empleado y proyecto deben ser mayores a cero.";
        }
        if (nuevoRol == null || nuevoRol.trim().isEmpty()) {
            return "Error: El nuevo rol no puede estar vacío.";
        }
        if (nuevasHoras <= 0 || nuevasHoras > 40) {
            return "Error: Las horas semanales deben ser mayores a 0 y no superar las 40 horas.";
        }

        EmpleadoProyecto ep = new EmpleadoProyecto();
        ep.setEmpleadoId(empleadoId);
        ep.setProyectoId(proyectoId);
        ep.setRol(nuevoRol.trim());
        ep.setHorasSemanales(nuevasHoras);

        try {
            boolean modificado = asignacionDAO.modificarAsignacion(ep);
            return modificado
                    ? "Asignación actualizada correctamente."
                    : "Error: No existe una asignación activa para ese empleado en ese proyecto.";
        } catch (SQLException e) {
            return "Error de base de datos al modificar asignación: " + e.getMessage();
        }
    }

  
    public String retirarEmpleadoDeProyecto(int empleadoId, int proyectoId) {
        if (empleadoId <= 0 || proyectoId <= 0) {
            return "Error: Los IDs de empleado y proyecto deben ser mayores a cero.";
        }

        try {
            boolean retirado = asignacionDAO.retirarEmpleado(empleadoId, proyectoId);
            return retirado
                    ? "Empleado retirado del proyecto correctamente (los registros históricos se mantienen intactos)."
                    : "Error: No se puede eliminar una asignación que no existe.";
        } catch (SQLException e) {
            return "Error de base de datos al retirar empleado: " + e.getMessage();
        }
    }
}
