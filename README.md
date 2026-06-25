# Escoly (Escritorio)

Sistema de gestión escolar de escritorio desarrollado en Java con interfaz gráfica Swing.

## Roles

- **Administrativo:** Gestión completa de profesores, alumnos y tutores.
- **Profesor:** Consulta y modificación de los datos de su grupo asignado.
- **Tutor:** Acceso exclusivo a la información del alumno vinculado.

## Tecnologías

- Java (Swing)
- MySQL

## Base de datos

Ejecutar el archivo `Base de datos/sentencias.sql` para crear el esquema `DBEscoly` con las siguientes tablas:

| Tabla | Descripción |
| :--- | :--- |
| `Administrativos` | Usuarios con acceso total al sistema. |
| `Profesores` | Docentes con un grupo asignado. |
| `Alumnos` | Estudiantes vinculados a un profesor. |
| `Tutores` | Padres o responsables vinculados a un alumno. |

## Ejecución

1. Abrir el proyecto en NetBeans.
2. Ejecutar el archivo principal `ESCOLY.java`.
