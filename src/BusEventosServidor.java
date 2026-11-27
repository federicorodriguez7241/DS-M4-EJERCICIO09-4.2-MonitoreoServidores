import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

public class BusEventosServidor {
    // estructura indexada por tipo de alerta para enrutamiento directo y seguro en concurrencia
    private final Map<String, List<Observador>> suscriptoresPorAlerta;

    public BusEventosServidor() {
        this.suscriptoresPorAlerta = new ConcurrentHashMap<>();
    }

    public void suscribir(String tipoAlerta, Observador observador) {
        if (tipoAlerta == null || tipoAlerta.trim().isEmpty() || observador == null) {
            return;
        }
        String clave = tipoAlerta.trim().toUpperCase();
        suscriptoresPorAlerta.putIfAbsent(clave, new CopyOnWriteArrayList<>());

        List<Observador> lista = suscriptoresPorAlerta.get(clave);
        if (!lista.contains(observador)) {
            lista.add(observador);
        }
    }

    public void desuscribir(String tipoAlerta, Observador observador) {
        if (tipoAlerta == null || tipoAlerta.trim().isEmpty() || observador == null) {
            return;
        }
        String clave = tipoAlerta.trim().toUpperCase();
        List<Observador> lista = suscriptoresPorAlerta.get(clave);
        if (lista != null) {
            lista.remove(observador);
        }
    }

    public void publicarAlerta(AlertaServidor alerta) {
        if (alerta == null || alerta.getTipoAlerta() == null) {
            return;
        }

        String clave = alerta.getTipoAlerta().trim().toUpperCase();
        System.out.println("\n[Bus Eventos Infraestructura] Publicando -> " + alerta.toString());

        List<Observador> oyentes = suscriptoresPorAlerta.get(clave);
        if (oyentes == null || oyentes.isEmpty()) {
            System.out.println("[Bus Eventos Infraestructura] Sin microservicios suscritos para '" + clave + "'.");
            return;
        }

        for (Observador microservicio : oyentes) {
            try {
                microservicio.actualizar(alerta);
            } catch (Exception e) {
                // aislamiento de fallos: la excepcion de un oyente no bloquea el envio al resto
                System.out.println("[Bus Eventos - FALLO AISLADO] Error en '"
                        + microservicio.getNombreMicroservicio() + "' al procesar alerta de "
                        + alerta.getNodoOrigen() + " -> Motivo: " + e.getMessage());
            }
        }
    }
}