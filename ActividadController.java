package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.ActividadFisica;
import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.ActividadView;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class ActividadController {
    private ActividadView view;
    private PerfilUsuario perfilActual;

    public ActividadController(PerfilUsuario perfilActual) {
        this.view = new ActividadView();
        this.perfilActual = perfilActual;

        // Inyección de los datos iniciales propuestos en el PDF
        if (this.perfilActual.getMisActividades().isEmpty()) {
            this.perfilActual.getMisActividades().add(new ActividadFisica(LocalDate.of(2026, 5, 20), "Nadar", 30, "Noche"));
            this.perfilActual.getMisActividades().add(new ActividadFisica(LocalDate.of(2026, 5, 26), "Caminar", 45, "Mañana"));
            this.perfilActual.getMisActividades().add(new ActividadFisica(LocalDate.of(2026, 5, 28), "Entrenamiento de pesas", 60, "Tarde"));
        }
    }

    public void iniciarModuloActividades() {
        boolean regresar = false;
        while (!regresar) {
            // ORDENAMIENTO INVERSO: De la más reciente a la más antigua
            perfilActual.getMisActividades().sort((a1, a2) -> a2.getFecha().compareTo(a1.getFecha()));

            int opcion = view.mostrarMenuActividades(perfilActual.getMisActividades());
            switch (opcion) {
                case 1:
                    ejecutarRegistrarActividad();
                    break;
                case 2:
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
    private void ejecutarRegistrarActividad() {
        view.iniciarCabeceraRegistrarActividad();

        // 1. Entrada y validación de fecha
        String fechaStr = view.solicitarTexto("1. Ingrese la fecha de la actividad (DD/MM/AAAA): ");
        java.time.LocalDate fechaIngresada;
        try {
            java.time.format.DateTimeFormatter parser = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
            fechaIngresada = java.time.LocalDate.parse(fechaStr, parser);
        } catch (Exception e) {
            view.mostrarMensaje("Error: El formato de fecha ingresado es inválido. Operación cancelada.");
            view.pausarConsola();
            return;
        }

        // VALIDACIÓN CRÍTICA: No puede ser una fecha futura
        if (fechaIngresada.isAfter(java.time.LocalDate.now())) {
            view.mostrarMensaje("Error: No se pueden registrar actividades con fechas futuras.");
            view.pausarConsola();
            return;
        }

        // 2. Selección de Actividad
        view.mostrarOpcionesActividad();
        String opActStr = view.solicitarTexto("Seleccione una opción (1-7): ");
        String actividadSeleccionada = "";
        switch (opActStr) {
            case "1": actividadSeleccionada = "Caminar"; break;
            case "2": actividadSeleccionada = "Trotar"; break;
            case "3": actividadSeleccionada = "Correr"; break;
            case "4": actividadSeleccionada = "Funcional"; break;
            case "5": actividadSeleccionada = "Crossfit"; break;
            case "6": actividadSeleccionada = "Entrenamiento de pesas"; break;
            case "7": actividadSeleccionada = "Nadar"; break;
            default:
                view.mostrarMensaje("Error: Opción de actividad inválida. Operación cancelada.");
                view.pausarConsola();
                return;
        }

        // 3. Entrada de Duración
        String duracionStr = view.solicitarTexto("3. Ingrese la duración de la actividad física (en minutos): ");
        int duracionMinutos;
        try {
            duracionMinutos = Integer.parseInt(duracionStr);
            if (duracionMinutos <= 0) {
                view.mostrarMensaje("Error: La duración debe ser un número entero mayor a 0.");
                view.pausarConsola();
                return;
            }
        } catch (Exception e) {
            view.mostrarMensaje("Error: Entrada de duración inválida.");
            view.pausarConsola();
            return;
        }

        // 4. Selección de Horario
        view.mostrarOpcionesHorario();
        String opHorStr = view.solicitarTexto("Seleccione una opción (1-3): ");
        String horarioSeleccionado = "";
        switch (opHorStr) {
            case "1": horarioSeleccionado = "Mañana"; break;
            case "2": horarioSeleccionado = "Tarde"; break;
            case "3": horarioSeleccionado = "Noche"; break;
            default:
                view.mostrarMensaje("Error: Opción de horario inválida. Operación cancelada.");
                view.pausarConsola();
                return;
        }

        // 5. Instanciación y persistencia en el Modelo
        view.mostrarProcesandoRegistro();
        ActividadFisica nuevaActividad = new ActividadFisica(fechaIngresada, actividadSeleccionada, duracionMinutos, horarioSeleccionado);
        perfilActual.getMisActividades().add(nuevaActividad);

        // 6. Mensaje de Éxito idéntico al requerimiento
        view.mostrarMensaje("¡Éxito! Actividad registrada correctamente en tus notas de salud:");
        view.mostrarMensaje("-> Fecha: " + nuevaActividad.getFechaFormateada());
        view.mostrarMensaje("-> Actividad: " + nuevaActividad.getNombreActividad());
        view.mostrarMensaje("-> Duración: " + nuevaActividad.getDuracionMinutos() + " minutos");
        view.mostrarMensaje("-> Horario: " + nuevaActividad.getHorario());

        view.pausarConsola();
    }
}