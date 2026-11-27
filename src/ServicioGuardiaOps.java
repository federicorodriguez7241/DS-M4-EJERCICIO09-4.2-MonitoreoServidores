public class ServicioGuardiaOps implements Observador {
    @Override
    public String getNombreMicroservicio() {
        return "ServicioGuardiaOps";
    }

    @Override
    public void actualizar(AlertaServidor alerta) {
        System.out.println("[Microservicio Guardia DevOps] Enviando alerta de severidad "
                + alerta.getCodigoSeveridad() + " al equipo de guardia -> Nodo: "
                + alerta.getNodoOrigen() + " | Detalle: " + alerta.getDescripcion());
    }
}