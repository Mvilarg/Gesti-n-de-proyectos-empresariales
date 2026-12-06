# Sistema de Gestión de Proyectos Empresariales

Aplicación de consola desarrollada en **Java** (Maven) integrada con **MySQL** mediante **JDBC**, implementada bajo una arquitectura en capas (**MVC + DAO**) para administrar empleados, proyectos y asignaciones laborales.

## Estructura del Proyecto

* **`SQL/`**: Contiene el script DDL para crear la base de datos `ProyectoEmpresarial` y sus tablas (`EMPLEADOS`, `PROYECTOS`, `EMPLEADO_PROYECTO`).
* **`Gestion_de_proyectos/`**: Proyecto Java Maven organizado en los paquetes `config`, `modelo`, `dao`, `controlador` y `vista`.

## Requisitos Previos

* Java JDK 21 o superior (probado en JDK 26).
* Apache Maven.
* Servidor MySQL 8.0 o superior.

## Instalación y Ejecución

1. **Montar la base de datos:**
   Ejecuta el script ubicado dentro de la carpeta `SQL/` en tu servidor MySQL para generar la base de datos y sus restricciones.

2. **Configurar credenciales:**
   Abre `Gestion_de_proyectos/src/main/java/com/mycompany/gestion_de_proyecots/config/Conexion.java` y verifica que `URL`, `USER` y `PASSWORD` coincidan con tu entorno local de MySQL.

3. **Compilar y ejecutar:**
   Abre la carpeta `Gestion_de_proyectos` en Apache NetBeans (o desde terminal con Maven), descarga las dependencias (`mysql-connector-j`) y ejecuta la clase principal `Gestion_de_proyecots`.

## Funcionalidades Principales

* **Empleados:** Registro, consulta general o por ID, actualización y eliminación protegida ante asignaciones activas.
* **Proyectos:** Registro, listado, búsqueda, edición y control de estados (`PLANIFICADO`, `EN_CURSO`, `FINALIZADO`) y coherencia de fechas.
* **Asignaciones:** Vinculación empleado-proyecto con validación de horas semanales (`1–40`), consulta cruzada de integrantes/proyectos, modificación de rol y retiro sin pérdida de datos históricos.