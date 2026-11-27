public class Main {
    public static void main(String[] args) {

        BusEventosServidor bus = new BusEventosServidor();

        // instanciamos los microservicios de contingencia
        Observador autoEscalado = new ServicioAutoEscalado();
        Observador respaldoDisco = new ServicioRespaldoDisco();
        Observador guardiaOps = new ServicioGuardiaOps();
        Observador telemetria = new ServicioTelemetriaLogs();

        // suscripciones indexadas por categoria de alerta critica
        bus.suscribir("CPU_ALTA", autoEscalado);
        bus.suscribir("CPU_ALTA", guardiaOps);
        bus.suscribir("CPU_ALTA", telemetria);

        bus.suscribir("MEMORIA_INSUFICIENTE", autoEscalado);
        bus.suscribir("MEMORIA_INSUFICIENTE", guardiaOps);
        bus.suscribir("MEMORIA_INSUFICIENTE", telemetria);

        bus.suscribir("FALLO_DISCO", respaldoDisco);
        bus.suscribir("FALLO_DISCO", guardiaOps);

        // 1. Alerta de CPU al 90%: la reciben AutoEscalado, GuardiaOps y Telemetria (RespaldoDisco no)
        bus.publicarAlerta(new AlertaServidor(
                "SRV-WEB-01",
                "CPU_ALTA",
                "SEV-2",
                "CPU al 90% sostenido durante los ultimos 2 minutos"
        ));

        // 2. Alerta de Memoria Insuficiente con fallo simulado en Telemetria:
        // Telemetria lanza excepcion, el bus la aisla y AutoEscalado + GuardiaOps ejecutan igual
        bus.publicarAlerta(new AlertaServidor(
                "SRV-API-03",
                "MEMORIA_INSUFICIENTE",
                "SEV-1",
                "Memoria Insuficiente (96% RAM ocupada) - FALLO_BASE_LOGS"
        ));

        // 3. Alerta de Fallo de Disco: solo la reciben RespaldoDisco y GuardiaOps
        bus.publicarAlerta(new AlertaServidor(
                "SRV-DB-02",
                "FALLO_DISCO",
                "SEV-1",
                "Fallo de Disco detectado en arreglo RAID /dev/sdb"
        ));

        // 4. Desuscribimos dinamicamente GuardiaOps de CPU_ALTA y publicamos nueva incidencia
        System.out.println("\n--- Desuscribiendo ServicioGuardiaOps de alertas CPU_ALTA ---");
        bus.desuscribir("CPU_ALTA", guardiaOps);

        bus.publicarAlerta(new AlertaServidor(
                "SRV-WEB-02",
                "CPU_ALTA",
                "SEV-3",
                "CPU al 91% por pico de trafico"
        ));
    }
}