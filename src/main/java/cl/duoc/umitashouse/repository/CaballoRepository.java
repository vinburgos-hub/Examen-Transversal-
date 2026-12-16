package cl.duoc.umitashouse.repository;

import cl.duoc.umitashouse.model.*;
import cl.duoc.umitashouse.utils.Conexion;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class CaballoRepository {
    public ArrayList<Caballo_Retirado> listar() throws SQLException {
        ArrayList<Caballo_Retirado> lista = new ArrayList<>();
        // LEFT JOIN permite ver también las fichas antiguas que aún no tienen cuidador.
        String sql = """
                SELECT h.*, c.nombre AS nombre_cuidador, c.telefono, c.especialidad, c.turno
                FROM caballo_retirado h LEFT JOIN cuidador c ON h.rut_cuidador = c.rut
                ORDER BY h.codigo_caballo
                """;
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(leerCaballo(rs));
            }
        }
        return lista;
    }

    private Caballo_Retirado leerCaballo(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo_caballo");
        String nombre = rs.getString("nombre");
        int edad = rs.getInt("edad_anios");
        double peso = rs.getDouble("peso_kg");
        LocalDate fecha = rs.getDate("fecha_ingreso").toLocalDate();
        String salud = rs.getString("estado_salud");
        String tipo = rs.getString("tipo");
        Caballo_Retirado caballo;
        if ("TERAPIA".equals(tipo)) {
            caballo = new Caballo_Terapia(codigo, nombre, edad, peso, fecha, salud,
                    rs.getString("nivel_docilidad"), rs.getInt("horas_max_sesion"));
        } else if ("CRIA".equals(tipo)) {
            caballo = new Caballo_Cria(codigo, nombre, edad, peso, fecha, salud,
                    rs.getString("pedigri_certificado"), rs.getInt("numero_crias"));
        } else if ("RETIRO_PASIVO".equals(tipo)) {
            caballo = new Caballo_Retiro_Pasivo(codigo, nombre, edad, peso, fecha, salud,
                    rs.getString("nivel_movilidad"), rs.getBoolean("requiere_medicacion"));
        } else {
            throw new SQLException("Tipo de retiro desconocido en " + codigo);
        }
        caballo.setEstado(rs.getString("estado_establo"));
        String rut = rs.getString("rut_cuidador");
        if (rut != null) {
            caballo.setCuidador(new Cuidador(rut, rs.getString("nombre_cuidador"),
                    rs.getString("telefono"), rs.getString("especialidad"), rs.getString("turno")));
        }
        return caballo;
    }

    public boolean guardar(Caballo_Retirado c) throws SQLException {
        String sql = """
                INSERT INTO caballo_retirado
                (nombre, edad_anios, peso_kg, fecha_ingreso, estado_salud, estado_establo,
                 rut_cuidador, tipo, nivel_docilidad, horas_max_sesion, pedigri_certificado,
                 numero_crias, nivel_movilidad, requiere_medicacion, codigo_caballo)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            completarDatos(ps, c);
            return ps.executeUpdate() == 1;
        }
    }

    public boolean actualizar(Caballo_Retirado c) throws SQLException {
        String sql = """
                UPDATE caballo_retirado SET nombre=?, edad_anios=?, peso_kg=?, fecha_ingreso=?,
                    estado_salud=?, estado_establo=?, rut_cuidador=?, tipo=?, nivel_docilidad=?,
                    horas_max_sesion=?, pedigri_certificado=?, numero_crias=?, nivel_movilidad=?,
                    requiere_medicacion=? WHERE codigo_caballo=?
                """;
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            completarDatos(ps, c);
            return ps.executeUpdate() == 1;
        }
    }

    private void completarDatos(PreparedStatement ps, Caballo_Retirado c) throws SQLException {
        ps.setString(1, c.getNombre());
        ps.setInt(2, c.getEdad());
        ps.setDouble(3, c.getPeso());
        ps.setDate(4, Date.valueOf(c.getFecha_ingreso()));
        ps.setString(5, c.getEstado_salud());
        ps.setString(6, c.getEstado());
        ps.setString(7, c.getCuidador().getRut());
        ps.setString(8, c.getTipo());
        // Solo el par de columnas del tipo elegido debe tener datos.
        ps.setNull(9, Types.VARCHAR);
        ps.setNull(10, Types.INTEGER);
        ps.setNull(11, Types.VARCHAR);
        ps.setNull(12, Types.INTEGER);
        ps.setNull(13, Types.VARCHAR);
        ps.setNull(14, Types.BOOLEAN);
        if (c instanceof Caballo_Terapia t) {
            ps.setString(9, t.getNivel_docilidad());
            ps.setInt(10, t.getHoras_max_ses_diaria());
        } else if (c instanceof Caballo_Cria cria) {
            ps.setString(11, cria.getPedigriCertificado());
            ps.setInt(12, cria.getNumeroCriasRegistradas());
        } else if (c instanceof Caballo_Retiro_Pasivo p) {
            ps.setString(13, p.getNivelMovilidad());
            ps.setBoolean(14, p.isRequiereMedicacion());
        }
        ps.setString(15, c.getId());
    }

    public boolean eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM caballo_retirado WHERE codigo_caballo=?";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            return ps.executeUpdate() == 1;
        }
    }

    public int contarTerapia() throws SQLException {
        String sql = "SELECT COUNT(*) FROM caballo_retirado WHERE tipo='TERAPIA'";
        try (Connection con = Conexion.abrir();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return rs.getInt(1);
        }
    }
}

