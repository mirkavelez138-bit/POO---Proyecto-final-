package ec.edu.espol.proyecto.controller;

import ec.edu.espol.proyecto.model.Medico;
import ec.edu.espol.proyecto.model.PerfilUsuario;
import ec.edu.espol.proyecto.view.MedicoView;
import java.util.ArrayList;

public class MedicoController {
    private MedicoView view;
    private PerfilUsuario perfilActual;

    public MedicoController(PerfilUsuario perfilActual) {
        this.view = new MedicoView();
        this.perfilActual = perfilActual;

        // Inyección de los datos iniciales del ejemplo si la lista está limpia
        if (this.perfilActual.getMisMedicos().isEmpty()) {
            this.perfilActual.getMisMedicos().add(new Medico("M-01", "Dr. Carlos Mendoza", "Pediatría", "+593 98 765 4321", "c.mendoza@medicalnet.com", "Consultorio 204"));
            this.perfilActual.getMisMedicos().add(new Medico("M-02", "Dra. Elena Rostova", "Cardiología", "+593 99 123 4567", "e.rostova@medicalnet.com", "Consultorio 105"));
        }
    }

    /**
     * Ciclo principal del módulo de Gestión de Médicos
     */
    public void iniciarModuloMedicos() {
        boolean regresar = false;
        while (!regresar) {
            int opcion = view.mostrarMenuMedicos(perfilActual.getMisMedicos());
            switch (opcion) {
                case 1:
                    ejecutarAgregarMedico();
                    break;
                case 2:
                    ejecutarEliminarMedico();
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

    /**
     * 2.2. Agregar Médico
     */
    private void ejecutarAgregarMedico() {
        view.iniciarCabeceraAgregar();

        String nombre = view.solicitarTexto("1. Nombre Completo: ");
        String especialidad = view.solicitarTexto("2. Especialidad: ");
        String telefono = view.solicitarTexto("3. Número de Teléfono: ");
        String email = view.solicitarTexto("4. Correo Electrónico: ");
        String direccion = view.solicitarTexto("5. Dirección de la Consulta: ");

        // Instanciamos usando el constructor autoincremental seguro
        Medico nuevoMedico = new Medico(nombre, especialidad, telefono, email, direccion);
        
        // Guardamos el ID generado internamente para mostrarlo en el mensaje de éxito
        String nuevoId = nuevoMedico.getIdMedico();
        
        perfilActual.getMisMedicos().add(nuevoMedico);

        view.mostrarMensaje("¡Éxito! " + nombre + " ha sido registrada con el ID " + nuevoId + ".");
        
        view.pausarConsola();
    }
    private void ejecutarEliminarMedico() {
        ArrayList<Medico> medicos = perfilActual.getMisMedicos();

        if (medicos.isEmpty()) {
            view.mostrarMensaje("\nNo existen médicos registrados en el sistema para eliminar.");
            view.pausarConsola();
            return;
        }

        view.iniciarCabeceraEliminar();
        String idBuscar = view.solicitarTexto("> Ingrese el ID del médico que desea eliminar: ");

        // Búsqueda del objeto coincidente
        Medico medicoEncontrado = null;
        for (Medico m : medicos) {
            if (m.getIdMedico().equalsIgnoreCase(idBuscar)) {
                medicoEncontrado = m;
                break;
            }
        }

        if (medicoEncontrado != null) {
            // Se le solicita confirmación pasándole el nombre capturado
            String confirmacion = view.confirmarEliminacionMedico(medicoEncontrado.getNombreCompleto());
            
            if (confirmacion.equals("S")) {
                medicos.remove(medicoEncontrado); // Remoción del Modelo
                view.mostrarMensaje("¡Éxito! El registro del médico ha sido removido.");
            } else {
                view.mostrarMensaje("Eliminación cancelada. El registro permanece intacto.");
            }
        } else {
            view.mostrarMensaje("Error: No se encontró ningún médico con el ID ingresado.");
        }

        view.pausarConsola();
    }
}