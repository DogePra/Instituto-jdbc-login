package dao;

import Modelos.Usuario;
import conexiones.conectorMySQL;

import java.sql.*;

public class UsuarioDAO {
    private conectorMySQL mysql = new conectorMySQL();

    public Usuario login(String usuario, String contrasena) throws SQLException {
        String sql = "SELECT id, usuario, perfil, estudiante_id FROM usuarios WHERE usuario=? AND contrasena=SHA2(?,256)";
        try (Connection conexion = mysql.conectar();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, usuario);
            sentencia.setString(2, contrasena);
            try (ResultSet resultado = sentencia.executeQuery()) {
                if (resultado.next()) {
                    int id = resultado.getInt("id");
                    String user = resultado.getString("usuario");
                    String perfil = resultado.getString("perfil");
                    int estudianteId = resultado.getInt("estudiante_id");
                    return new Usuario(id, user, perfil, estudianteId);
                }
            }
        }
        return null;
    }
}
