package cl.duoc.umitashouse.repository;

import cl.duoc.umitashouse.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;


public class CaballoRepository {
    private Connection coneLocal;

    public CaballoRepository() {
    }

    public boolean eliminarTransporte(int id_caballo) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                         DELETE FROM caballo
                         WHERE id_caballo=?
                         """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, id_caballo);
            int i = ps.executeUpdate();
            if(i==1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println( ex.getMessage() );
        }finally {
            coneLocal.close();
        }
        return resp;
    }
}
