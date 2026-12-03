CREATE TABLE IF NOT EXISTS marcas_asistencia (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    tipo TEXT NOT NULL,
    marca_tiempo TEXT NOT NULL,
    metodo_marcado TEXT NOT NULL,
    coordenadas_gps TEXT NOT NULL,
    etiqueta_modificado TEXT NOT NULL
);


INSERT INTO marcas_asistencia (tipo, marca_tiempo, metodo_marcado, coordenadas_gps, etiqueta_modificado)
VALUES ('Entrada', '2026-08-27 06:01:15', 'Reconocimiento facial', '6.2442,-75.5812', 'Normal');
