# Instituto 
Mateo Andramunio

Proyecto de consola en Java para el taller de Programacion Orientada a Objetos (ESFOT). Es una ampliacion del proyecto de estudiantes y asignaturas. Ahora tiene inicio de sesion con usuario y contrasena, dos perfiles (ESTUDIANTE y PROFESOR) y registro de notas, usando Java, JDBC y MySQL.

## Que hace el programa

- Iniciar sesion con usuario y contrasena. La contrasena se guarda en la base con SHA2.
- El estudiante solo puede ver sus propias notas.
- El profesor puede ver los estudiantes y las asignaturas, registrar notas y ver todas las notas.
- Los dos perfiles pueden cerrar sesion.
- La nota debe estar entre 0 y 10. Una misma materia no se puede calificar dos veces al mismo estudiante.

## Requisitos

- Java 21
- MySQL 8.0.16 o superior (se uso XAMPP)
- MySQL Connector/J
- IntelliJ IDEA

## Estructura

- `src/conexiones/conectorMySQL.java`: conexion a la base de datos
- `src/Modelos/`: clases Estudiante, Asignatura, Usuario y Nota
- `src/dao/`: clases que consultan e insertan datos (EstudianteDAO, AsignaturaDAO, UsuarioDAO, NotaDAO)
- `src/Main.java`: login y menus por consola
- `sql/instituto.sql`: script con las tablas y datos de prueba

## Instalar el driver en IntelliJ

1. Abrir el proyecto en IntelliJ.
2. Ir a `File > Project Structure > Libraries`.
3. Dar clic en `+` y elegir `Java`.
4. Seleccionar el archivo `.jar` de MySQL Connector/J y aceptar.

## Crear la base de datos

1. Encender MySQL en XAMPP y abrir phpMyAdmin.
2. Ir a la pestana `Importar` o `SQL`.
3. Cargar o pegar el contenido de `sql/instituto.sql` y ejecutarlo.

El script crea la base `instituto` con las tablas estudiante, asignatura, usuarios y notas, y agrega datos de prueba.

## Variables de entorno

La conexion lee el usuario y la contrasena de MySQL desde variables de entorno, para no dejar credenciales en el codigo:

- `MYSQL_USER`
- `MYSQL_PASSWORD`

En IntelliJ se configuran en `Run > Edit Configurations > Environment variables`. Ejemplo con XAMPP:

`MYSQL_USER=root;MYSQL_PASSWORD=`

## Como ejecutar

1. Encender MySQL.
2. Configurar las variables de entorno.
3. Ejecutar la clase `Main`.
4. Iniciar sesion con una de las cuentas de prueba.

## Cuentas de prueba

| Usuario | Contrasena | Perfil |
|---|---|---|
| ana | ana123 | ESTUDIANTE |
| luis | luis123 | ESTUDIANTE |
| profesor | profe123 | PROFESOR |

Son datos ficticios solo para el taller.

## Pruebas realizadas

- Se inicio sesion como profesor y se registro una nota para Ana y otra para Luis.
- Se consultaron todas las notas como profesor y aparecieron las de los dos estudiantes.
- Las notas quedaron guardadas en la tabla `notas`, se comprobo en phpMyAdmin.