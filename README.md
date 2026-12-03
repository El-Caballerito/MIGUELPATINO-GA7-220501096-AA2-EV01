# Sistema de Gestión de Asistencia (GA7-220501096-AA2-EV01)
## Repositorio Remoto
* **GitHub:** https://github.com/El-Caballerito/MIGUELPATINO-GA7-220501096-AA2-EV01.git

## Estructura del Proyecto
* `src/conexion`: Gestión de conexión JDBC (`ConexionBD.java`).
* `src/modelo`: Entidad de dominio (`MarcaAsistencia.java`).
* `src/dao`: Operaciones CRUD completas (`AsistenciaDAO.java`).
* `src/principal`: Clase ejecutable de pruebas (`Main.java`).
* `lib/`: Drivers JDBC requeridos (`sqlite-jdbc-3.45.1.0.jar`, `slf4j-api-1.7.36.jar`).
* `docs/`: Artefactos previos de diseño (Diagrama de clases, componentes e Historias de Usuario).

## Estándar de Codificación Aplicado
Se siguen las convenciones oficiales de **Oracle Java Code Conventions**:
* **Paquetes:** minúsculas (`conexion`, `modelo`, `dao`, `principal`).
* **Clases:** `PascalCase` (`MarcaAsistencia`, `AsistenciaDAO`).
* **Métodos y variables:** `camelCase` (`insertarMarca`, `marcaTiempo`).
* **Documentación:** Comentarios estructurados en formato **Javadoc**.
