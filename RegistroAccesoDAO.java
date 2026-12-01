package src.dao;

import src.conexion.ConexionBD;
import src.modelo.RegistroAcceso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegistroAccesoDAO {

    private String obtenerEstadoUsuario(Connection cn, int idUsuario) throws SQLException {
        String sql = "SELECT estado FROM usuarios WHERE id_usuario = ?";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("estado");
                }
            }
        }
        return null;
    }

    public boolean registrar(RegistroAcceso r) {
        String sql = "INSERT INTO accesos (id_usuario, id_area, metodo, fecha, hora, resultado) VALUES (?, ?, ?, CURDATE(), CURTIME(), ?)";

        try (Connection cn = ConexionBD.getConexion()) {
            String estadoUsuario = obtenerEstadoUsuario(cn, r.getIdUsuario());

            if (estadoUsuario == null) {
                System.out.println("-> Rechazado: El Usuario ID " + r.getIdUsuario() + " no existe en el sistema.");
                return false;
            }

            boolean esActivo = "Activo".equalsIgnoreCase(estadoUsuario) || "Activa".equalsIgnoreCase(estadoUsuario);
            String resultadoAcceso = esActivo ? "Autorizado" : "Denegado";

            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setInt(1, r.getIdUsuario());
                ps.setInt(2, r.getIdArea());
                ps.setString(3, r.getMetodo() != null ? r.getMetodo() : "Huella");
                ps.setString(4, resultadoAcceso);

                int filas = ps.executeUpdate();
                if (filas > 0) {
                    System.out.println("-> Acceso evaluado como: [" + resultadoAcceso + "]");
                    return true;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al procesar registro de acceso: " + e.getMessage());
        }

        return false;
    }

    public List<RegistroAcceso> obtenerHistorial() {
        List<RegistroAcceso> lista = new ArrayList<>();
        String sql = "SELECT id_acceso, id_usuario, id_area, metodo, fecha FROM accesos ORDER BY id_acceso DESC";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                RegistroAcceso r = new RegistroAcceso(
                    rs.getInt("id_acceso"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_area"),
                    rs.getString("metodo"),
                    rs.getTimestamp("fecha")
                );
                lista.add(r);
            }

        } catch (SQLException e) {
            System.err.println("Error al consultar bitácora de accesos: " + e.getMessage());
        }

        return lista;
    }

    /**
     * Obtiene únicamente los registros pertenecientes a un ID de usuario específico
     */
    public List<RegistroAcceso> obtenerPorUsuario(int idUsuario) {
        List<RegistroAcceso> lista = new ArrayList<>();
        String sql = "SELECT id_acceso, id_usuario, id_area, metodo, fecha FROM accesos WHERE id_usuario = ? ORDER BY id_acceso DESC";

        try (Connection cn = ConexionBD.getConexion();
             PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    RegistroAcceso r = new RegistroAcceso(
                        rs.getInt("id_acceso"),
                        rs.getInt("id_usuario"),
                        rs.getInt("id_area"),
                        rs.getString("metodo"),
                        rs.getTimestamp("fecha")
                    );
                    lista.add(r);
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al filtrar por usuario: " + e.getMessage());
        }

        return lista;
    }
}