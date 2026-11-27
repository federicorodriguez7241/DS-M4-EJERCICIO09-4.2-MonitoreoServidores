- Diseño de Software - Módulo 4
- Ejercitación 4.E.2 - Patrón Observer
Ejercicio 9: Motor Asíncrono de Eventos para Monitoreo de Servidores
Contexto del problema:
Una infraestructura distribuida simulada requiere un bus de eventos centralizado donde diferentes microservicios se registran para escuchar alertas críticas de sistema (como "CPU al 90%", "Memoria Insuficiente" o "Fallo de Disco") y ejecutar acciones de contingencia de forma desacoplada.

Objetivo de aprendizaje:
Diseñar un reto avanzado que combine el patrón Observer con un bus de eventos centralizado, gestión de tipos de mensajes y control eficiente de suscripciones bajo alta concurrencia.

Requisitos funcionales:

Permitir que los nodos del sistema publiquen eventos estructurados conteniendo un código de severidad y un cuerpo de datos descriptivo.

Despachar el evento publicado exclusivamente a los observadores que se hayan registrado para escuchar esa categoría específica de incidencia.

Restricciones técnicas:

El bus de eventos debe gestionar estructuras de datos indexadas por tipo de alerta para optimizar el enrutamiento de los mensajes.

La implementación debe ser robusta ante excepciones lanzadas por observadores individuales para evitar que un fallo en un oyente interrumpa la notificación a los demás componentes.
***
# Lógica y Funcionamiento del Programa:
Para resolver este ejercicio apliqué el patrón Observer combinado con un bus de eventos centralizado (Event Bus) indexado por categoría de alerta, logrando enrutamiento selectivo, seguridad concurrente y aislamiento ante fallos en tiempo de ejecución.

- Clase AlertaServidor: Representa el evento estructurado e inmutable emitido por los nodos de infraestructura, incluyendo el servidor de origen, el tipo de alerta, el código de severidad y el cuerpo descriptivo del incidente.

- Interfaz Observador: Define el contrato común actualizar(AlertaServidor alerta) y getNombreMicroservicio() mediante el cual cada microservicio recibe las alertas de su interés.

- Clase BusEventosServidor: Actúa como punto centralizado de enrutamiento. Administra las suscripciones en un ConcurrentHashMap<String, List<Observador>> respaldado por CopyOnWriteArrayList, indexando los oyentes por tipo de alerta para despachar los mensajes de forma directa y segura ante modificaciones concurrentes. Dentro de publicarAlerta(), cada llamada a actualizar() está protegida por un bloque try-catch individual que aísla excepciones de observadores con fallos sin detener la ejecución del resto de los microservicios.

- Clases ServicioAutoEscalado, ServicioRespaldoDisco, ServicioGuardiaOps y ServicioTelemetriaLogs: Son los microservicios observadores concretos. Cada uno reacciona únicamente a las categorías en las que fue suscrito, y ServicioTelemetriaLogs simula una caída controlada para validar la tolerancia a fallos del bus.

- Clase Main: En la prueba suscribí los distintos microservicios a "CPU_ALTA", "MEMORIA_INSUFICIENTE" y "FALLO_DISCO", publiqué alertas verificando el despacho selectivo, provoqué un fallo aislado en uno de los observadores para comprobar que los demás completan su contingencia y finalmente desuscribí un servicio dinámicamente.
***
# Ejecucion por consola
![Ejercicio9.png](Ejercicio9.png)