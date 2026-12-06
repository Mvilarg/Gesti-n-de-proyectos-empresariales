
package com.mycompany.gestion_de_proyectos.controlador;

import com.mycompany.gestion_de_proyectos.dao.EmpleadoDAO;
import com.mycompany.gestion_de_proyectos.modelo.Empleado;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class EmpleadoControlador {
   private final EmpleadoDAO empleadoDAO;

    public EmpleadoControlador() {
        this.empleadoDAO = new EmpleadoDAO();
    }

 
    public String registrarEmpleado(String nombre, String correo, String cargo) {
        if (esTextoVacio(nombre) || esTextoVacio(correo) || esTextoVacio(cargo)) {
            return "Error: El nombre, correo y cargo son obligatorios.";
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            return "Error: El formato del correo electrónico no es válido.";
        }

        Empleado emp = new Empleado(nombre.trim(), correo.trim(), cargo.trim());

        try {
            boolean registrado = empleadoDAO.registrar(emp);
            return registrado ? "Empleado registrado exitosamente." : "No se pudo registrar el empleado.";
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                return "Error: Ya existe un empleado registrado con ese correo electrónico.";
            }
            return "Error de base de datos al registrar empleado: " + e.getMessage();
        }
    }

  
    public List<Empleado> listarEmpleados() {
        try {
            return empleadoDAO.listarTodos();
        } catch (SQLException e) {
            System.err.println("Error al listar empleados: " + e.getMessage());
            return new ArrayList<>();
        }
    }

 
    public Empleado buscarEmpleadoPorId(int id) {
        if (id <= 0) {
            return null;
        }
        try {
            return empleadoDAO.buscarPorId(id);
        } catch (SQLException e) {
            System.err.println("Error al buscar empleado: " + e.getMessage());
            return null;
        }
    }


    public String actualizarEmpleado(int id, String nombre, String correo, String cargo) {
        if (id <= 0) {
            return "Error: El ID del empleado debe ser mayor a cero.";
        }
        if (esTextoVacio(nombre) || esTextoVacio(correo) || esTextoVacio(cargo)) {
            return "Error: El nombre, correo y cargo son obligatorios.";
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            return "Error: El formato del correo electrónico no es válido.";
        }

        Empleado emp = new Empleado(id, nombre.trim(), correo.trim(), cargo.trim());

        try {
            boolean actualizado = empleadoDAO.actualizar(emp);
            return actualizado ? "Empleado actualizado correctamente." : "Error: No se encontró un empleado con el ID " + id + ".";
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                return "Error: El correo ingresado ya pertenece a otro empleado.";
            }
            return "Error de base de datos al actualizar empleado: " + e.getMessage();
        }
    }


    public String eliminarEmpleado(int id) {
        if (id <= 0) {
            return "Error: El ID del empleado debe ser mayor a cero.";
        }

        try {
            boolean eliminado = empleadoDAO.eliminar(id);
            return eliminado ? "Empleado eliminado correctamente." : "Error: No existe un empleado con el ID " + id + ".";
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                return "Error: No se puede eliminar el empleado porque tiene asignaciones activas en proyectos.";
            }
            return "Error de base de datos al eliminar empleado: " + e.getMessage();
        }
    }

    
    private boolean esTextoVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }
}
