package cl.duoc.umitashouse.repository;

import cl.duoc.umitashouse.model.Cuidador;
import cl.duoc.umitashouse.utils.Conexion;
import java.sql.*;
import java.util.ArrayList;

public class CuidadorRepository {
    public ArrayList<Cuidador> listar() throws SQLException {
        ArrayList<Cuidador> lista = new ArrayList<>();
        String sql = "SELECT * FROM cuidador ORDER BY nombre, rut";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Cuidador(rs.getString("rut"), rs.getString("nombre"),
                        rs.getString("telefono"), rs.getString("especialidad"), rs.getString("turno")));
            }
        }
        return lista;
    }

    public boolean guardar(Cuidador c) throws SQLException {
        String sql = "INSERT INTO cuidador (nombre, telefono, especialidad, turno, rut) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            completarDatos(ps, c);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean actualizar(Cuidador c) throws SQLException {
        String sql = "UPDATE cuidador SET nombre=?, telefono=?, especialidad=?, turno=? WHERE rut=?";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            completarDatos(ps, c);
            return ps.executeUpdate() == 1;
        }
    }

    private void completarDatos(PreparedStatement ps, Cuidador c) throws SQLException {
        ps.setString(1, c.getNombre());
        ps.setString(2, c.getTelefono());
        ps.setString(3, c.getEspecialidad());
        ps.setString(4, c.getTurno());
        ps.setString(5, c.getRut());
    }

    public boolean eliminar(String rut) throws SQLException {
        String sql = "DELETE FROM cuidador WHERE rut=?";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            return ps.executeUpdate() == 1;
        }
    }

    public int contarCaballos(String rut) throws SQLException {
        String sql = "SELECT COUNT(*) FROM caballo_retirado WHERE rut_cuidador=?";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }
}
