public class ServicioTelemetriaLogs implements Observador {
    @Override
    public String getNombreMicroservicio() {
        return "ServicioTelemetriaLogs";
    }

    @Override
    public void actualizar(AlertaServidor alerta) {
        // simulamos una excepcion inesperada cuando el cuerpo contiene la marca de fallo
        if (alerta.getDescripcion().contains("FALLO_BASE_LOGS")) {
            throw new RuntimeException("Conexion rechazada por el cluster de almacenamiento de logs.");
        }
        System.out.println("[Microservicio Telemetria] Incidencia indexada en historial -> ["
                + alerta.getTipoAlerta() + "] " + alerta.getNodoOrigen() + ": " + alerta.getDescripcion());
    }
}