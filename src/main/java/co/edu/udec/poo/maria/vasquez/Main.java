package co.edu.udec.poo.maria.vasquez;

import co.edu.udec.poo.maria.vasquez.domain.model.Apoderado;
import co.edu.udec.poo.maria.vasquez.domain.model.Asignacion;
import co.edu.udec.poo.maria.vasquez.domain.model.Asistente;
import co.edu.udec.poo.maria.vasquez.domain.model.Chofer;
import co.edu.udec.poo.maria.vasquez.domain.model.Colegio;
import co.edu.udec.poo.maria.vasquez.domain.model.Contrato;
import co.edu.udec.poo.maria.vasquez.domain.model.Evento;
import co.edu.udec.poo.maria.vasquez.domain.model.Minibus;
import co.edu.udec.poo.maria.vasquez.domain.model.ModalidadServicio;
import co.edu.udec.poo.maria.vasquez.domain.model.Nino;
import co.edu.udec.poo.maria.vasquez.domain.model.Recorrido;
import co.edu.udec.poo.maria.vasquez.domain.model.Tarifa;
import co.edu.udec.poo.maria.vasquez.domain.model.Viaje;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Programa de prueba general del sistema de transporte escolar.
 * Ejecuta las operaciones principales de todas las clases del modelo.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("==============================================");
        System.out.println("       SISTEMA DE TRANSPORTE ESCOLAR");
        System.out.println("==============================================");

        LocalDate hoy = LocalDate.now();

        // 1. COLEGIO
        Colegio colegio = new Colegio(
                1, "Colegio San José", "Calle 10 # 20-30", "Privado"
        );
        colegio.registrarColegio();
        colegio.actualizarDatos(
                "Colegio San José", "Calle 10 # 20-30", "Privado"
        );

        // 2. NIÑOS
        Nino nino1 = new Nino(
                1, "Juan Pérez", 8, "Barrio Centro",
                LocalTime.of(6, 15), LocalTime.of(12, 30)
        );
        Nino nino2 = new Nino(
                2, "Laura Gómez", 10, "Barrio La Esperanza",
                LocalTime.of(6, 25), LocalTime.of(12, 40)
        );

        nino1.asignarColegio(colegio);
        colegio.agregarNino(nino2);
        nino2.actualizarDireccion("Barrio La Esperanza, Calle 5");
        nino1.setNombre("Juan Pérez");
        nino2.setEdad(10);

        // 3. APODERADO
        Apoderado apoderado = new Apoderado(
                1, "Carlos Pérez", "123456789", "3001234567",
                "carlos@email.com", "Barrio Centro"
        );
        apoderado.actualizarDatos(
                "3007654321", "carlos.perez@email.com", "Barrio Centro"
        );

        // 4. MODALIDAD DEL SERVICIO
        ModalidadServicio modalidad = new ModalidadServicio(
                1, "Mañana", "Servicio de recogida y regreso en jornada de mañana"
        );

        // 5. TARIFA
        Tarifa tarifa = new Tarifa(
                1, 250000, 10, "Descuento del 10 por ciento"
        );
        System.out.println("\n--- TARIFA ---");
        System.out.println("Valor base: $" + tarifa.getValorBase());
        System.out.println("Descuento: " + tarifa.getDescuento() + "%");
        System.out.println("Valor del descuento: $" + tarifa.aplicarDescuento());
        System.out.println("Precio final: $" + tarifa.calcularPrecio());
        tarifa.actualizarTarifa(250000, 10, "Descuento familiar");

        // 6. RECORRIDO
        Recorrido recorrido = new Recorrido(
                1, "Ruta Centro", "Centro", "Mañana", 12.5, 10
        );
        recorrido.agregarNino(nino1);
        recorrido.agregarNino(nino2);
        System.out.println("\n--- RECORRIDO ---");
        System.out.println("Nombre: " + recorrido.getNombre());
        System.out.println("Barrio: " + recorrido.getBarrio());
        System.out.println("Jornada: " + recorrido.getJornada());
        System.out.println("Distancia: " + recorrido.calcularDistancia() + " km");
        System.out.println("Niños asignados: " + recorrido.getNinos().size());
        System.out.println("Cupos disponibles: " + recorrido.consultarCupos());

        // 7. CONTRATO
        Contrato contrato = new Contrato(
                1, hoy.minusDays(5), hoy.plusMonths(6), "Pendiente", 0
        );
        contrato.setApoderado(apoderado);
        contrato.setTarifa(tarifa);
        contrato.setModalidadServicio(modalidad);
        contrato.agregarNino(nino1);
        contrato.agregarNino(nino2);
        contrato.agregarRecorrido(recorrido);
        contrato.crearContrato();

        System.out.println("\n--- CONTRATO ---");
        System.out.println("Contrato número: " + contrato.getId());
        System.out.println("Apoderado: " + contrato.getApoderado().getNombre());
        System.out.println("Fecha inicio: " + contrato.getFechaInicio());
        System.out.println("Fecha fin: " + contrato.getFechaFin());
        System.out.println("Estado: " + contrato.getEstado());
        System.out.println("Modalidad: " + contrato.getModalidadServicio().consultarModalidad());
        System.out.println("Jornadas disponibles: " + modalidad.listarJornadasDisponibles());
        System.out.println("Valor mensual: $" + contrato.calcularValor());
        System.out.println("¿Está vigente?: " + contrato.verificarVigencia());
        System.out.println("Niños en el contrato: " + contrato.getNinos().size());
        contrato.renovarContrato(hoy.plusMonths(7));

        // 8. PERSONAL: CHOFER Y ASISTENTE
        Chofer chofer = new Chofer(
                1, "Andrés Rodríguez", "987654321", "3101112233",
                "C2", true
        );
        Asistente asistente = new Asistente(
                1, "María López", "456789123", "3112223344", true
        );

        System.out.println("\n--- PERSONAL ---");
        System.out.println("Chofer: " + chofer.getNombre());
        System.out.println("¿Chofer disponible?: " + chofer.consultarDisponibilidad());
        chofer.actualizarDatos("3109998877", "C2");
        chofer.registrarInfraccion("Ninguna reportada");
        System.out.println("Infracciones registradas: " + chofer.getInfracciones());

        System.out.println("Asistente: " + asistente.getNombre());
        System.out.println("¿Asistente disponible?: " + asistente.consultarDisponibilidad());
        asistente.actualizarDatos("3118887766");
        asistente.registrarDesempeno("Buen desempeño y puntualidad");
        System.out.println("Evaluaciones: " + asistente.getEvaluacionesDesempeno());

        // 9. MINIBÚS
        Minibus minibus = new Minibus(
                1, "ABC123", 10, 15000, "Disponible"
        );
        System.out.println("\n--- MINIBÚS ---");
        System.out.println("Placa: " + minibus.getPlaca());
        System.out.println("Capacidad: " + minibus.getCapacidad());
        System.out.println("Kilometraje inicial: " + minibus.getKilometraje());
        System.out.println("¿Está disponible?: " + minibus.verificarDisponibilidad());

        // 10. ASIGNACIÓN
        Asignacion asignacion = new Asignacion(
                1, hoy, "Mañana", "Programada"
        );
        asignacion.setRecorrido(recorrido);
        asignacion.asignarMinibus(minibus);
        asignacion.asignarChofer(chofer);
        asignacion.asignarAsistente(asistente);

        System.out.println("\n--- ASIGNACIÓN ---");
        System.out.println("Asignación número: " + asignacion.getId());
        System.out.println("Fecha: " + asignacion.getFecha());
        System.out.println("Jornada: " + asignacion.getJornada());
        System.out.println("Recorrido: " + asignacion.getRecorrido().getNombre());
        System.out.println("Minibús: " + asignacion.getMinibus().getPlaca());
        System.out.println("Chofer: " + asignacion.getChofer().getNombre());
        System.out.println("Asistente: " + asignacion.getAsistente().getNombre());
        System.out.println("¿Asignación disponible?: " + asignacion.verificarDisponibilidad());

        // 11. VIAJE
        Viaje viaje = new Viaje(
                1, hoy, LocalTime.of(6, 0), LocalTime.of(7, 0),
                LocalTime.of(12, 30), 15000, 15012
        );
        viaje.setAsignacion(asignacion);

        // Registrar la salida del vehículo e iniciar el viaje.
        minibus.registrarSalida();
        viaje.iniciarViaje();

        System.out.println("\n--- VIAJE ---");
        System.out.println("Viaje número: " + viaje.getId());
        System.out.println("Fecha: " + viaje.getFecha());
        System.out.println("Hora de salida: " + viaje.getHoraSalida());
        System.out.println("Llegada al colegio: " + viaje.getHoraLlegadaColegio());
        System.out.println("Regreso a cochera: " + viaje.getHoraRegresoCochera());
        System.out.println("¿Viaje iniciado?: " + viaje.isIniciado());

        // 12. EVENTO
        Evento evento = new Evento(
                1, "Novedad", "Recogida de los niños realizada correctamente",
                hoy, LocalTime.of(6, 45), "Sin novedades"
        );
        evento.registrarEvento();
        viaje.registrarEvento(evento);

        System.out.println("\n--- EVENTO ---");
        System.out.println("Evento: " + evento.consultarEvento());
        System.out.println("Fecha: " + evento.getFecha());
        System.out.println("Hora: " + evento.getHora());
        System.out.println("Observaciones: " + evento.getObservaciones());
        evento.actualizarEvento(
                "Novedad", "Todos los niños llegaron al colegio",
                "Servicio realizado sin inconvenientes"
        );
        System.out.println("Evento actualizado: " + evento.consultarEvento());

        // Finalizar el viaje: actualiza el kilometraje y libera el minibús.
        viaje.finalizarViaje();

        System.out.println("\n--- CIERRE DEL VIAJE ---");
        System.out.println("Kilómetros recorridos: " + viaje.calcularKilometros() + " km");
        System.out.println("¿Viaje finalizado?: " + viaje.isFinalizado());
        System.out.println("Kilometraje actualizado del minibús: " + minibus.getKilometraje());
        System.out.println("Estado final del minibús: " + minibus.getEstado());

        // 13. CONSULTAS GENERALES Y OPERACIONES FINALES
        System.out.println("\n--- RESUMEN GENERAL ---");
        System.out.println("Colegio: " + colegio.getNombre());
        System.out.println("Niños registrados en el colegio: " + colegio.consultarNinos().size());
        System.out.println("Contratos del apoderado: " + apoderado.consultarContratos().size());
        System.out.println("Recorrido del primer niño: " + nino1.consultarRecorrido().getNombre());
        System.out.println("Asignaciones del minibús: " + minibus.getAsignaciones().size());
        System.out.println("Asignaciones del chofer: " + chofer.getAsignaciones().size());
        System.out.println("Asignaciones de la asistente: " + asistente.getAsignaciones().size());
        System.out.println("Viajes de la asignación: " + asignacion.getViajes().size());
        System.out.println("Eventos del viaje: " + viaje.getEventos().size());
        System.out.println("Niños registrados en el recorrido: " + recorrido.getNinos().size());

        // Ejemplo de cancelación de contrato (se muestra al final para no
        // alterar la consulta de vigencia realizada anteriormente).
        contrato.cancelarContrato();
        System.out.println("Estado del contrato después de cancelarlo: " + contrato.getEstado());

        System.out.println("\n==============================================");
        System.out.println("     EJECUCIÓN DEL SISTEMA FINALIZADA");
        System.out.println("==============================================");
    }
}
