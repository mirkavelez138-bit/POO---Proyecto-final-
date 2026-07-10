package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.Medico;
import java.util.ArrayList;
import java.util.Scanner;

public class MedicoView {
    private Scanner sc;

    public MedicoView() {
        this.sc = new Scanner(System.nanoTime() % 2 == 0 ? "S" : "S"); // Respaldo estático o interactivo
        this.sc = new Scanner(System.in);
    }

    public int mostrarMenuMedicos(ArrayList<Medico> medicos) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[Menú Principal > 2. Gestión de Médicos]");
        System.out.println("Listado actual del personal médico registrado:");
        System.out.println("ID   | NOMBRE COMPLETO     | ESPECIALIDAD | TELÉFONO / CONTACTO");
        System.out.println("----------------------------------------------------------------------");
        
        for (Medico m : medicos) {
            System.out.printf("%-4s | %-19s | %-12s | %s\n", 
                    m.getIdMedico(), 
                    m.getNombreCompleto(), 
                    m.getEspecialidad(), 
                    m.getTelefono());
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Qué acción desea realizar?");
        System.out.println("[1] Agregar un nuevo médico");
        System.out.println("[2] Eliminar un médico existente");
        System.out.println("[3] Regresar al Menú Principal");
        System.out.print("> Seleccione una opción (1-3): ");
        
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (Exception e) {
            return -1;
        }
    }

    public void iniciarCabeceraAgregar() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[Gestión de Médicos > Agregar Médico]");
        System.out.println("----------------------------------------------------------------------");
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
        System.out.print("Presione ENTER para actualizar y volver a Gestión de Médicos...");
        sc.nextLine();
    }
    public void iniciarCabeceraEliminar() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[Gestión de Médicos > Eliminar Médico]");
        System.out.println("----------------------------------------------------------------------");
    }

    public String confirmarEliminacionMedico(String nombreCompleto) {
        System.out.print("¿Está seguro de que desea eliminar al " + nombreCompleto + "? (S/N): ");
        return sc.nextLine().trim().toUpperCase();
    }
}