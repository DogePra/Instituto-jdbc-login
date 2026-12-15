package dao;

import Modelos.Asignatura;
import conexiones.conectorMySQL;

import java.sql.*;

public class AsignaturaDAO {
    private conectorMySQL mysql = new conectorMySQL();
    public void consultarAsignaturas(){
        String sql="select*from asignatura;";
        try {
            Connection conexion= mysql.conectar();
            Statement ser = conexion.createStatement();
            ResultSet resultado=ser.executeQuery(sql);
            while (resultado.next()){
                System.out.println(
                        resultado.getInt("id")+"|"+
                        resultado.getString("codigo")+"|"+
                        resultado.getString("nombre")+"|"+
                        resultado.getInt("creditos")+"|"+
                        resultado.getInt("horas")
                );
            }
            conexion.close();
            ser.close();
            resultado.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void insertarAsignatura(Asignatura asignatura){
        String sql="insert into asignatura"+"(codigo,nombre,creditos,horas)"+
                "values (?,?,?,?)";
        try {
            Connection  conexion = mysql.conectar();
            PreparedStatement ser = conexion.prepareStatement(sql);
            ser.setString(1,asignatura.getCodigo());
            ser.setString(2,asignatura.getNombre());
            ser.setInt(3,asignatura.getCreditos());
            ser.setInt(4,asignatura.getHoras());
            ser.executeUpdate();
            ser.close();
            conexion.close();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }


    }

}
