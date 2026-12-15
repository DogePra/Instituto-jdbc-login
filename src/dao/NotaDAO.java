package dao;

import Modelos.Nota;
import Modelos.Usuario;
import conexiones.conectorMySQL;

import java.sql.*;

public class NotaDAO {
    private conectorMySQL mysql = new conectorMySQL();

    public void insertarNota(Nota nota, Usuario usuario) throws SQLException {
        if (!usuario.getPerfil().equals("PROFESOR")) {
            System.out.println("Acceso denegado");
            return;
        }
        double valor = nota.getCalificacion();
        if (!(valor >= 0 && valor <= 10)) {
            System.out.println("Calificacion incorrecta");
            return;
        }
        String sql = "insert into notas (estudiante_id, asignatura_id, profesor_id, calificacion) values (?,?,?,?)";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, nota.getEstudianteId());
            sentencia.setInt(2, nota.getAsignaturaId());
            sentencia.setInt(3, usuario.getId());
            sentencia.setDouble(4, nota.getCalificacion());
            int filas = sentencia.executeUpdate();
            System.out.println("Notas registradas: " + filas);
        }
    }

    public void consultarMisNotas(Usuario usuario) throws SQLException {
        if (!usuario.getPerfil().equals("ESTUDIANTE")) {
            System.out.println("Acceso denegado");
            return;
        }
        String sql = "select a.nombre, n.calificacion from notas n join asignatura a on n.asignatura_id = a.id where n.estudiante_id = ?";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, usuario.getEstudianteId());
            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    System.out.println(
                            resultado.getString("nombre") + " | " +
                            resultado.getDouble("calificacion")
                    );
                }
            }
        }
    }

    public void consultarTodasNotas(Usuario usuario) throws SQLException {
        if (!usuario.getPerfil().equals("PROFESOR")) {
            System.out.println("Acceso denegado");
            return;
        }
        String sql = "select e.nombre, e.apellido, a.nombre as asignatura, n.calificacion from notas n join estudiante e on n.estudiante_id = e.id join asignatura a on n.asignatura_id = a.id";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                System.out.println(
                        resultado.getString("nombre") + " " +
                        resultado.getString("apellido") + " | " +
                        resultado.getString("asignatura") + " | " +
                        resultado.getDouble("calificacion")
                );
            }
        }
    }
}
