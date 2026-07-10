package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.NotaSalud;
import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.NotaSaludView;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class NotaSaludController {
    private NotaSaludView view;
    private PerfilUsuario perfilActual;

    public NotaSaludController(PerfilUsuario perfilActual) {
        this.view = new NotaSaludView();
        this.perfilActual = perfilActual;

        // Inyección de los datos iniciales propuestos en el cuadro de ejemplo
        if (this.perfilActual.getMisNotasSalud().isEmpty()) {
            this.perfilActual.getMisNotasSalud().add(new NotaSalud(LocalDateTime.of(2026, 5, 24, 8, 0), "Fatiga extrema y dolor de cuerpo al despertar."));
            this.perfilActual.getMisNotasSalud().add(new NotaSalud(LocalDateTime.of(2026, 5, 27, 21, 15), "Fiebre moderada de 38.2°C después de tomar la medicina."));
            this.perfilActual.getMisNotasSalud().add(new NotaSalud(LocalDateTime.of(2026, 5, 28, 10, 30), "Siento un leve dolor de cabeza en la zona frontal."));
        }
    }

    public void iniciarModuloNotas() {
        boolean regresar = false;
        while (!regresar) {
            // ORDENAMIENTO INVERSO: De la nota más reciente a la más antigua
            perfilActual.getMisNotasSalud().sort((n1, n2) -> n2.getFechaHora().compareTo(n1.getFechaHora()));

            int opcion = view.mostrarMenuNotas(perfilActual.getMisNotasSalud());
            switch (opcion) {
                case 1:
                    ejecutarAnadirNota();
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
    private void ejecutarAnadirNota() {
        // 1. Capturar el tiempo actual de forma automática
        LocalDateTime instanteActual = LocalDateTime.now();
        
        // Formatear para la cabecera (DD/MM/AAAA - HH:MM)
        java.time.format.DateTimeFormatter formatoCabecera = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy - HH:mm");
        String fechaHoraActualStr = instanteActual.format(formatoCabecera);

        // Desplegar panel inicial
        view.iniciarCabeceraAmanadirNota(fechaHoraActualStr);

        // 2. Solicitar el bloque de texto libre
        String descripcion = view.solicitarTexto("> Ingrese la descripción de su estado de salud o síntomas actuales:\n ");

        if (descripcion.isEmpty()) {
            view.mostrarMensaje("Error: La descripción no puede estar vacía. Operación cancelada.");
            view.pausarConsola();
            return;
        }

        // 3. Simular persistencia en el modelo
        view.mostrarGuardandoNota();
        NotaSalud nuevaNota = new NotaSalud(instanteActual, descripcion);
        perfilActual.getMisNotasSalud().add(nuevaNota);

        // 4. Formatear la fecha para el mensaje de éxito (DD/MM/AAAA a las HH:MM)
        java.time.format.DateTimeFormatter formatoExito = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy 'a las' HH:mm");
        String fechaExitoStr = instanteActual.format(formatoExito);

        // Desplegar bloque de éxito exacto
        view.mostrarMensaje("¡Éxito! Tu nota de salud ha sido guardada:");
        view.mostrarMensaje("-> Registro: " + fechaExitoStr);
        view.mostrarMensaje("-> Nota: \"" + nuevaNota.getDescripcion() + "\"");

        // Pausa uniforme reutilizando la vista
        view.pausarConsola();
    }
}