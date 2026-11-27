public class ServicioRespaldoDisco implements Observador {
    @Override
    public String getNombreMicroservicio() {
        return "ServicioRespaldoDisco";
    }

    @Override
    public void actualizar(AlertaServidor alerta) {
        System.out.println("[Microservicio Respaldo Disco] Montando volumen de contingencia y migrando snapshots desde "
                + alerta.getNodoOrigen() + " (" + alerta.getDescripcion() + ").");
    }
}