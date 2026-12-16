package cl.duoc.umitashouse.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    public static Connection abrir() throws SQLException {
        String url = System.getenv().getOrDefault("UMITAS_URL", "jdbc:mysql://localhost:3306/umitas_house");
        String usuario = System.getenv().getOrDefault("UMITAS_USUARIO", "root");
        String clave = System.getenv().getOrDefault("UMITAS_CLAVE", "");
        return DriverManager.getConnection(url, usuario, clave);
    }
}
