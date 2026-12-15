package conexiones;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conectorMySQL {
    private String url="jdbc:mysql://127.0.0.1:3306/instituto";
    private String usuario = System.getenv("MYSQL_USER");
    private String contrasena=System.getenv("MYSQL_PASSWORD");


    public  Connection conectar() throws java.sql.SQLException{
        Connection conexion ;
        conexion= DriverManager.getConnection(url,usuario,contrasena);
        return  conexion;
    }

}
