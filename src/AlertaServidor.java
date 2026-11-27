public class AlertaServidor {
    private final String nodoOrigen;
    private final String tipoAlerta;
    private final String codigoSeveridad;
    private final String descripcion;

    public AlertaServidor(String nodoOrigen, String tipoAlerta, String codigoSeveridad, String descripcion) {
        this.nodoOrigen = nodoOrigen;
        this.tipoAlerta = tipoAlerta;
        this.codigoSeveridad = codigoSeveridad;
        this.descripcion = descripcion;
    }

    public String getNodoOrigen() { return nodoOrigen; }
    public String getTipoAlerta() { return tipoAlerta; }
    public String getCodigoSeveridad() { return codigoSeveridad; }
    public String getDescripcion() { return descripcion; }

    @Override
    public String toString() {
        return "[" + codigoSeveridad.toUpperCase() + " | " + tipoAlerta.toUpperCase() + "] "
                + "Nodo: " + nodoOrigen + " -> " + descripcion;
    }
}