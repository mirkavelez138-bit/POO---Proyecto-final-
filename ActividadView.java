package ec.edu.espol.proyecto.view;

import ec.edu.espol.proyecto.model.ActividadFisica;
import java.util.ArrayList;
import java.util.Scanner;

public class ActividadView {
    private Scanner sc;

    public ActividadView() {
        this.sc = new Scanner(System.in);
    }

    public int mostrarMenuActividades(ArrayList<ActividadFisica> actividades) {
        System.out.println("======================================================================");
        System.out.println("SISTEMA DE CONTROL DE MEDICAMENTOS (Versión 1.0)");
        System.out.println("======================================================================");
        System.out.println("[Menú Principal > 4. Notas de Salud: Actividad Física]");
        System.out.println("Listado de actividades registradas (Ordenadas desde la más reciente):");
        System.out.println("FECHA      | ACTIVIDAD              | DURACIÓN | HORARIO");
        System.out.println("----------------------------------------------------------------------");
        
        for (ActividadFisica act : actividades) {
            System.out.printf("%-10s | %-22s | %-8s | %s\n", 
                    act.getFechaFormateada(), 
                    act.getNombreActividad(), 
                    act.getDuracionMinutos() + " min", 
                    act.getHorario());
        }
        
        System.out.println("----------------------------------------------------------------------");
        System.out.println("¿Qué acción desea realizar?");
        System.out.println("[1] Registrar una nueva actividad física");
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
        System.out.print("Presione ENTER para continuar...");
        sc.nextLine();
    }
    // ... (Mantén tus métodos anteriores intactos dentro de ActividadView.java) ...

    public void iniciarCabeceraRegistrarActividad() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("[> Registrar Actividad Física]");
        System.out.println("----------------------------------------------------------------------");
    }

    public void mostrarOpcionesActividad() {
        System.out.println("2. Seleccione el tipo de actividad física realizada:");
        System.out.println("[1] Caminar");
        System.out.println("[2] Trotar");
        System.out.println("[3] Correr");
        System.out.println("[4] Funcional");
        System.out.println("[5] Crossfit");
        System.out.println("[6] Entrenamiento de pesas");
        System.out.println("[7] Nadar");
    }

    public void mostrarOpcionesHorario() {
        System.out.println("4. Seleccione el horario en el que realizó la actividad:");
        System.out.println("[1] Mañana");
        System.out.println("[2] Tarde");
        System.out.println("[3] Noche");
    }

    public void mostrarProcesandoRegistro() {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("PROCESANDO REGISTRO...");
        System.out.println("----------------------------------------------------------------------");
    }
}