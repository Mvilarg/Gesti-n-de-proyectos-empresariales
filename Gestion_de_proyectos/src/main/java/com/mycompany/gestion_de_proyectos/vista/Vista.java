
package com.mycompany.gestion_de_proyectos.vista;

import com.mycompany.gestion_de_proyectos.controlador.AsignacionControlador;
import com.mycompany.gestion_de_proyectos.controlador.EmpleadoControlador;
import com.mycompany.gestion_de_proyectos.controlador.ProyectoControlador;
import com.mycompany.gestion_de_proyectos.modelo.Empleado;
import com.mycompany.gestion_de_proyectos.modelo.EmpleadoProyecto;
import com.mycompany.gestion_de_proyectos.modelo.Proyecto;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Vista {
    
    private final Scanner scanner;
    private final EmpleadoControlador empleadoCtrl;
    private final ProyectoControlador proyectoCtrl;
    private final AsignacionControlador asignacionCtrl;

    public Vista() {
        this.scanner = new Scanner(System.in);
        this.empleadoCtrl = new EmpleadoControlador();
        this.proyectoCtrl = new ProyectoControlador();
        this.asignacionCtrl = new AsignacionControlador();
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println("   GESTIÓN DE PROYECTOS EMPRESARIALES");
            System.out.println("==========================================");
            System.out.println("1. Gestión de Empleados");
            System.out.println("2. Gestión de Proyectos");
            System.out.println("3. Gestión de Asignaciones");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> menuEmpleados();
                case 2 -> menuProyectos();
                case 3 -> menuAsignaciones();
                case 0 -> System.out.println("Saliendo del sistema...");
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // ==================== SUBMENÚ EMPLEADOS ====================
    private void menuEmpleados() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE EMPLEADOS ---");
            System.out.println("1. Registrar empleado ");
            System.out.println("2. Listar todos los empleados");
            System.out.println("3. Buscar empleado por ID ");
            System.out.println("4. Actualizar empleado");
            System.out.println("5. Eliminar empleado ");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Correo: ");
                    String correo = scanner.nextLine();
                    System.out.print("Cargo: ");
                    String cargo = scanner.nextLine();
                    System.out.println(empleadoCtrl.registrarEmpleado(nombre, correo, cargo));
                }
                case 2 -> {
                    List<Empleado> lista = empleadoCtrl.listarEmpleados();
                    if (lista.isEmpty()) {
                        System.out.println("No hay empleados registrados.");
                    } else {
                        lista.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    int id = leerEntero("ID del empleado a buscar: ");
                    Empleado emp = empleadoCtrl.buscarEmpleadoPorId(id);
                    System.out.println(emp != null ? emp : "Empleado no encontrado o ID inválido.");
                }
                case 4 -> {
                    int id = leerEntero("ID del empleado a actualizar: ");
                    System.out.print("Nuevo nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Nuevo correo: ");
                    String correo = scanner.nextLine();
                    System.out.print("Nuevo cargo: ");
                    String cargo = scanner.nextLine();
                    System.out.println(empleadoCtrl.actualizarEmpleado(id, nombre, correo, cargo));
                }
                case 5 -> {
                    int id = leerEntero("ID del empleado a eliminar: ");
                    System.out.println(empleadoCtrl.eliminarEmpleado(id));
                }
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ==================== SUBMENÚ PROYECTOS ====================
    private void menuProyectos() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE PROYECTOS ---");
            System.out.println("1. Registrar proyecto");
            System.out.println("2. Listar todos los proyectos");
            System.out.println("3. Buscar proyecto por ID ");
            System.out.println("4. Actualizar proyecto");
            System.out.println("5. Eliminar proyecto");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> {
                    System.out.print("Nombre del proyecto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Descripción (opcional, Enter para omitir): ");
                    String desc = scanner.nextLine();
                    System.out.print("Estado (PLANIFICADO / EN_CURSO / FINALIZADO): ");
                    String estado = scanner.nextLine();
                    LocalDate inicio = leerFechaOpcional("Fecha de inicio (AAAA-MM-DD, Enter para omitir): ");
                    LocalDate fin = leerFechaOpcional("Fecha de fin (AAAA-MM-DD, Enter para omitir): ");
                    System.out.println(proyectoCtrl.registrarProyecto(nombre, desc, estado, inicio, fin));
                }
                case 2 -> {
                    List<Proyecto> lista = proyectoCtrl.listarProyectos();
                    if (lista.isEmpty()) {
                        System.out.println("No hay proyectos registrados.");
                    } else {
                        lista.forEach(System.out::println);
                    }
                }
                case 3 -> {
                    int id = leerEntero("ID del proyecto a buscar: ");
                    Proyecto proy = proyectoCtrl.buscarProyectoPorId(id);
                    System.out.println(proy != null ? proy : "Proyecto no encontrado o ID inválido.");
                }
                case 4 -> {
                    int id = leerEntero("ID del proyecto a actualizar: ");
                    System.out.print("Nuevo nombre: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Nueva descripción (opcional, Enter para omitir): ");
                    String desc = scanner.nextLine();
                    System.out.print("Nuevo estado (PLANIFICADO / EN_CURSO / FINALIZADO): ");
                    String estado = scanner.nextLine();
                    LocalDate inicio = leerFechaOpcional("Nueva fecha de inicio (AAAA-MM-DD, Enter para omitir): ");
                    LocalDate fin = leerFechaOpcional("Nueva fecha de fin (AAAA-MM-DD, Enter para omitir): ");
                    System.out.println(proyectoCtrl.actualizarProyecto(id, nombre, desc, estado, inicio, fin));
                }
                case 5 -> {
                    int id = leerEntero("ID del proyecto a eliminar: ");
                    System.out.println(proyectoCtrl.eliminarProyecto(id));
                }
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ==================== SUBMENÚ ASIGNACIONES ====================
    private void menuAsignaciones() {
        int opcion;
        do {
            System.out.println("\n--- GESTIÓN DE ASIGNACIONES ---");
            System.out.println("1. Asignar empleado a proyecto");
            System.out.println("2. Consultar integrantes de un proyecto");
            System.out.println("3. Consultar proyectos de un empleado");
            System.out.println("4. Modificar rol y horas de una asignación");
            System.out.println("5. Retirar empleado de un proyecto");
            System.out.println("0. Volver al menú principal");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> {
                    int empId = leerEntero("ID del empleado: ");
                    int proyId = leerEntero("ID del proyecto: ");
                    System.out.print("Rol en el proyecto: ");
                    String rol = scanner.nextLine();
                    LocalDate fechaAsig = leerFechaObligatoria("Fecha de asignación (AAAA-MM-DD): ");
                    double horas = leerDecimal("Horas semanales (1 - 40): ");
                    System.out.println(asignacionCtrl.asignarEmpleadoAProyecto(empId, proyId, rol, fechaAsig, horas));
                }
                case 2 -> {
                    int proyId = leerEntero("ID del proyecto: ");
                    List<EmpleadoProyecto> integrantes = asignacionCtrl.consultarIntegrantesProyecto(proyId);
                    if (integrantes.isEmpty()) {
                        System.out.println("Este proyecto no tiene integrantes asignados o el ID no existe.");
                    } else {
                        for (EmpleadoProyecto ep : integrantes) {
                            System.out.println("ID Emp: " + ep.getEmpleadoId()
                                    + " | Empleado/Cargo: " + ep.getNombreEmpleado()
                                    + " | Rol: " + ep.getRol()
                                    + " | Horas/sem: " + ep.getHorasSemanales()
                                    + " | Desde: " + ep.getFechaAsignacion());
                        }
                    }
                }
                case 3 -> {
                    int empId = leerEntero("ID del empleado: ");
                    List<EmpleadoProyecto> proyectos = asignacionCtrl.consultarProyectosEmpleado(empId);
                    if (proyectos.isEmpty()) {
                        System.out.println("Este empleado no tiene proyectos asignados o el ID no existe.");
                    } else {
                        for (EmpleadoProyecto ep : proyectos) {
                            System.out.println("ID Proy: " + ep.getProyectoId()
                                    + " | Proyecto: " + ep.getNombreProyecto()
                                    + " | Rol: " + ep.getRol()
                                    + " | Horas/sem: " + ep.getHorasSemanales()
                                    + " | Desde: " + ep.getFechaAsignacion());
                        }
                    }
                }
                case 4 -> {
                    int empId = leerEntero("ID del empleado: ");
                    int proyId = leerEntero("ID del proyecto: ");
                    System.out.print("Nuevo rol: ");
                    String nuevoRol = scanner.nextLine();
                    double nuevasHoras = leerDecimal("Nuevas horas semanales (1 - 40): ");
                    System.out.println(asignacionCtrl.modificarAsignacion(empId, proyId, nuevoRol, nuevasHoras));
                }
                case 5 -> {
                    int empId = leerEntero("ID del empleado: ");
                    int proyId = leerEntero("ID del proyecto: ");
                    System.out.println(asignacionCtrl.retirarEmpleadoDeProyecto(empId, proyId));
                }
                case 0 -> {}
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    // ==================== MÉTODOS AUXILIARES ====================
    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }

    private double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número válido.");
            }
        }
    }

    private LocalDate leerFechaObligatoria(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                return LocalDate.parse(scanner.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha inválido. Use AAAA-MM-DD (ejemplo: 2026-12-06).");
            }
        }
    }

    private LocalDate leerFechaOpcional(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            if (entrada.isEmpty()) {
                return null;
            }
            try {
                return LocalDate.parse(entrada);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de fecha inválido. Use AAAA-MM-DD o presione Enter para omitir.");
            }
        }
    }
    
}
