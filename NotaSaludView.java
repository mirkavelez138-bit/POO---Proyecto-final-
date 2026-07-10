package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.NotaSalud;
import java.util.ArrayList;
import java.util.Scanner;

public class NotaSaludView {
    private Scanner sc;

    public NotaSaludView() {
        this.sc = new Scanner(System.in);
    }

    public int mostrarMenuNotas(ArrayList<NotaSalud> notas) {
        System.out.println("======================================================================");
        System.out.println(" SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[5. Notas de Salud]");
        System.out.println("Listado de notas registradas (Ordenadas desde la más reciente):");
        System.out.println("FECHA Y HORA       | DESCRIPCIÓN DE SALUD / SÍNTOMAS");
        System.out.println("----------------------------------------------------------------------");
        
        for (NotaSalud nota : notas) {
            System.out.printf("%-18s | %s\n", 
                    nota.getFechaHoraFormateada(), 
                    nota.getDescripcion());
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Qué acción desea realizar?");
        System.out.println("[1] Añadir una nueva nota de salud");
        System.out.println("[2] Regresar al Menú Principal");
        System.out.print("> Seleccione una opción (1-2): ");
        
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
        System.out.print("Presione ENTER para actualizar y volver a las notas de salud...");
        sc.nextLine();
    }
    public void iniciarCabeceraAmanadirNota(String fechaHoraActualStr) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[Notas de Salud > Añadir Nueva Nota]");
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Fecha y hora actuales del registro: " + fechaHoraActualStr);
    }

    public void mostrarGuardandoNota() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("GUARDANDO NOTA...");
        System.out.println("----------------------------------------------------------------------");
    }
}