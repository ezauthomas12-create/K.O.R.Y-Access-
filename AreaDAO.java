package src.dao;

import src.conexion.ConexionBD;
import src.modelo.Area;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AreaDAO {

    public List<Area> obtenerTodas() {
        List<Area> lista = new ArrayList<>();
        String sql = "SELECT id_area, nombre, ubicacion FROM areas";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Area a = new Area(
                    rs.getInt("id_area"),
                    rs.getString("nombre"),
                    rs.getString("ubicacion")
                );
                lista.add(a);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar áreas: " + e.getMessage());
        }

        return lista;
    }

    public boolean insertar(Area a) {
        String sql = "INSERT INTO areas (nombre, ubicacion) VALUES (?, ?)";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, a.getNombreArea());
            ps.setString(2, a.getUbicacion());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error al insertar área: " + e.getMessage());
            return false;
        }
    }
}