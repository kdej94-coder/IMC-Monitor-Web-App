package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase MedicionDAO - Acceso a datos de mediciones de IMC en MySQL.
 * Forma parte del MODELO en la arquitectura MVC.
 */
public class MedicionDAO {

    public boolean guardar(Medicion m) throws SQLException {
        String sql = "INSERT INTO mediciones (usuario_id, peso, imc, categoria) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m.getUsuarioId());
            ps.setDouble(2, m.getPeso());
            ps.setDouble(3, m.getImc());
            ps.setString(4, m.getCategoria());
            return ps.executeUpdate() > 0;
        }
    }

    public List<Medicion> obtenerHistorial(int usuarioId) throws SQLException {
        List<Medicion> lista = new ArrayList<>();
        String sql = "SELECT * FROM mediciones WHERE usuario_id = ? ORDER BY fecha DESC";
        try (Connection con = ConexionDB.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Medicion m = new Medicion();
                m.setId(rs.getInt("id"));
                m.setUsuarioId(rs.getInt("usuario_id"));
                m.setPeso(rs.getDouble("peso"));
                m.setImc(rs.getDouble("imc"));
                m.setCategoria(rs.getString("categoria"));
                m.setFecha(rs.getString("fecha"));
                lista.add(m);
            }
        }
        return lista;
    }
}
