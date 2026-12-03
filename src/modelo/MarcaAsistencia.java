package modelo;

public class MarcaAsistencia {

    private int id;
    private String tipo;
    private String marcaTiempo;
    private String metodoMarcado;
    private String coordenadasGps;
    private String etiquetaModificado;

    public MarcaAsistencia() {
    }

    public MarcaAsistencia(String tipo, String marcaTiempo, String metodoMarcado,
                           String coordenadasGps, String etiquetaModificado) {
        this.tipo = tipo;
        this.marcaTiempo = marcaTiempo;
        this.metodoMarcado = metodoMarcado;
        this.coordenadasGps = coordenadasGps;
        this.etiquetaModificado = etiquetaModificado;
    }

    public MarcaAsistencia(int id, String tipo, String marcaTiempo, String metodoMarcado,
                           String coordenadasGps, String etiquetaModificado) {
        this.id = id;
        this.tipo = tipo;
        this.marcaTiempo = marcaTiempo;
        this.metodoMarcado = metodoMarcado;
        this.coordenadasGps = coordenadasGps;
        this.etiquetaModificado = etiquetaModificado;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getMarcaTiempo() { return marcaTiempo; }
    public void setMarcaTiempo(String marcaTiempo) { this.marcaTiempo = marcaTiempo; }

    public String getMetodoMarcado() { return metodoMarcado; }
    public void setMetodoMarcado(String metodoMarcado) { this.metodoMarcado = metodoMarcado; }

    public String getCoordenadasGps() { return coordenadasGps; }
    public void setCoordenadasGps(String coordenadasGps) { this.coordenadasGps = coordenadasGps; }

    public String getEtiquetaModificado() { return etiquetaModificado; }
    public void setEtiquetaModificado(String etiquetaModificado) { this.etiquetaModificado = etiquetaModificado; }
}
