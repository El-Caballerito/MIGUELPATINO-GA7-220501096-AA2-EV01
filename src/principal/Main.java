        package principal;

import conexion.ConexionBD;
import dao.AsistenciaDAO;
import modelo.MarcaAsistencia;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("--- INICIANDO SIMULACION SISTEMA DE ASISTENCIA (JAVA JDBC) ---");

        ConexionBD.inicializarBaseDatos();
        AsistenciaDAO repositorio = new AsistenciaDAO();

        System.out.println("\nEjecutando Inserciones (CREATE)...");
        MarcaAsistencia marcaEntrada = new MarcaAsistencia(
                "Entrada",
                "2026-08-27 06:01:15",
                "Reconocimiento facial",
                "6.2442,-75.5812",
                "Normal"
        );
        MarcaAsistencia marcaAlmuerzo = new MarcaAsistencia(
                "Almuerzo",
                "2026-08-27 12:05:00",
                "Clave Personal",
                "6.2443,-75.5811",
                "Normal"
        );

        repositorio.insertarMarca(marcaEntrada);
        repositorio.insertarMarca(marcaAlmuerzo);

        System.out.println("\nEjecutando Consulta de Historial (READ)...");
        List<MarcaAsistencia> historialActual = repositorio.consultarHistorialCronologico();
        for (MarcaAsistencia reg : historialActual) {
            System.out.println("ID: " + reg.getId() + " | Evento: " + reg.getTipo()
                    + " | Hora: " + reg.getMarcaTiempo() + " | Estado: " + reg.getEtiquetaModificado());
        }

        if (!historialActual.isEmpty()) {
            System.out.println("\nEjecutando Actualizacion Administrativa (UPDATE)...");
            int idAModificar = historialActual.get(0).getId();
            repositorio.actualizarMarca(idAModificar, "Almuerzo", "2026-08-27 12:00:00");

            System.out.println("\nVerificando datos despues de actualizar:");
            List<MarcaAsistencia> historialActualizado = repositorio.consultarHistorialCronologico();
            for (MarcaAsistencia reg : historialActualizado) {
                if (reg.getId() == idAModificar) {
                    System.out.println("-> REGISTRO CAMBIADO: ID: " + reg.getId()
                            + " | Evento: " + reg.getTipo() + " | Hora: " + reg.getMarcaTiempo()
                            + " | Estado: " + reg.getEtiquetaModificado());
                }
            }
        }

        if (!historialActual.isEmpty()) {
            System.out.println("\nEjecutando Eliminacion de Registro (DELETE)...");
            int idAEliminar = historialActual.get(historialActual.size() - 1).getId();
            repositorio.eliminarMarca(idAEliminar);

            System.out.println("\nHistorial Final en Base de Datos:");
            List<MarcaAsistencia> historialFinal = repositorio.consultarHistorialCronologico();
            if (historialFinal.isEmpty()) {
                System.out.println("[Vacio] No quedan registros.");
            } else {
                for (MarcaAsistencia reg : historialFinal) {
                    System.out.println("ID: " + reg.getId() + " | Evento: " + reg.getTipo()
                            + " | Hora: " + reg.getMarcaTiempo());
                }
            }
        }
    }
}
