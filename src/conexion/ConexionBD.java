package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class ConexionBD {

    private static final String URL_JDBC = "jdbc:sqlite:gestion_asistencia.db";

    public static Connection obtenerConexion() throws SQLException {
        DriverManager.registerDriver(new org.sqlite.JDBC());
        return DriverManager.getConnection(URL_JDBC);
    }

    public static void inicializarBaseDatos() {
        String sqlCrearTabla = "CREATE TABLE IF NOT EXISTS marcas_asistencia ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT, "
                + "tipo TEXT NOT NULL, "
                + "marca_tiempo TEXT NOT NULL, "
                + "metodo_marcado TEXT NOT NULL, "
                + "coordenadas_gps TEXT NOT NULL, "
                + "etiqueta_modificado TEXT NOT NULL"
                + ");";

        try (Connection conexion = obtenerConexion();
             Statement sentencia = conexion.createStatement()) {
            sentencia.execute(sqlCrearTabla);
            System.out.println("[OK] Conexión JDBC establecida y tabla verificada.");
        } catch (SQLException e) {
            System.err.println("[ERROR] Fallo en la conexión JDBC: " + e.getMessage());
        }
    }
}
