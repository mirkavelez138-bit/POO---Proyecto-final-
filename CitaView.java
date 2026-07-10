package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.CitaMedica;
import ec.edu.espol.proyecto.model.Medico;

import java.util.ArrayList;
import java.util.Scanner;

public class CitaView {
    private Scanner sc;

    public CitaView() {
        this.sc = new Scanner(System.in);
    }

    public int mostrarMenuCitas(ArrayList<CitaMedica> citas) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[Gestión de Citas Médicas]");
        System.out.println("Listado de citas programadas (Ordenadas por la más próxima):");
        System.out.println("ID   | TÍTULO DE LA CITA   | MÉDICO ASIGNADO     | FECHA Y HORA");
        System.out.println("----------------------------------------------------------------------");
        
        for (CitaMedica c : citas) {
            String nombreDoc = (c.getMedicoAsignado() != null) ? c.getMedicoAsignado().getNombreCompleto() : "No asignado";
            System.out.printf("%-4s | %-19s | %-19s | %s\n", 
                    c.getIdCita(), 
                    c.getTitulo(), 
                    nombreDoc, 
                    c.getFechaHoraFormateada());
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Qué acción desea realizar?");
        System.out.println("[1] Programar una nueva cita");
        System.out.println("[2] Cancelar/Eliminar una cita futura");
        System.out.println("[3] Regresar al Menú Principal");
        System.out.print("> Seleccione una opción (1-3): ");
        
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }

    public String solicitarTexto(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void pausarConsola() {
        System.out.println("======================================================================");
        System.out.print("Presione ENTER para continuar...");
        sc.nextLine();
    }
    public void iniciarCabeceraAgregarCita() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[Gestión de Citas > Programar Nueva Cita]");
        System.out.println("----------------------------------------------------------------------");
    }

    public void mostrarMedicosDisponiblesCita(ArrayList<Medico> medicos) {
        System.out.println("2. Seleccione el médico para la cita de la lista disponible:");
        if (medicos.isEmpty()) {
            System.out.println(" [!] No hay médicos registrados en el sistema actualmente.");
        } else {
            for (int i = 0; i < medicos.size(); i++) {
                Medico m = medicos.get(i);
                System.out.println(" [" + (i + 1) + "] " + m.getNombreCompleto() + " (" + m.getEspecialidad() + ")");
            }
        }
    }

    public void mostrarProcesandoCita() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("PROCESANDO CITA...");
        System.out.println("----------------------------------------------------------------------");
    }
    public void iniciarCabeceraEliminarCita() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[Gestión de Citas > Cancelar Cita Futura]");
        System.out.println("----------------------------------------------------------------------");
    }

    /**
     * Formulario interactivo detallado para la confirmación del borrado
     */
    public String confirmarCancelacionCita(String id, String titulo, String medico, String fechaStr) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¡CONFIRMACIÓN DE CANCELACIÓN!");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Está seguro de que desea eliminar la siguiente cita?");
        System.out.println("[Cita a eliminar]: " + id + " - " + titulo + " con " + medico + " (" + fechaStr + ")");
        System.out.print("¿Confirmar eliminación? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
}