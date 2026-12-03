package dao;

import conexion.ConexionBD;
import modelo.MarcaAsistencia;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AsistenciaDAO {

    public void insertarMarca(MarcaAsistencia marca) {
        String sql = "INSERT INTO marcas_asistencia "
                + "(tipo, marca_tiempo, metodo_marcado, coordenadas_gps, etiqueta_modificado) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, marca.getTipo());
            ps.setString(2, marca.getMarcaTiempo());
            ps.setString(3, marca.getMetodoMarcado());
            ps.setString(4, marca.getCoordenadasGps());
            ps.setString(5, marca.getEtiquetaModificado());

            ps.executeUpdate();
            System.out.println("[OK - CREATE] Inserción realizada: Evento de '"
                    + marca.getTipo() + "' registrado exitosamente.");

        } catch (SQLException e) {
            System.err.println("[ERROR - CREATE] No se pudo insertar el registro: " + e.getMessage());
        }
    }

    public List<MarcaAsistencia> consultarHistorialCronologico() {
        List<MarcaAsistencia> historial = new ArrayList<>();
        String sql = "SELECT id, tipo, marca_tiempo, metodo_marcado, coordenadas_gps, etiqueta_modificado "
                + "FROM marcas_asistencia ORDER BY id DESC";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MarcaAsistencia marca = new MarcaAsistencia(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("marca_tiempo"),
                        rs.getString("metodo_marcado"),
                        rs.getString("coordenadas_gps"),
                        rs.getString("etiqueta_modificado")
                );
                historial.add(marca);
            }

        } catch (SQLException e) {
            System.err.println("[ERROR - READ] No se pudo consultar el historial: " + e.getMessage());
        }
        return historial;
    }

    public void actualizarMarca(int idRegistro, String nuevoTipo, String nuevaHora) {
        String sql = "UPDATE marcas_asistencia "
                + "SET tipo = ?, marca_tiempo = ?, etiqueta_modificado = ? "
                + "WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, nuevoTipo);
            ps.setString(2, nuevaHora);
            ps.setString(3, "Modificado");
            ps.setInt(4, idRegistro);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("[OK - UPDATE] Actualización realizada: Registro #"
                        + idRegistro + " marcado como 'Modificado'.");
            }

        } catch (SQLException e) {
            System.err.println("[ERROR - UPDATE] No se pudo actualizar el registro: " + e.getMessage());
        }
    }

    public void eliminarMarca(int idRegistro) {
        String sql = "DELETE FROM marcas_asistencia WHERE id = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idRegistro);
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("[OK - DELETE] Eliminación realizada: Registro #"
                        + idRegistro + " borrado de la base de datos.");
            }

        } catch (SQLException e) {
            System.err.println("[ERROR - DELETE] No se pudo eliminar el registro: " + e.getMessage());
        }
    }
}
