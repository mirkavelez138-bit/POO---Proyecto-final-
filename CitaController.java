package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.CitaMedica;
import ec.edu.espol.proyecto.model.Medico;
import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.CitaView;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class CitaController {
    private CitaView view;
    private PerfilUsuario perfilActual;

    public CitaController(PerfilUsuario perfilActual) {
        this.view = new CitaView();
        this.perfilActual = perfilActual;

        // GARANTÍA: Aseguramos que existan los médicos de prueba en el perfil si está vacío
        if (this.perfilActual.getMisMedicos().isEmpty()) {
            this.perfilActual.getMisMedicos().add(new Medico("M-01", "Dr. Carlos Mendoza", "Pediatría", "+593 98 765 4321", "c.mendoza@medicalnet.com", "Consultorio 204"));
            this.perfilActual.getMisMedicos().add(new Medico("M-02", "Dra. Elena Rostova", "Cardiología", "+593 99 123 4567", "e.rostova@medicalnet.com", "Consultorio 105"));
        }

        // Ahora que los médicos existen sí o sí, inyectamos las citas de prueba vinculadas
        if (this.perfilActual.getMisCitas().isEmpty()) {
            ArrayList<Medico> medicos = perfilActual.getMisMedicos();
            Medico m1 = medicos.get(0); // Dr. Carlos Mendoza
            Medico m2 = medicos.get(1); // Dra. Elena Rostova

            // C-02: 29/05/2026 (Saldrá primero al ordenar)
            this.perfilActual.getMisCitas().add(new CitaMedica("C-02", "Control de Presión", m2, LocalDateTime.of(2026, 5, 29, 9, 30)));
            // C-01: 05/06/2026
            this.perfilActual.getMisCitas().add(new CitaMedica("C-01", "Chequeo Semestral", m1, LocalDateTime.of(2026, 6, 5, 15, 0)));
        }
    }
    public void iniciarModuloCitas() {
        boolean regresar = false;
        while (!regresar) {
            // ORDENAMIENTO LÓGICO: Ordenar por la fecha más próxima antes de pintar la tabla
            perfilActual.getMisCitas().sort((c1, c2) -> c1.getFechaHora().compareTo(c2.getFechaHora()));

            int opcion = view.mostrarMenuCitas(perfilActual.getMisCitas());
            switch (opcion) {
                case 1:
                    ejecutarProgramarCita();
                    break;
                case 2:
                    ejecutarCancelarCita();
                    break;
                case 3:
                    view.mostrarMensaje("Regresando al Menú Principal...");
                    regresar = true;
                    break;
                default:
                    view.mostrarMensaje("Opción inválida. Intente de nuevo.");
                    view.pausarConsola();
                    break;
            }
        }
    }
    private void ejecutarProgramarCita() {
        view.iniciarCabeceraAgregarCita();

        if (perfilActual.getMisCitas().isEmpty()) {
            CitaMedica.reiniciarContador();
        }

        // 1. Título de la cita
        String titulo = view.solicitarTexto("1. Título de la cita (ej: Consulta General): ");

        // 2. Selección del médico (Ahora sí saldrán listados)
        ArrayList<Medico> medicosDisponibles = perfilActual.getMisMedicos();
        view.mostrarMedicosDisponiblesCita(medicosDisponibles);
        
        Medico medicoSeleccionado = null;
        if (!medicosDisponibles.isEmpty()) {
            // Usamos el método seguro de la vista para pedir el entero de selección
            String opMedStr = view.solicitarTexto("Seleccione el número de médico: ");
            try {
                int indice = Integer.parseInt(opMedStr) - 1;
                if (indice >= 0 && indice < medicosDisponibles.size()) {
                    medicoSeleccionado = medicosDisponibles.get(indice);
                } else {
                    view.mostrarMensaje("Selección fuera de rango. Se registrará sin médico asignado.");
                }
            } catch (Exception e) {
                view.mostrarMensaje("Entrada inválida. Se registrará sin médico asignado.");
            }
        }

        // 3. Fecha y Hora strings
        String fechaStr = view.solicitarTexto("3. Ingrese la fecha de la cita (DD/MM/AAAA): ");
        String horaStr = view.solicitarTexto("4. Ingrese la hora de la cita (HH:MM - Formato 24h): ");

        // Parsear Strings a LocalDateTime
        LocalDateTime fechaHoraCita;
        try {
            java.time.format.DateTimeFormatter parser = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
            fechaHoraCita = LocalDateTime.parse(fechaStr + " " + horaStr, parser);
        } catch (Exception e) {
            view.mostrarMensaje("Error: El formato de fecha u hora ingresado es inválido. Operación cancelada.");
            view.pausarConsola();
            return;
        }

        // 4. Procesamiento
        view.mostrarProcesandoCita();
        CitaMedica nuevaCita = new CitaMedica(titulo, medicoSeleccionado, fechaHoraCita);
        perfilActual.getMisCitas().add(nuevaCita);

        // 5. Imprimir Éxito
        view.mostrarMensaje("¡Éxito! Cita programada correctamente:");
        view.mostrarMensaje("-> ID: " + nuevaCita.getIdCita());
        view.mostrarMensaje("-> Título: " + nuevaCita.getTitulo());
        String nombreDoc = (nuevaCita.getMedicoAsignado() != null) ? nuevaCita.getMedicoAsignado().getNombreCompleto() : "No asignado";
        view.mostrarMensaje("-> Médico: " + nombreDoc);
        view.mostrarMensaje("-> Horario: " + nuevaCita.getFechaHoraExitoFormateada());

        view.pausarConsola();
    }
    private void ejecutarCancelarCita() {
        ArrayList<CitaMedica> citas = perfilActual.getMisCitas();

        if (citas.isEmpty()) {
            view.mostrarMensaje("\nNo existen citas programadas en el sistema para cancelar.");
            view.pausarConsola();
            return;
        }

        view.iniciarCabeceraEliminarCita();
        String idBuscar = view.solicitarTexto("> Ingrese el ID de la cita que desea eliminar: ");

        // 1. Buscar la cita por ID
        CitaMedica citaEncontrada = null;
        for (CitaMedica c : citas) {
            if (c.getIdCita().equalsIgnoreCase(idBuscar)) {
                citaEncontrada = c;
                break;
            }
        }

        if (citaEncontrada == null) {
            view.mostrarMensaje("Error: No se encontró ninguna cita con el ID ingresado.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 2. VALIDACIÓN CRÍTICA: Asegurarse de que la cita sea FUTURA (posterior a la fecha actual)
        LocalDateTime ahora = LocalDateTime.now();
        if (!citaEncontrada.getFechaHora().isAfter(ahora)) {
            view.mostrarMensaje("Alerta: No se puede cancelar la cita " + idBuscar + " porque corresponde a una fecha pasada o actual.");
            System.out.println("======================================================================");
            view.pausarConsola();
            return;
        }

        // 3. Preparar los strings de despliegue para la confirmación
        String nombreDoc = (citaEncontrada.getMedicoAsignado() != null) ? citaEncontrada.getMedicoAsignado().getNombreCompleto() : "No asignado";
        
        // Formato de fecha simple (DD/MM/AAAA) requerido por el cuadro de diálogo
        java.time.format.DateTimeFormatter formatoSimple = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String fechaCortaStr = citaEncontrada.getFechaHora().format(formatoSimple);

        // 4. Confirmación
        String opConfirmar = view.confirmarCancelacionCita(
            citaEncontrada.getIdCita(), 
            citaEncontrada.getTitulo(), 
            nombreDoc, 
            fechaCortaStr
        );

        if (opConfirmar.equals("S")) {
            view.mostrarMensaje("Eliminando registro de la agenda...");
            
            // Remoción física del elemento dentro de la lista del modelo
            citas.remove(citaEncontrada);
            
            view.mostrarMensaje("¡Éxito! La cita \"" + citaEncontrada.getIdCita() + " - " + citaEncontrada.getTitulo() + "\" ha sido cancelada.");
        } else {
            view.mostrarMensaje("Operación cancelada. La cita se mantiene agendada.");
        }

        view.pausarConsola();
    }
}