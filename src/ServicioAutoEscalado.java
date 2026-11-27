public class ServicioAutoEscalado implements Observador {
    @Override
    public String getNombreMicroservicio() {
        return "ServicioAutoEscalado";
    }

    @Override
    public void actualizar(AlertaServidor alerta) {
        System.out.println("[Microservicio AutoEscalado] Aprovisionando nuevas instancias de contenedores para balancear carga en "
                + alerta.getNodoOrigen() + " (" + alerta.getDescripcion() + ").");
    }
}